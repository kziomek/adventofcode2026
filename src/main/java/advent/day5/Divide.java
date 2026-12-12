package advent.day5;

public class Divide implements Button {
    private final int divisor;

    public Divide(int divisor) {
        this.divisor = divisor;
    }


    @Override
    public String press(String input) {
        if (input.isEmpty()) {
            return input;
        }
        return String.valueOf(Math.floorDiv(Integer.parseInt(input),divisor));
    }

    @Override
    public String toString() {
        return "Divide{" +
            "divisor=" + divisor +
            '}';
    }
}
