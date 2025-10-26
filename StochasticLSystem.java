import java.util.*;

public class StochasticLSystem {
    
    public static class Rule {
        public String replacement;
        public double probability;
        
        public Rule(String replacement, double probability) {
            this.replacement = replacement;
            this.probability = probability;
        }
    }
    
    private String axiom;
    private Map<Character, List<Rule>> stochasticRules;
    private Random random;
    private static final int MAX_LENGTH = 3_000_000;
    
    public StochasticLSystem() {
        this.axiom = "F";
        this.stochasticRules = new HashMap<>();
        this.random = new Random();
        
        // Default stochastic rule for natural variation
        List<Rule> fRules = new ArrayList<>();
        fRules.add(new Rule("F[+F]F[-F]F", 0.6));
        fRules.add(new Rule("F[++F][+F]F[-F][--F]", 0.25));
        fRules.add(new Rule("F[+F]F[-F]", 0.15));
        this.stochasticRules.put('F', fRules);
    }
    
    public void setAxiom(String axiom) {
        this.axiom = axiom;
    }
    
    public void setSeed(long seed) {
        this.random = new Random(seed);
    }
    
    public void addStochasticRule(char symbol, String replacement, double probability) {
        stochasticRules.computeIfAbsent(symbol, k -> new ArrayList<>())
                      .add(new Rule(replacement, probability));
    }
    
    public void clearRules() {
        stochasticRules.clear();
    }
    
    public void parseStochasticRules(String ruleText) {
        // Format: F=0.6:F[+F]F[-F]F|0.3:F[++F]F[--F]|0.1:F
        clearRules();
        String[] lines = ruleText.split("\\r?\\n");
        
        for (String line : lines) {
            line = line.trim();
            if (line.isEmpty()) continue;
            
            String[] parts = line.split("=");
            if (parts.length >= 2) {
                char symbol = parts[0].trim().charAt(0);
                String rulesPart = parts[1].trim();
                
                // Parse probability rules separated by |
                String[] probabilityRules = rulesPart.split("\\|");
                double totalProb = 0.0;
                
                for (String probRule : probabilityRules) {
                    String[] probParts = probRule.split(":");
                    if (probParts.length >= 2) {
                        try {
                            double prob = Double.parseDouble(probParts[0].trim());
                            String replacement = probParts[1].trim();
                            addStochasticRule(symbol, replacement, prob);
                            totalProb += prob;
                        } catch (NumberFormatException e) {
                            // Skip invalid probability format
                        }
                    }
                }
                
                // Normalize probabilities if they don't sum to 1
                if (totalProb > 0 && Math.abs(totalProb - 1.0) > 0.001) {
                    List<Rule> rules = stochasticRules.get(symbol);
                    if (rules != null) {
                        for (Rule rule : rules) {
                            rule.probability /= totalProb;
                        }
                    }
                }
            }
        }
    }
    
    public String generate(int iterations) {
        String result = axiom;
        
        for (int i = 0; i < iterations; i++) {
            StringBuilder next = new StringBuilder(result.length() * 2 + 16);
            
            for (char c : result.toCharArray()) {
                String replacement = selectStochasticReplacement(c);
                next.append(replacement);
            }
            
            result = next.toString();
            if (result.length() > MAX_LENGTH) break;
        }
        
        return result;
    }
    
    private String selectStochasticReplacement(char symbol) {
        List<Rule> rules = stochasticRules.get(symbol);
        if (rules == null || rules.isEmpty()) {
            return String.valueOf(symbol); // No rule, return original symbol
        }
        
        double rand = random.nextDouble();
        double cumulative = 0.0;
        
        for (Rule rule : rules) {
            cumulative += rule.probability;
            if (rand <= cumulative) {
                return rule.replacement;
            }
        }
        
        // Fallback to last rule if probabilities don't sum to 1
        return rules.get(rules.size() - 1).replacement;
    }
    
    // Predefined stochastic presets
    public static StochasticLSystem createNaturalTree() {
        StochasticLSystem system = new StochasticLSystem();
        system.setAxiom("F");
        system.clearRules();
        
        // Natural branching with variation
        system.addStochasticRule('F', "F[+F]F[-F]F", 0.4);
        system.addStochasticRule('F', "F[++F][+F]F[-F][--F]", 0.3);
        system.addStochasticRule('F', "F[+F]F[-F]", 0.2);
        system.addStochasticRule('F', "F[+++F][+F]F[-F][---F]", 0.1);
        
        return system;
    }
    
    public static StochasticLSystem createWindyTree() {
        StochasticLSystem system = new StochasticLSystem();
        system.setAxiom("F");
        system.clearRules();
        
        // Asymmetric growth simulating wind effect
        system.addStochasticRule('F', "F[++F]F[+F]F[-F]", 0.5);
        system.addStochasticRule('F', "F[+++F][++F]F[+F]F[-F]", 0.3);
        system.addStochasticRule('F', "F[+F]F[-F]F", 0.2);
        
        return system;
    }
    
    public static StochasticLSystem createBushyTree() {
        StochasticLSystem system = new StochasticLSystem();
        system.setAxiom("F");
        system.clearRules();
        
        // Dense, bushy growth
        system.addStochasticRule('F', "F[+F[+F]]F[-F[-F]]F", 0.4);
        system.addStochasticRule('F', "F[++F][+F]F[-F][--F]", 0.35);
        system.addStochasticRule('F', "F[+F]F[+F]F[-F]F[-F]", 0.25);
        
        return system;
    }
    
    public static StochasticLSystem createSparseTree() {
        StochasticLSystem system = new StochasticLSystem();
        system.setAxiom("F");
        system.clearRules();
        
        // Sparse, minimal branching
        system.addStochasticRule('F', "F[+F]F[-F]", 0.6);
        system.addStochasticRule('F', "F[+F]F", 0.25);
        system.addStochasticRule('F', "F[-F]F", 0.15);
        
        return system;
    }
}
