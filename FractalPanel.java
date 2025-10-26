import javax.swing.*;
import java.awt.*;
import java.awt.geom.*;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Random;
import java.util.List;
import java.util.ArrayList;

public class FractalPanel extends JPanel {
    private static final long serialVersionUID = 1L;
    
    private String system = "";
    private double angleRad = Math.toRadians(25);
    private double baseLength = 80;
    private double lengthScale = 0.6;
    private boolean randomness = true;
    private transient ColorThemes.ColorTheme currentTheme;
    
    // zoom functionality
    private double zoomFactor = 1.0;
    private double offsetX = 0.0;
    private double offsetY = 0.0;
    private static final double MIN_ZOOM = 0.1;
    private static final double MAX_ZOOM = 5.0;
    private int lastMouseX = -1;
    private int lastMouseY = -1;
    private Runnable zoomChangeListener;

    // animation state
    private transient javax.swing.Timer drawTimer;
    private int drawIndex = 0;
    private String drawString = "";
    private int charsPerStep = 10;

    // derivation animation
    private transient javax.swing.Timer derivTimer;
    private transient List<String> derivations = new ArrayList<>();
    private int derivStep = 0;

    private transient Random rnd = new Random();

    public FractalPanel() {
        this.currentTheme = ColorThemes.getTheme("CLASSIC");
        initializePanel();
        setupMouseListeners();
        setToolTipText("<html>Mouse Controls:<br/>• Scroll wheel: Zoom in/out<br/>• Click and drag: Pan around</html>");
    }
    
    private void initializePanel() {
        if (currentTheme != null) {
            setBackground(currentTheme.backgroundColor);
        }
    }
    
