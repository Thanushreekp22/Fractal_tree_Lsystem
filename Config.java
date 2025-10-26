public class Config {
    public String axiom = "F";
    public String rulesText = "F=F[+F]F[-F]F";
    public double angleDeg = 25;
    public int iterations = 4;
    public double baseLength = 80;
    public double lengthScale = 0.6;
    public boolean randomness = true;

    public static Config classic() {
        return new Config();
    }
}
