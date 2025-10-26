import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.awt.event.*;
import java.io.File;
import java.util.*;
import java.util.List;

public class MainFrame extends JFrame {
    private static final long serialVersionUID = 1L;
    
    private FractalPanel fractalPanel;
    private JTextField axiomField;
    private JTextArea rulesArea;
    private JSpinner iterSpinner;
    private JSlider speedSlider;
    private JSpinner baseLenSpinner;
    private JSpinner lengthScaleSpinner;
    private JSlider angleSlider;
    private JCheckBox randomnessBox;
    private JComboBox<String> presetCombo;
    private JLabel presetDescLabel;
    private JButton generateBtn, animateGrowthBtn, animateDerivBtn, stopBtn, saveBtn, randomBtn;
    private JButton zoomInBtn, zoomOutBtn, resetZoomBtn;
    private JLabel zoomLabel;
    private transient LSystemGenerator generator;
    private transient Config config;

    public MainFrame() {
        super("Fractal Tree Simulator — L-Systems");
        initializeFrame();
    }
    
    private void initializeFrame() {
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1300,800);
        setLocationRelativeTo(null);
        init();
        
        // Add window listener for proper cleanup
        addWindowListener(new java.awt.event.WindowAdapter() {
            @Override
            public void windowClosing(java.awt.event.WindowEvent windowEvent) {
                if (fractalPanel != null) {
                    fractalPanel.stopAnimation();
                }
                System.exit(0);
            }
        });
        
