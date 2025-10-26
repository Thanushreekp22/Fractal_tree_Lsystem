import java.awt.Color;
import java.util.*;

public class ColorThemes {
    
    public static class ColorTheme implements java.io.Serializable {
        private static final long serialVersionUID = 1L;
        
        public String name;
        public Color trunkColor;
        public Color leafColor;
        public Color backgroundColor;
        public Color[] gradientColors; // For multi-color gradients
        public boolean useGradient;
        
        public ColorTheme(String name, Color trunkColor, Color leafColor, Color backgroundColor) {
            this.name = name;
            this.trunkColor = trunkColor;
            this.leafColor = leafColor;
            this.backgroundColor = backgroundColor;
            this.useGradient = false;
        }
        
        public ColorTheme(String name, Color trunkColor, Color[] gradientColors, Color backgroundColor) {
            this.name = name;
            this.trunkColor = trunkColor;
            this.gradientColors = gradientColors;
            this.backgroundColor = backgroundColor;
            this.useGradient = true;
            this.leafColor = gradientColors[gradientColors.length - 1];
        }
    }
    
    private static final Map<String, ColorTheme> THEMES = new HashMap<>();
    
    static {
        // Classic themes
        THEMES.put("CLASSIC", new ColorTheme("Classic",
            new Color(102, 51, 0),      // Brown trunk
            new Color(34, 139, 34),     // Forest green leaves
            Color.WHITE));
        
        THEMES.put("NATURAL", new ColorTheme("Natural",
            new Color(139, 69, 19),     // Saddle brown
            new Color(50, 150, 50),     // Natural green
            new Color(240, 248, 255))); // Alice blue background
        
        // Seasonal themes
        THEMES.put("SPRING", new ColorTheme("Spring Bloom",
            new Color(101, 67, 33),     // Dark brown
            new Color[]{
                new Color(144, 238, 144), // Light green
                new Color(255, 182, 193), // Light pink (blossoms)
                new Color(255, 255, 255)  // White flowers
            },
            new Color(135, 206, 250))); // Sky blue
        
        THEMES.put("SUMMER", new ColorTheme("Summer Lush",
            new Color(92, 51, 23),      // Dark bark
            new Color[]{
                new Color(34, 139, 34),   // Forest green
                new Color(0, 128, 0),     // Green
                new Color(50, 205, 50)    // Lime green
            },
            new Color(173, 216, 230))); // Light blue
        
        THEMES.put("AUTUMN", new ColorTheme("Autumn Colors",
            new Color(101, 67, 33),     // Brown trunk
            new Color[]{
                new Color(255, 140, 0),   // Dark orange
                new Color(255, 69, 0),    // Red orange
                new Color(220, 20, 60),   // Crimson
                new Color(255, 215, 0)    // Gold
            },
            new Color(255, 248, 220))); // Cornsilk
        
        THEMES.put("WINTER", new ColorTheme("Winter Frost",
            new Color(64, 64, 64),      // Dark gray bark
            new Color[]{
                new Color(128, 128, 128), // Gray
                new Color(192, 192, 192), // Silver
                new Color(255, 255, 255)  // White (snow)
            },
            new Color(230, 230, 250))); // Lavender
        
        // Artistic themes
        THEMES.put("DRAGON", new ColorTheme("Dragon Fire",
            new Color(139, 0, 0),       // Dark red
            new Color[]{
                new Color(255, 0, 0),     // Red
                new Color(255, 140, 0),   // Orange
                new Color(255, 215, 0)    // Gold
            },
            Color.BLACK));
        
        THEMES.put("GEOMETRIC", new ColorTheme("Geometric",
            new Color(75, 0, 130),      // Indigo
            new Color(138, 43, 226),    // Blue violet
            Color.WHITE));
        
        THEMES.put("BOTANICAL", new ColorTheme("Botanical",
            new Color(85, 107, 47),     // Dark olive green
            new Color[]{
                new Color(107, 142, 35),  // Olive drab
                new Color(154, 205, 50),  // Yellow green
                new Color(173, 255, 47)   // Green yellow
            },
            new Color(245, 255, 250))); // Mint cream
        
        THEMES.put("FERN", new ColorTheme("Fern Green",
            new Color(46, 125, 50),     // Dark green trunk
            new Color[]{
                new Color(76, 175, 80),   // Green
                new Color(129, 199, 132), // Light green
                new Color(165, 214, 167)  // Very light green
            },
            new Color(232, 245, 233))); // Very light green bg
        
        // Special themes
        THEMES.put("LUSH", new ColorTheme("Lush Tropical",
            new Color(62, 39, 35),      // Dark brown
            new Color[]{
                new Color(0, 100, 0),     // Dark green
                new Color(34, 139, 34),   // Forest green
                new Color(0, 255, 127),   // Spring green
                new Color(144, 238, 144)  // Light green
            },
            new Color(240, 255, 240))); // Honeydew
        
        THEMES.put("WILLOW", new ColorTheme("Weeping Willow",
            new Color(101, 67, 33),     // Brown
            new Color[]{
                new Color(85, 107, 47),   // Dark olive
                new Color(107, 142, 35),  // Olive drab
                new Color(173, 255, 47)   // Green yellow
            },
            new Color(240, 248, 255))); // Alice blue
        
        THEMES.put("ELECTRIC", new ColorTheme("Electric",
            new Color(25, 25, 112),     // Midnight blue
            new Color[]{
                new Color(0, 191, 255),   // Deep sky blue
                new Color(135, 206, 250), // Light sky blue
                new Color(255, 255, 255)  // White
            },
            Color.BLACK));
        
        THEMES.put("CORAL", new ColorTheme("Coral Reef",
            new Color(205, 92, 92),     // Indian red
            new Color[]{
                new Color(255, 127, 80),  // Coral
                new Color(255, 160, 122), // Light salmon
                new Color(255, 182, 193), // Light pink
                new Color(255, 228, 225)  // Misty rose
            },
            new Color(0, 100, 148)));   // Deep ocean blue
        
        THEMES.put("BAMBOO", new ColorTheme("Bamboo Grove",
            new Color(107, 142, 35),    // Olive drab
            new Color[]{
                new Color(124, 252, 0),   // Lawn green
                new Color(127, 255, 0),   // Chart reuse
                new Color(173, 255, 47)   // Green yellow
            },
            new Color(245, 255, 250))); // Mint cream
    }
    
