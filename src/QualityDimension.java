import java.util.ArrayList;

public class QualityDimension {
    private String name;
    private String isoCode;
    private double weight;
    private ArrayList<Criterion> criteria;

    public QualityDimension(String name, String isoCode, double weight) {
        this.name = name;
        this.isoCode = isoCode;
        this.weight = weight;
        criteria = new ArrayList<>();
    }
    public String getName() {return name;}
    public String getIsoCode() {return isoCode;}
    public double getWeight() {return weight;}
    public ArrayList<Criterion> getCriteria() {return criteria;}

    public void addCriterion(Criterion criterion) {
        criteria.add(criterion);
    }
    public double calculateDimensionScore() {
        double totalScore = 0;
        double totalWeight = 0;

        for (Criterion c : criteria) {
            totalScore += c.calculateScore() * c.getWeight();
            totalWeight += c.getWeight();
        }

        return totalScore / totalWeight;
    }
    public String getQualityLabel() {
        double score = calculateDimensionScore();

        if (score >= 4.5) return "Excellent Quality";
        else if (score >= 3.5) return "Good Quality";
        else if (score >= 2.5) return "Needs Improvement";
        else return "Poor Quality";
    }
    @Override
    public String toString() {
        return "--- " + name + " [" + isoCode + "] (Weight: " + (int)weight + ") ---";
    }
}