        setVisible(true);
    }

    private void init() {
        generator = new LSystemGenerator();
        config = Config.classic();

        JPanel left = new JPanel(new GridBagLayout());
        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(4,8,4,8);
        c.fill = GridBagConstraints.HORIZONTAL;
        c.weightx = 1.0;

        left.setPreferredSize(new Dimension(420, 750));
        left.setBorder(BorderFactory.createTitledBorder("L-System Controls"));
        
        // === PRESETS SECTION ===
        JPanel presetPanel = new JPanel(new GridBagLayout());
        presetPanel.setBorder(BorderFactory.createTitledBorder("Tree Presets"));
        GridBagConstraints pc = new GridBagConstraints();
        pc.insets = new Insets(2,4,2,4);
        pc.fill = GridBagConstraints.HORIZONTAL;
        pc.weightx = 1.0;
        
        JLabel lbPreset = new JLabel("Select Pattern:");
        pc.gridx=0;pc.gridy=0; presetPanel.add(lbPreset,pc);
        presetCombo = new JComboBox<>(TreePresets.getPresetNames().toArray(new String[0]));
        presetCombo.setToolTipText("Select a preset - colors are automatically optimized for each pattern!");
        pc.gridx=0;pc.gridy=1; presetPanel.add(presetCombo,pc);
        
        // Preset description
        presetDescLabel = new JLabel("<html><i>Select a preset to see description</i></html>");
        presetDescLabel.setFont(new Font(Font.SANS_SERIF, Font.ITALIC, 10));
        presetDescLabel.setForeground(Color.GRAY);
        pc.gridx=0;pc.gridy=2; presetPanel.add(presetDescLabel,pc);
        
        c.gridx=0;c.gridy=0; left.add(presetPanel,c);
        
        // === L-SYSTEM DEFINITION ===
        JPanel lsystemPanel = new JPanel(new GridBagLayout());
        lsystemPanel.setBorder(BorderFactory.createTitledBorder("L-System Definition"));
        GridBagConstraints lc = new GridBagConstraints();
        lc.insets = new Insets(2,4,2,4);
        lc.fill = GridBagConstraints.HORIZONTAL;
        lc.weightx = 1.0;
        
        JLabel lbA = new JLabel("Axiom:");
        lc.gridx=0;lc.gridy=0; lsystemPanel.add(lbA,lc);
        axiomField = new JTextField(config.axiom);
        lc.gridx=0;lc.gridy=1; lsystemPanel.add(axiomField,lc);

        JLabel lbR = new JLabel("Rules (supports stochastic: F=0.5:F[+F]|0.5:F[-F]):");
        lc.gridx=0;lc.gridy=2; lsystemPanel.add(lbR,lc);
        rulesArea = new JTextArea(config.rulesText,3,25);
        rulesArea.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 11));
        lc.gridx=0;lc.gridy=3; lsystemPanel.add(new JScrollPane(rulesArea),lc);
        
        c.gridx=0;c.gridy=1; left.add(lsystemPanel,c);

        // === PARAMETERS SECTION ===
        JPanel paramPanel = new JPanel(new GridBagLayout());
        paramPanel.setBorder(BorderFactory.createTitledBorder("Tree Parameters"));
        GridBagConstraints pp = new GridBagConstraints();
        pp.insets = new Insets(2,4,2,4);
        pp.fill = GridBagConstraints.HORIZONTAL;
        pp.weightx = 1.0;
        
        JLabel lbIter = new JLabel("Iterations:");
        pp.gridx=0;pp.gridy=0; paramPanel.add(lbIter,pp);
        iterSpinner = new JSpinner(new SpinnerNumberModel(config.iterations, 0, 10, 1));
        pp.gridx=0;pp.gridy=1; paramPanel.add(iterSpinner,pp);

        JLabel lbAngle = new JLabel("Branching Angle (degrees):");
        pp.gridx=0;pp.gridy=2; paramPanel.add(lbAngle,pp);
        angleSlider = new JSlider(0,90,(int)config.angleDeg);
        angleSlider.setMajorTickSpacing(15);
        angleSlider.setPaintTicks(true);
        angleSlider.setPaintLabels(true);
        pp.gridx=0;pp.gridy=3; paramPanel.add(angleSlider,pp);

        JLabel lbBase = new JLabel("Base Length:");
        pp.gridx=0;pp.gridy=4; paramPanel.add(lbBase,pp);
        baseLenSpinner = new JSpinner(new SpinnerNumberModel((int)config.baseLength, 2, 400, 1));
        pp.gridx=0;pp.gridy=5; paramPanel.add(baseLenSpinner,pp);

        JLabel lbScale = new JLabel("Length Scale (%):");
        pp.gridx=0;pp.gridy=6; paramPanel.add(lbScale,pp);
        lengthScaleSpinner = new JSpinner(new SpinnerNumberModel((int)(config.lengthScale*100), 10, 95, 1));
        pp.gridx=0;pp.gridy=7; paramPanel.add(lengthScaleSpinner,pp);

        randomnessBox = new JCheckBox("Natural Randomness", config.randomness);
        pp.gridx=0;pp.gridy=8; paramPanel.add(randomnessBox,pp);
        
        c.gridx=0;c.gridy=2; left.add(paramPanel,c);

        // === ANIMATION & ACTIONS ===
        JPanel actionPanel = new JPanel(new GridBagLayout());
        actionPanel.setBorder(BorderFactory.createTitledBorder("Animation & Actions"));
        GridBagConstraints ap = new GridBagConstraints();
        ap.insets = new Insets(2,4,2,4);
        ap.fill = GridBagConstraints.HORIZONTAL;
        ap.weightx = 1.0;
        
        JLabel lbSpeed = new JLabel("Animation Speed (ms):");
        ap.gridx=0;ap.gridy=0; actionPanel.add(lbSpeed,ap);
        speedSlider = new JSlider(10, 500, 80);
        speedSlider.setMajorTickSpacing(90);
        speedSlider.setPaintTicks(true);
        speedSlider.setPaintLabels(true);
        ap.gridx=0;ap.gridy=1; actionPanel.add(speedSlider,ap);

        JPanel btns = new JPanel(new GridLayout(3,3,4,4));
        generateBtn = new JButton("Generate");
        animateGrowthBtn = new JButton("Growth");
        animateDerivBtn = new JButton("Derivation");
        stopBtn = new JButton("Stop");
        saveBtn = new JButton("Save PNG");
        randomBtn = new JButton("Random");
        
        // Zoom controls
        zoomInBtn = new JButton("Zoom In");
        zoomInBtn.setToolTipText("Zoom in to see more detail");
        zoomOutBtn = new JButton("Zoom Out");
        zoomOutBtn.setToolTipText("Zoom out to see the whole tree");
        resetZoomBtn = new JButton("Reset View");
        resetZoomBtn.setToolTipText("Reset zoom and position to default");
        
        // Zoom level indicator
        zoomLabel = new JLabel("Zoom: 100%");
        zoomLabel.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 10));
        zoomLabel.setHorizontalAlignment(JLabel.CENTER);

        btns.add(generateBtn); btns.add(animateGrowthBtn); btns.add(animateDerivBtn);
        btns.add(stopBtn); btns.add(saveBtn); btns.add(randomBtn);
        btns.add(zoomInBtn); btns.add(zoomOutBtn); btns.add(resetZoomBtn);
        ap.gridx=0;ap.gridy=2; actionPanel.add(btns,ap);
        
        ap.gridx=0;ap.gridy=3; actionPanel.add(zoomLabel,ap);
        
        c.gridx=0;c.gridy=3; left.add(actionPanel,c);

        add(left, BorderLayout.WEST);

        fractalPanel = new FractalPanel();
        fractalPanel.setZoomChangeListener(this::updateZoomLabel);
        add(fractalPanel, BorderLayout.CENTER);

        // actions
        generateBtn.addActionListener(e -> onGenerate(false));
        animateGrowthBtn.addActionListener(e -> onGenerate(true));
        animateDerivBtn.addActionListener(e -> onDerivation());
        stopBtn.addActionListener(e -> fractalPanel.stopAnimation());
        saveBtn.addActionListener(e -> onSave());
        randomBtn.addActionListener(e -> onRandomize());
        presetCombo.addActionListener(e -> onPresetSelected());
        
        // Zoom controls
        zoomInBtn.addActionListener(e -> {
            fractalPanel.zoomIn();
            updateZoomLabel();
        });
        zoomOutBtn.addActionListener(e -> {
            fractalPanel.zoomOut();
            updateZoomLabel();
        });
        resetZoomBtn.addActionListener(e -> {
            fractalPanel.resetZoom();
            updateZoomLabel();
        });
    }
    
    private void updateZoomLabel() {
        if (fractalPanel != null && zoomLabel != null) {
            int zoomPercent = (int) Math.round(fractalPanel.getZoomFactor() * 100);
            zoomLabel.setText("Zoom: " + zoomPercent + "%");
        }
    }

    private void onGenerate(boolean animateGrowth) {
        try {
            String ax = axiomField.getText().trim();
            String rules = rulesArea.getText().trim();
            int iter = (Integer) iterSpinner.getValue();
            double angle = angleSlider.getValue();
            int baseLen = (Integer) baseLenSpinner.getValue();
            double scale = ((Integer) lengthScaleSpinner.getValue())/100.0;
            boolean rand = randomnessBox.isSelected();

            generator.setAxiom(ax);
            generator.parseRule(rules);
            generator.setSeed(12345); // Use consistent seed for reproducible results
            String system = generator.generate(iter);

            fractalPanel.setParams(angle, baseLen, scale, rand);
            fractalPanel.updateSystem(system);

            if (animateGrowth) {
                int speed = speedSlider.getValue();
                fractalPanel.animateGrowth(speed);
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Invalid input: " + ex.getMessage());
        }
    }

    private void onDerivation() {
        try {
            String ax = axiomField.getText().trim();
            String rules = rulesArea.getText().trim();
            int iter = (Integer) iterSpinner.getValue();
            double angle = angleSlider.getValue();
            int baseLen = (Integer) baseLenSpinner.getValue();
            double scale = ((Integer) lengthScaleSpinner.getValue())/100.0;
            boolean rand = randomnessBox.isSelected();

            generator.setAxiom(ax);
            generator.parseRule(rules);

            List<String> derivs = new ArrayList<>();
            
            // Generate all derivations properly with consistent seed
            for (int i = 0; i <= iter; i++) {
                generator.setAxiom(ax);
                generator.parseRule(rules);
                generator.setSeed(12345); // Use same seed as generate method
                String result = generator.generate(i); // Generate i iterations from original axiom
                derivs.add(result);
                if (result.length() > 3_000_000) break;
            }

            fractalPanel.setParams(angle, baseLen, scale, rand);
            int speed = speedSlider.getValue();
            fractalPanel.animateDerivation(derivs, speed);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Invalid input: " + ex.getMessage());
        }
    }

    private void onSave() {
        try {
            JFileChooser chooser = new JFileChooser();
            chooser.setSelectedFile(new File("fractal.png"));
            int res = chooser.showSaveDialog(this);
            if (res == JFileChooser.APPROVE_OPTION) {
                File f = chooser.getSelectedFile();
                if (!f.getName().toLowerCase().endsWith(".png")) f = new File(f.getAbsolutePath() + ".png");
                Utils.saveComponentAsPNG(fractalPanel, f);
                JOptionPane.showMessageDialog(this, "Saved: " + f.getAbsolutePath());
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Save failed: " + ex.getMessage());
        }
    }

    private void onRandomize() {
        Random r = new Random();
        int angle = 15 + r.nextInt(21); // 15-35
        int iter = 3 + r.nextInt(3); // 3-5
        int base = 60 + r.nextInt(61); // 60-120
        int scale = 55 + r.nextInt(21); // 55-75 percent

        angleSlider.setValue(angle);
        iterSpinner.setValue(iter);
        baseLenSpinner.setValue(base);
        lengthScaleSpinner.setValue(scale);
        rulesArea.setText("F=F[+F]F[-F]F");
        generateBtn.doClick();
    }
    
    private void onPresetSelected() {
        String selectedName = (String) presetCombo.getSelectedItem();
        if (selectedName != null) {
            TreePresets.Preset preset = TreePresets.getPreset(selectedName);
            
            // Update description
            presetDescLabel.setText("<html><b>" + preset.name + ":</b> " + preset.description + "</html>");
            
            // Update UI components with preset values
            axiomField.setText(preset.axiom);
            rulesArea.setText(preset.rules);
            iterSpinner.setValue(preset.iterations);
            angleSlider.setValue((int) preset.angle);
            baseLenSpinner.setValue((int) preset.baseLength);
            lengthScaleSpinner.setValue((int) (preset.lengthScale * 100));
            randomnessBox.setSelected(preset.randomness);
            
            // Set the corresponding theme automatically
            fractalPanel.setColorTheme(preset.colorTheme);
            
            // Auto-generate the fractal
            onGenerate(false);
        }
    }
}
