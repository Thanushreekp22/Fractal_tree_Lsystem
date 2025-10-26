# Contributing to Fractal Tree L-System Generator

Thank you for your interest in contributing to this project! We welcome contributions from everyone.

## 🚀 Getting Started

### Prerequisites
- Java 8 or higher
- Basic understanding of L-systems and fractal geometry
- Familiarity with Java Swing for UI contributions

### Setting Up Development Environment
1. Fork the repository
2. Clone your fork: `git clone https://github.com/yourusername/fractal-tree-lsystem.git`
3. Navigate to the project directory: `cd fractal-tree-lsystem`
4. Compile the project: `javac *.java`
5. Run the application: `java Main`

## 🎯 How to Contribute

### Reporting Bugs
- Use the GitHub issue tracker
- Include steps to reproduce the bug
- Provide system information (OS, Java version)
- Include screenshots if applicable

### Suggesting Features
- Open an issue with the "enhancement" label
- Describe the feature and its benefits
- Include mockups or examples if possible

### Code Contributions

#### Areas for Contribution
- **New L-System Presets**: Add interesting fractal patterns
- **Color Themes**: Create beautiful color schemes
- **Performance Improvements**: Optimize rendering or generation
- **UI Enhancements**: Improve user experience
- **Documentation**: Improve code comments and guides

#### Coding Standards
- Follow Java naming conventions
- Add comments for complex algorithms
- Include JavaDoc for public methods
- Test your changes thoroughly
- Ensure code compiles without warnings

#### Pull Request Process
1. Create a feature branch: `git checkout -b feature/your-feature-name`
2. Make your changes
3. Test thoroughly
4. Commit with clear messages
5. Push to your fork
6. Create a pull request

### Adding New Presets
To add a new L-system preset:

1. Open `TreePresets.java`
2. Add your preset to the `PRESETS` list:
```java
new Preset("Your Pattern Name", "Description of the pattern",
          "Axiom", "Rules", angle, iterations, baseLength, lengthScale, 
          randomness, "COLOR_THEME")
```
3. Test the preset thoroughly
4. Update documentation if needed

### Adding Color Themes
To add a new color theme:

1. Open `ColorThemes.java`
2. Add your theme to the `THEMES` map:
```java
THEMES.put("YOUR_THEME", new ColorTheme("Theme Name",
    trunkColor, leafColor, backgroundColor));
```

## 📋 Code Review Process

- All submissions require review
- Maintainers will provide feedback
- Address review comments promptly
- Ensure CI checks pass

## 🎨 Design Guidelines

- Maintain consistency with existing UI
- Use meaningful variable names
- Keep methods focused and small
- Follow the existing architecture patterns

## 📚 Resources

- [L-Systems Wikipedia](https://en.wikipedia.org/wiki/L-system)
- [Java Swing Documentation](https://docs.oracle.com/javase/tutorial/uiswing/)
- [Fractal Geometry Resources](https://mathworld.wolfram.com/Fractal.html)

## 🤝 Community

- Be respectful and inclusive
- Help others learn and grow
- Share knowledge and resources
- Celebrate contributions of all sizes

## 📞 Getting Help

- Open an issue for questions
- Check existing issues and documentation
- Be patient and respectful when asking for help

Thank you for contributing to the Fractal Tree L-System Generator! 🌳✨
