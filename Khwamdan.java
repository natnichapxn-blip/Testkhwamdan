public class Khwamdan {

    public void validate(int systolic, int diastolic) {
        if (systolic < 70 || systolic > 250) {
            throw new IllegalArgumentException("systolic must be 70-250");
        }
        if (diastolic < 40 || diastolic > 150) {
            throw new IllegalArgumentException("diastolic must be 40-150");
        }
        if (systolic <= diastolic) {
            throw new IllegalArgumentException("systolic must be greater than diastolic");
        }
    }

    public double calculateMap(int systolic, int diastolic) {
        validate(systolic, diastolic);
        double map = (systolic + 2.0 * diastolic) / 3.0;
        return Math.round(map * 10.0) / 10.0;
    }

    public String classify(int systolic, int diastolic) {
        validate(systolic, diastolic);
        if (systolic >= 140 || diastolic >= 90) {
            return "HIGH";
        }
        if (systolic < 90 || diastolic < 60) {
            return "LOW";
        }
        if (systolic >= 120 || diastolic >= 80) {
            return "AT_RISK";
        }
        return "NORMAL";
    }
}
