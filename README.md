# Fractal Tree L-System Generator

A sophisticated Java application for generating and visualizing fractal trees using L-systems (Lindenmayer systems) with advanced features including stochastic rules, multiple color themes, preset configurations, and interactive zoom/pan controls.

![Fractal Tree Generator](https://img.shields.io/badge/Java-Swing-blue)
![License](https://img.shields.io/badge/License-MIT-green)
![Version](https://img.shields.io/badge/Version-1.0-orange)

## 🌟 Features

### 🎨 **Visual Enhancements**
- **18 Color Themes**: Seasonal themes (Spring, Summer, Autumn, Winter), artistic themes (Dragon, Electric, Coral), and natural variations
- **Advanced Coloring**: Gradient-based coloring with smooth transitions from trunk to leaves
- **Theme-based Backgrounds**: Each color theme includes matching background colors

### 🌳 **Preset Library**
- **23+ Tree Presets**: Including classic trees, seasonal variations, artistic patterns, and stochastic models
- **Instant Generation**: One-click preset selection with automatic parameter configuration
- **Diverse Patterns**: From simple binary trees to complex coral growth and dragon curves

### 🎲 **Stochastic L-Systems**
- **Probability-based Rules**: Support for multiple rules per symbol with probability weights
- **Natural Variation**: Creates more realistic, organic-looking trees
- **Stochastic Presets**: Natural Variation, Windy Tree, Dense Bush, Sparse Pine, Wild Growth
- **Format**: `F=0.4:F[+F]F[-F]F|0.3:F[++F][+F]F[-F][--F]|0.2:F[+F]F[-F]`

### 🎮 **Interactive Controls**
- **Zoom & Pan**: Mouse wheel zoom and click-drag panning with 10%-500% zoom range
- **Preset Library**: Easy selection from 23+ categorized tree types
- **Auto-Generation**: Presets automatically generate and apply optimal settings
- **Intuitive Interface**: Well-organized controls with helpful tooltips

## 🚀 **Installation & Usage**

### **Prerequisites**
- Java 8 or higher
- Any operating system (Windows, macOS, Linux)

### **Quick Start**
```bash
# Clone the repository
git clone https://github.com/yourusername/fractal-tree-lsystem.git
cd fractal-tree-lsystem

# Compile (Windows)
build.bat

# Compile (macOS/Linux)
chmod +x build.sh
./build.sh

# Or compile manually
javac *.java

# Run the application
java Main
```

### **Using the Application**
1. **Select Preset**: Choose from 23+ tree patterns in the dropdown
2. **Explore**: Use mouse wheel to zoom, click-drag to pan
3. **Animate**: Try "Growth" or "Derivation" animations
4. **Experiment**: Adjust parameters or try "Random" button
5. **Save**: Export your creations as PNG images

### **Preset Categories**

#### **Classic Trees**
- **Classic Tree**: Traditional symmetric fractal tree
- **Binary Tree**: Simple binary branching
- **Asymmetric Tree**: Natural looking asymmetric growth
- **Bushy Tree**: Dense branching with many subdivisions

#### **Seasonal Trees**
- **Spring Bloom**: Fresh growth with flower colors
- **Summer Oak**: Full foliage with lush greens
- **Autumn Maple**: Colorful fall colors
- **Winter Pine**: Coniferous winter appearance

#### **Artistic Patterns**
- **Dragon Curve**: Famous dragon fractal
- **Sierpinski Arrowhead**: Triangular fractal pattern
- **Levy C Curve**: Elegant C-shaped fractal
- **Lightning Tree**: Electric branching pattern

#### **Stochastic Models**
- **Natural Variation**: Realistic random branching
- **Windy Tree**: Asymmetric wind-affected growth
- **Dense Bush**: Probability-based bushy growth
- **Wild Growth**: Chaotic natural patterns

### **Color Themes**

#### **Seasonal Themes**
- **Spring**: Light greens with pink blossoms on sky blue
- **Summer**: Rich greens with lush foliage
- **Autumn**: Oranges, reds, and golds on warm background
- **Winter**: Grays and whites simulating frost and snow

#### **Artistic Themes**
- **Dragon**: Fiery reds, oranges, and golds on black
- **Electric**: Blues and whites simulating electricity
- **Coral**: Coral pinks and salmons on ocean blue
- **Geometric**: Purple and violet for mathematical patterns

### **Advanced Features**

#### **Stochastic Rules Format**
```
F=probability1:replacement1|probability2:replacement2|probability3:replacement3
```

**Example:**
```
F=0.4:F[+F]F[-F]F|0.3:F[++F][+F]F[-F][--F]|0.3:F[+F]F[-F]
```

#### **Animation Options**
- **Growth Animation**: Watch the tree grow progressively
- **Derivation Animation**: See each L-system iteration step-by-step
- **Speed Control**: Adjustable animation speed (10-500ms)

#### **Parameter Controls**
- **Iterations**: 0-10 (complexity level)
- **Angle**: 0-90 degrees (branching angle)
- **Base Length**: 2-400 pixels (initial branch length)
- **Length Scale**: 10-95% (branch shrinking factor)
- **Randomness**: Natural variation toggle

## 🔧 **Technical Implementation**

### **New Classes Added**
- **`TreePresets.java`**: Comprehensive preset library with 23+ configurations
- **`ColorThemes.java`**: Advanced color theme system with gradient support
- **`StochasticLSystem.java`**: Probability-based L-system implementation

### **Enhanced Classes**
- **`LSystemGenerator.java`**: Added stochastic rule detection and processing
- **`FractalPanel.java`**: Integrated theme-based coloring system
- **`MainFrame.java`**: Enhanced UI with preset and theme selection

### **Key Algorithms**
- **Stochastic Rule Selection**: Weighted random selection based on probabilities
- **Gradient Coloring**: Multi-color gradient blending for realistic appearance
- **Theme Integration**: Automatic theme application with preset selection

## 🎯 **Usage Examples**

### **Creating Natural Trees**
1. Select "Natural Variation" preset
2. Choose "Natural" color theme
3. Adjust randomness and iterations as desired
4. Use "Animate: Growth" for realistic growth simulation

### **Artistic Fractals**
1. Select "Dragon Curve" or "Sierpinski Arrowhead"
2. Choose "Dragon" or "Geometric" theme
3. Higher iterations for more detail
4. Turn off randomness for precise mathematical patterns

### **Seasonal Scenes**
1. Pick seasonal presets (Spring Bloom, Autumn Maple, etc.)
2. Matching seasonal themes are auto-selected
3. Experiment with different parameters for variety

## 🌈 **Color Theme Details**

Each theme includes:
- **Trunk Color**: Base color for main branches
- **Leaf/End Colors**: Colors for smaller branches and leaves
- **Background**: Complementary background color
- **Gradient Support**: Smooth color transitions for natural appearance

## 📊 **Performance Notes**

- **Maximum String Length**: 3,000,000 characters (prevents memory issues)
- **Optimized Rendering**: Efficient graphics with anti-aliasing
- **Stochastic Caching**: Smart probability calculations for smooth performance
- **Animation Optimization**: Configurable frame rates and drawing chunks

## 🎨 **Customization**

### **Adding New Presets**
Add to `TreePresets.java`:
```java
new Preset("Your Tree", "Description", 
          "Axiom", "Rules", angle, iterations, baseLength, lengthScale, 
          randomness, "THEME_NAME")
```

### **Creating New Themes**
Add to `ColorThemes.java`:
```java
THEMES.put("YOUR_THEME", new ColorTheme("Name",
    trunkColor, leafColor, backgroundColor));
```

### **Stochastic Rules**
Format: `Symbol=prob1:replacement1|prob2:replacement2|...`
- Probabilities should sum to 1.0 (auto-normalized if not)
- Use `|` to separate different probability rules
- Use `:` to separate probability from replacement

## 🚀 **Future Enhancement Ideas**

- **3D Rendering**: Convert to 3D visualization
- **Animation Export**: GIF/MP4 creation
- **Environmental Simulation**: Wind, seasons, growth over time
- **Interactive Editing**: Click-to-modify branches
- **Save/Load System**: Custom configuration persistence
- **Plugin Architecture**: Extensible L-system types

## 📝 **Original L-System Concepts**

This application demonstrates key L-system concepts:
- **Axiom**: Starting string/seed
- **Production Rules**: Character replacement rules
- **Iterations**: Recursive application of rules
- **Turtle Graphics**: Geometric interpretation of strings
- **Stochastic Systems**: Probability-based rule selection

## 🎓 **Educational Value**

Perfect for:
- **Computer Science**: Algorithms, recursion, fractals
- **Mathematics**: Fractal geometry, probability theory
- **Biology**: Growth patterns, morphogenesis
- **Art**: Procedural generation, digital art creation

---

**Enjoy exploring the fascinating world of L-systems and fractal trees!** 🌳✨

## 🤝 **Contributing**

We welcome contributions! Please see [CONTRIBUTING.md](CONTRIBUTING.md) for guidelines.

### **Ways to Contribute:**
- 🐛 Report bugs or suggest features
- 🎨 Add new L-system presets or color themes
- 📚 Improve documentation
- 🔧 Optimize performance
- 🎮 Enhance user interface

## 📝 **License**

This project is licensed under the MIT License - see the [LICENSE](LICENSE) file for details.

## 🙏 **Acknowledgments**

- Inspired by Aristid Lindenmayer's L-system work
- Built with Java Swing for cross-platform compatibility
- Community contributions and feedback

## 📞 **Support**

- 🐛 [Report Issues](https://github.com/yourusername/fractal-tree-lsystem/issues)
- 💡 [Request Features](https://github.com/yourusername/fractal-tree-lsystem/issues/new)
- 📖 [View Documentation](https://github.com/yourusername/fractal-tree-lsystem/wiki)

---

⭐ **Star this repository if you found it helpful!** ⭐
