package model;

public class NumberModel {

    private final String normalizedInput;
    private final String original;
    private final String sorted;
    private final String reversed;
    private final String primes;
    private final int min;
    private final int max;
    private final int gcd;
    private final String lcm;
    private final String note;

    public NumberModel(String normalizedInput, String original, String sorted, String reversed,
            String primes, int min, int max, int gcd, String lcm, String note) {
        this.normalizedInput = normalizedInput;
        this.original = original;
        this.sorted = sorted;
        this.reversed = reversed;
        this.primes = primes;
        this.min = min;
        this.max = max;
        this.gcd = gcd;
        this.lcm = lcm;
        this.note = note;
    }

    public String getNormalizedInput() {
        return normalizedInput;
    }

    public String getOriginal() {
        return original;
    }

    public String getSorted() {
        return sorted;
    }

    public String getReversed() {
        return reversed;
    }

    public String getPrimes() {
        return primes;
    }

    public int getMin() {
        return min;
    }

    public int getMax() {
        return max;
    }

    public int getGcd() {
        return gcd;
    }

    public String getLcm() {
        return lcm;
    }

    public String getNote() {
        return note;
    }
}
