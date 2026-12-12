package advent.day5;

public class Append implements Button {

    private final String value;

    public Append(String value) {
        this.value = value;
    }

    @Override
    public String press(String input) {
        if (input.isEmpty()){
            return value;
        }
        return input + value;
    }

    @Override
    public String toString() {
        return "Append{" +
            "value='" + value + '\'' +
            '}';
    }
}
