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
        String result = String.valueOf(Math.floorDiv(Integer.parseInt(input),divisor));
        if (result.equals("0")){
            return "";
        } else {
            return result;
        }
    }

    @Override
    public String toString() {
        return "Divide{" +
            "divisor=" + divisor +
            '}';
    }
}
