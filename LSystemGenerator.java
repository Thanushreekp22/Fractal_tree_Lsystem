import java.util.HashMap;
import java.util.Map;

public class LSystemGenerator {
    private String axiom;
    private Map<Character, String> rules;
    private StochasticLSystem stochasticSystem;
    private boolean useStochastic = false;
    private static final int MAX_LENGTH = 3_000_000;

    public LSystemGenerator() {
        this.axiom = "F";
        this.rules = new HashMap<>();
        this.rules.put('F', "F[+F]F[-F]F");
    }

    public void setAxiom(String axiom) {
        this.axiom = axiom;
        if (useStochastic && stochasticSystem != null) {
            stochasticSystem.setAxiom(axiom);
        }
    }
    
    public void setSeed(long seed) {
        if (useStochastic && stochasticSystem != null) {
            stochasticSystem.setSeed(seed);
        }
    }

    public void setRules(Map<Character, String> rules) {
        this.rules = rules;
    }

    public void parseRule(String ruleText) {
        // Check if this is a stochastic rule (contains probability notation like 0.5:)
        if (ruleText.contains(":") && ruleText.contains("|")) {
            useStochastic = true;
            stochasticSystem = new StochasticLSystem();
            stochasticSystem.setAxiom(axiom);
            stochasticSystem.parseStochasticRules(ruleText);
        } else {
            // Standard deterministic rules
            useStochastic = false;
            rules.clear();
            String[] lines = ruleText.split("\\r?\\n");
            for (String ln : lines) {
                ln = ln.trim();
                if (ln.isEmpty()) continue;
                String[] parts = ln.split("->");
                if (parts.length < 2) parts = ln.split("=");
                if (parts.length >= 2) {
                    char key = parts[0].trim().charAt(0);
                    String val = parts[1].trim();
                    rules.put(key, val);
                }
            }
        }
    }

    public String generate(int iterations) {
        if (useStochastic && stochasticSystem != null) {
            return stochasticSystem.generate(iterations);
        } else {
            String result = axiom;
            for (int i = 0; i < iterations; i++) {
                StringBuilder next = new StringBuilder(result.length() * 2 + 16);
                for (char c : result.toCharArray()) {
                    String repl = rules.get(c);
                    if (repl != null) next.append(repl);
                    else next.append(c);
                }
                result = next.toString();
                if (result.length() > MAX_LENGTH) break;
            }
            return result;
        }
    }
}