    private void setupMouseListeners() {
        // Mouse wheel for zooming
        addMouseWheelListener(e -> {
            double oldZoom = zoomFactor;
            if (e.getWheelRotation() < 0) {
                // Zoom in
                zoomFactor = Math.min(MAX_ZOOM, zoomFactor * 1.1);
            } else {
                // Zoom out
                zoomFactor = Math.max(MIN_ZOOM, zoomFactor / 1.1);
            }
            
            // Adjust offset to zoom towards mouse position
            if (zoomFactor != oldZoom) {
                double mouseX = e.getX() - getWidth() / 2.0;
                double mouseY = e.getY() - getHeight() / 2.0;
                
                offsetX = mouseX - (mouseX - offsetX) * (zoomFactor / oldZoom);
                offsetY = mouseY - (mouseY - offsetY) * (zoomFactor / oldZoom);
                
                notifyZoomChange();
                repaint();
            }
        });
        
        // Mouse dragging for panning
        addMouseMotionListener(new java.awt.event.MouseMotionAdapter() {
            @Override
            public void mouseDragged(java.awt.event.MouseEvent e) {
                if (lastMouseX != -1 && lastMouseY != -1) {
                    offsetX += e.getX() - lastMouseX;
                    offsetY += e.getY() - lastMouseY;
                    repaint();
                }
                lastMouseX = e.getX();
                lastMouseY = e.getY();
            }
        });
        
        addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mousePressed(java.awt.event.MouseEvent e) {
                lastMouseX = e.getX();
                lastMouseY = e.getY();
            }
            
            @Override
            public void mouseReleased(java.awt.event.MouseEvent e) {
                lastMouseX = -1;
                lastMouseY = -1;
            }
        });
    }

    public void setParams(double angleDeg, double baseLength, double lengthScale, boolean randomness) {
        this.angleRad = Math.toRadians(angleDeg);
        this.baseLength = baseLength;
        this.lengthScale = lengthScale;
        this.randomness = randomness;
    }
    
    public void setColorTheme(String themeName) {
        this.currentTheme = ColorThemes.getTheme(themeName);
        if (currentTheme != null) {
            setBackground(currentTheme.backgroundColor);
            repaint();
        }
    }
    
    // Zoom control methods
    public void zoomIn() {
        zoomFactor = Math.min(MAX_ZOOM, zoomFactor * 1.2);
        notifyZoomChange();
        repaint();
    }
    
    public void zoomOut() {
        zoomFactor = Math.max(MIN_ZOOM, zoomFactor / 1.2);
        notifyZoomChange();
        repaint();
    }
    
    public void resetZoom() {
        zoomFactor = 1.0;
        offsetX = 0.0;
        offsetY = 0.0;
        notifyZoomChange();
        repaint();
    }
    
    public double getZoomFactor() {
        return zoomFactor;
    }
    
    public void setZoomChangeListener(Runnable listener) {
        this.zoomChangeListener = listener;
    }
    
    private void notifyZoomChange() {
        if (zoomChangeListener != null) {
            zoomChangeListener.run();
        }
    }

    public void updateSystem(String system) {
        this.system = system != null ? system : "";
        stopAnimation();
        repaint();
    }

    // Animation: continuous growth by progressively drawing more characters
    public void animateGrowth(int speedMs) {
        stopAnimation();
        this.drawString = this.system;
        this.drawIndex = 0;
        if (speedMs < 10) speedMs = 10;
        drawTimer = new javax.swing.Timer(speedMs, e -> {
            drawIndex = Math.min(drawString.length(), drawIndex + charsPerStep);
            repaint();
            if (drawIndex >= drawString.length()) {
                ((javax.swing.Timer)e.getSource()).stop();
            }
        });
        drawTimer.start();
    }

    // Animation: show derivations (strings at each iteration)
    public void animateDerivation(List<String> derivs, int speedMs) {
        stopAnimation();
        if (derivs == null || derivs.isEmpty()) return;
        this.derivations = derivs;
        this.derivStep = 0;
        derivTimer = new javax.swing.Timer(speedMs, e -> {
            String s = derivations.get(derivStep);
            this.drawString = s;
            this.drawIndex = s.length(); // draw full string for that iteration
            repaint();
            derivStep++;
            if (derivStep >= derivations.size()) {
                ((javax.swing.Timer)e.getSource()).stop();
            }
        });
        derivTimer.start();
    }

    public void stopAnimation() {
        if (drawTimer != null && drawTimer.isRunning()) drawTimer.stop();
        if (derivTimer != null && derivTimer.isRunning()) derivTimer.stop();
        drawTimer = null;
        derivTimer = null;
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        if ((system == null || system.isEmpty()) && (drawString == null || drawString.isEmpty())) return;

        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        int width = getWidth();
        int height = getHeight();

        // Apply zoom and pan transformations
        g2.translate(width / 2.0 + offsetX, height - 20 + offsetY);
        g2.scale(zoomFactor, zoomFactor);

        Deque<State> stack = new ArrayDeque<>();
        double x = 0, y = 0;
        double currentAngleDeg = -90;
        double currentLength = baseLength;
        int depth = 0;
        int maxDraw = drawString != null && !drawString.isEmpty() ? Math.min(drawIndex, drawString.length()) : system.length();

        String toDraw = drawString != null && !drawString.isEmpty() ? drawString : system;

        for (int i = 0; i < Math.min(toDraw.length(), maxDraw); i++) {
            char c = toDraw.charAt(i);
            switch (c) {
                case 'F': {
                    double rad = Math.toRadians(currentAngleDeg);
                    double nx = x + Math.cos(rad) * currentLength;
                    double ny = y + Math.sin(rad) * currentLength;

                    // thickness and color by depth
                    float thick = (float)Math.max(1.0, 6.0 * Math.pow(0.7, depth));
                    g2.setStroke(new BasicStroke(thick, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
                    
                    Color col;
                    if (currentTheme != null) {
                        col = ColorThemes.blendColors(currentTheme.trunkColor, currentTheme.leafColor, depth, currentTheme);
                    } else {
                        // Fallback colors if theme is null
                        col = depth < 5 ? new Color(102, 51, 0) : new Color(34, 139, 34);
                    }
                    g2.setColor(col);

                    g2.draw(new Line2D.Double(x, y, nx, ny));

                    x = nx; y = ny;
                    depth++;
                    currentLength = currentLength * lengthScale;
                    break;
                }
                case '+':
                    currentAngleDeg += Math.toDegrees(angleRad);
                    if (randomness) currentAngleDeg += (rnd.nextDouble() - 0.5) * 6.0; // +/-3 degrees
                    break;
                case '-':
                    currentAngleDeg -= Math.toDegrees(angleRad);
                    if (randomness) currentAngleDeg -= (rnd.nextDouble() - 0.5) * 6.0;
                    break;
                case '[':
                    stack.push(new State(x, y, currentAngleDeg, currentLength, depth));
                    break;
                case ']':
                    if (!stack.isEmpty()) {
                        State s = stack.pop();
                        x = s.x; y = s.y; currentAngleDeg = s.angle; currentLength = s.length; depth = s.depth;
                    }
                    break;
                default:
                    // ignore other characters
                    break;
            }
        }

        g2.dispose();
    }

    private static Color blend(Color a, Color b, float t) {
        t = Math.max(0f, Math.min(1f, t));
        int r = (int)(a.getRed()*(1-t) + b.getRed()*t);
        int g = (int)(a.getGreen()*(1-t) + b.getGreen()*t);
        int bl = (int)(a.getBlue()*(1-t) + b.getBlue()*t);
        return new Color(r,g,bl);
    }

    static class State {
        double x,y,angle,length;
        int depth;
        State(double x,double y,double angle,double length,int depth){
            this.x=x;this.y=y;this.angle=angle;this.length=length;this.depth=depth;
        }
    }
}
