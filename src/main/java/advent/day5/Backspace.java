package advent.day5;

public class Backspace implements Button {
    @Override
    public String press(String input) {
        if (input.isEmpty()) {
            return input;
        }
        return input.substring(0, input.length() - 1);
    }

    @Override
    public String toString() {
        return "Backspace{}";
    }
}