    public static ColorTheme getTheme(String themeName) {
        return THEMES.getOrDefault(themeName, THEMES.get("CLASSIC"));
    }
    
    public static Set<String> getThemeNames() {
        return THEMES.keySet();
    }
    
    public static Color blendColors(Color trunk, Color leaf, float depth, ColorTheme theme) {
        if (theme.useGradient && theme.gradientColors != null) {
            return blendGradient(trunk, theme.gradientColors, depth);
        } else {
            return blendTwoColors(trunk, leaf, Math.min(1.0f, depth / 10f));
        }
    }
    
    private static Color blendGradient(Color trunk, Color[] gradientColors, float depth) {
        if (depth <= 0) return trunk;
        
        float normalizedDepth = Math.min(1.0f, depth / 15f);
        int segments = gradientColors.length;
        float segmentSize = 1.0f / segments;
        
        int segmentIndex = (int) (normalizedDepth / segmentSize);
        segmentIndex = Math.min(segmentIndex, segments - 1);
        
        if (segmentIndex == 0) {
            float t = normalizedDepth / segmentSize;
            return blendTwoColors(trunk, gradientColors[0], t);
        } else {
            float t = (normalizedDepth - segmentIndex * segmentSize) / segmentSize;
            return blendTwoColors(gradientColors[segmentIndex - 1], gradientColors[segmentIndex], t);
        }
    }
    
    private static Color blendTwoColors(Color a, Color b, float t) {
        t = Math.max(0f, Math.min(1f, t));
        int r = (int)(a.getRed() * (1 - t) + b.getRed() * t);
        int g = (int)(a.getGreen() * (1 - t) + b.getGreen() * t);
        int bl = (int)(a.getBlue() * (1 - t) + b.getBlue() * t);
        return new Color(r, g, bl);
    }
}
