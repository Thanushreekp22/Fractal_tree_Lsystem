import java.util.*;

public class TreePresets {
    
    public static class Preset {
        public String name;
        public String description;
        public String axiom;
        public String rules;
        public double angle;
        public int iterations;
        public double baseLength;
        public double lengthScale;
        public boolean randomness;
        public String colorTheme;
        
        public Preset(String name, String description, String axiom, String rules, 
                     double angle, int iterations, double baseLength, double lengthScale, 
                     boolean randomness, String colorTheme) {
            this.name = name;
            this.description = description;
            this.axiom = axiom;
            this.rules = rules;
            this.angle = angle;
            this.iterations = iterations;
            this.baseLength = baseLength;
            this.lengthScale = lengthScale;
            this.randomness = randomness;
            this.colorTheme = colorTheme;
        }
    }
    
    private static final List<Preset> PRESETS = Arrays.asList(
        // Classic Trees - VERY DIFFERENT PATTERNS
        new Preset("Simple Binary", "Clean Y-shaped splits only", 
                  "F", "F=F[+F][-F]", 45.0, 8, 120, 0.7, false, "NATURAL"),
        
        new Preset("Spiral Tree", "Twisted spiral growth pattern",
                  "F", "F=F[+F]F[++F]F[+++F]", 15.0, 5, 80, 0.8, false, "AUTUMN"),
        
        new Preset("Wide Canopy", "Broad spreading umbrella shape",
                  "F", "F=F[+++F][++F][+F][-F][--F][---F]", 12.0, 3, 100, 0.4, true, "LUSH"),
        
        new Preset("Tall Pine", "Narrow coniferous shape",
                  "F", "F=F[+F][-F]F", 8.0, 7, 90, 0.9, false, "WINTER"),
        
        new Preset("Weeping Willow", "Drooping downward branches",
                  "F", "F=F[---F][--F][-F]F[+F]", 25.0, 4, 85, 0.75, true, "SPRING"),
        
        // Artistic Patterns
        new Preset("Dragon Curve", "Famous dragon fractal curve",
                  "FX", "X=X+YF+\nY=-FX-Y", 90.0, 10, 15, 1.0, false, "DRAGON"),
        
        new Preset("Sierpinski Arrowhead", "Triangular fractal pattern",
                  "YF", "X=YF+XF+Y\nY=XF-YF-X", 60.0, 6, 20, 1.0, false, "GEOMETRIC"),
        
        new Preset("Levy C Curve", "Elegant C-shaped fractal",
                  "F", "F=+F--F+", 45.0, 12, 25, 1.0, false, "GEOMETRIC"),
        
        new Preset("Hexagonal Snowflake", "Six-sided crystalline pattern",
                  "F", "F=F[+F][++F][+++F][++++F][+++++F]", 60.0, 4, 60, 0.6, false, "WINTER"),
        
        new Preset("Fern Frond", "Delicate fern leaf structure",
                  "X", "X=F[+X][-X]FX\nF=FF", 22.0, 5, 50, 0.6, true, "FERN"),
        
        // DRAMATICALLY DIFFERENT SHAPES
        new Preset("Lightning Bolt", "Jagged electric pattern",
                  "F", "F=F[++++F]F[----F]F", 60.0, 5, 100, 0.8, true, "ELECTRIC"),
        
        new Preset("Cactus Arms", "Desert cactus with upward arms",
                  "F", "F=F[+F][+F][+F]", 30.0, 6, 80, 0.85, false, "LUSH"),
        
        new Preset("Coral Branches", "Underwater coral structure",
                  "F", "F=F[++F[+F]][--F[-F]]F[+F][-F]", 25.0, 3, 70, 0.5, true, "CORAL"),
        
        new Preset("Bamboo Segments", "Segmented bamboo growth",
                  "F", "F=FFF[+F][-F]", 20.0, 5, 120, 0.9, false, "BAMBOO"),
        
        // WILDLY DIFFERENT PATTERNS
        new Preset("Spiral Galaxy", "Rotating spiral arms",
                  "F", "F=F[+F][++F][+++F][++++F][+++++F][++++++F]", 30.0, 3, 80, 0.7, false, "DRAGON"),
        
        new Preset("Spider Web", "Radial web-like structure",
                  "F", "F=F[+F]F[++F]F[+++F]F[++++F]F[+++++F]F[++++++F]F[+++++++F]", 22.5, 3, 60, 0.8, false, "WINTER"),
        
        new Preset("Dandelion Seed", "Radiating seed head pattern",
                  "F", "F=F[+F][++F][+++F][++++F][+++++F][++++++F][+++++++F][++++++++F]", 22.5, 2, 70, 0.9, false, "SPRING"),
        
        new Preset("Crystal Formation", "Geometric crystal growth",
                  "F", "F=F[+++F]F[------F]F[+++F]", 60.0, 4, 90, 0.7, false, "GEOMETRIC"),
        
        new Preset("Seaweed Sway", "Flowing underwater plant",
                  "F", "F=F[+F]F[++F]F[+++F]F", 10.0, 6, 100, 0.85, true, "CORAL"),
        
        // Stochastic L-System Presets
        new Preset("Natural Variation", "Stochastic tree with natural randomness",
                  "F", "F=0.4:F[+F]F[-F]F|0.3:F[++F][+F]F[-F][--F]|0.2:F[+F]F[-F]|0.1:F[+++F][+F]F[-F][---F]", 
                  25.0, 4, 80, 0.65, true, "NATURAL"),
        
        new Preset("Windy Tree", "Asymmetric growth from wind effects",
                  "F", "F=0.5:F[++F]F[+F]F[-F]|0.3:F[+++F][++F]F[+F]F[-F]|0.2:F[+F]F[-F]F", 
                  28.0, 4, 85, 0.7, true, "NATURAL"),
        
        new Preset("Chaos Tree", "Completely unpredictable growth",
                  "F", "F=0.3:F[+++++F]F[-----F]|0.3:F[+++F][---F]F|0.2:F[+F][-F]F|0.2:F[+F]F[-F]F", 
                  40.0, 4, 70, 0.6, true, "ELECTRIC"),
        
        new Preset("Probability Fern", "Random fern-like patterns",
                  "F", "F=0.5:F[+F][-F]F|0.3:F[++F][--F]F|0.2:F[+F]F", 
                  25.0, 6, 80, 0.7, true, "FERN"),
        
        new Preset("Random Burst", "Explosive random branching",
                  "F", "F=0.4:F[+F][++F][+++F]|0.3:F[-F][--F][---F]|0.3:F[+F][-F]F", 
                  35.0, 3, 90, 0.5, true, "DRAGON")
    );
    
    public static List<Preset> getAllPresets() {
        return new ArrayList<>(PRESETS);
    }
    
    public static Preset getPreset(String name) {
        return PRESETS.stream()
                .filter(p -> p.name.equals(name))
                .findFirst()
                .orElse(PRESETS.get(0));
    }
    
    public static List<String> getPresetNames() {
        List<String> names = new ArrayList<>();
        for (Preset preset : PRESETS) {
            names.add(preset.name);
        }
        return names;
    }
    
    public static List<Preset> getPresetsByCategory(String category) {
        List<Preset> result = new ArrayList<>();
        for (Preset preset : PRESETS) {
            if (preset.name.toLowerCase().contains(category.toLowerCase()) ||
                preset.description.toLowerCase().contains(category.toLowerCase())) {
                result.add(preset);
            }
        }
        return result;
    }
}
