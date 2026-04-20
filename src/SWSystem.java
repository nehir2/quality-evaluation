import java.util.ArrayList;

public class SWSystem {
    private String name;
    private String category;
    private String version;
    private ArrayList<QualityDimension> dimensions;

    public SWSystem(String name, String category, String version) {
        this.name = name;
        this.category = category;
        this.version = version;
        this.dimensions = new ArrayList<>();
    }

    public String getName() { return name; }
    public String getCategory() { return category; }
    public String getVersion() { return version; }
    public ArrayList<QualityDimension> getDimensions() { return dimensions; }

    public void addDimension(QualityDimension dimension) {
        dimensions.add(dimension);
    }

    public double calculateOverallScore() {
        double totalScore = 0;
        double totalWeight = 0;

        for (QualityDimension d : dimensions) {
            totalScore += d.calculateDimensionScore() * d.getWeight();
            totalWeight += d.getWeight();
        }

        return Math.round((totalScore / totalWeight) * 10.0) / 10.0;
    }

    public QualityDimension findWeakestDimension() {
        QualityDimension weakest = dimensions.get(0);

        for (QualityDimension d : dimensions) {
            if (d.calculateDimensionScore() < weakest.calculateDimensionScore()) {
                weakest = d;
            }
        }

        return weakest;
    }

    public String getQualityLabel(double score) {
        if (score >= 4.5) return "Excellent Quality";
        else if (score >= 3.5) return "Good Quality";
        else if (score >= 2.5) return "Needs Improvement";
        else return "Poor Quality";
    }

    public void printReport() {
        System.out.println("========================================");
        System.out.println("SOFTWARE QUALITY EVALUATION REPORT (ISO/IEC 25010)");
        System.out.println("System: " + name + " v" + version + " (" + category + ")");
        System.out.println("========================================");

        for (QualityDimension d : dimensions) {
            System.out.println(d.toString());
            for (Criterion c : d.getCriteria()) {
                System.out.println(c.toString());
            }
            System.out.printf(">> Dimension Score: %.1f/5 [%s]%n",
                    d.calculateDimensionScore(), d.getQualityLabel());
            System.out.println();
        }

        double overallScore = calculateOverallScore();
        System.out.println("========================================");
        System.out.printf("OVERALL QUALITY SCORE: %.1f/5 [%s]%n",
                overallScore, getQualityLabel(overallScore));
        System.out.println("========================================");

        QualityDimension weakest = findWeakestDimension();
        double weakestScore = weakest.calculateDimensionScore();
        double gap = 5.0 - weakestScore;

        System.out.println("GAP ANALYSIS (ISO/IEC 25010)");
        System.out.println("========================================");
        System.out.printf("Weakest Characteristic : %s [%s]%n",
                weakest.getName(), weakest.getIsoCode());
        System.out.printf("Score: %.1f/5 | Gap: %.1f%n", weakestScore, gap);
        System.out.println("Level: " + weakest.getQualityLabel());
        System.out.println(">> This characteristic requires the most improvement.");
        System.out.println("========================================");
    }
}
