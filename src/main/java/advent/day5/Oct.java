package advent.day5;

public class Oct implements Button {
    @Override
    public String press(String input) {
        if (input.isEmpty() || input.equals("0")) {
            return input;
        }
        return Integer.toOctalString(Integer.parseInt(input));
    }

    @Override
    public String toString() {
        return "Oct{}";
    }
}
