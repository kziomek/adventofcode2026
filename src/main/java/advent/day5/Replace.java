package advent.day5;

public class Replace implements Button {
    char oldChar;
    char newChar;

    public Replace(char oldChar, char newChar) {
        this.oldChar = oldChar;
        this.newChar = newChar;
    }

    @Override
    public String press(String input) {
        return input.replace(oldChar, newChar);
    }

    @Override
    public String toString() {
        return "Replace{" +
            "oldChar=" + oldChar +
            ", newChar=" + newChar +
            '}';
    }
}
