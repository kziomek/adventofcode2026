package advent.day5;

public class Replace implements Button {
    String oldChar;
    String newChar;

    public Replace(String oldChar, String newChar) {
        this.oldChar = oldChar;
        this.newChar = newChar;
    }

    @Override
    public String press(String input) {
        if (input.isEmpty() && oldChar.equals("0")) {
            return newChar;
        }
        return input.replaceAll(oldChar, newChar);
    }

    @Override
    public String toString() {
        return "Replace{" +
            "oldChar=" + oldChar +
            ", newChar=" + newChar +
            '}';
    }
}
