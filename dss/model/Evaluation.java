package dss.model;

public class Evaluation {
    public int alternativeId;
    public int criterionId;
    public double value;

    public Evaluation(int alternativeId, int criterionId, double value) {
        this.alternativeId = alternativeId;
        this.criterionId = criterionId;
        this.value = value;
    }
}