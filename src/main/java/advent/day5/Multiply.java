package advent.day5;

public class Multiply implements Button {

    int multiplier;

    public Multiply(int multiplier) {
        this.multiplier = multiplier;
    }


    @Override
    public String press(String input) {
        if (input.isEmpty()) {
            return input;
        }

        return String.valueOf(Integer.parseInt(input) * multiplier);
    }

    @Override
    public String toString() {
        return "Multiply{" +
            "multiplier=" + multiplier +
            '}';
    }
}
