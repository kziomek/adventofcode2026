package advent.day5;

public class ButtonFactory {

    public static Button create(String input) {
        if (input.equals("[oct]")) {
            return new Oct();
        }
        if (input.equals("[bksp]")) {
            return new Backspace();
        }
        if (input.contains("*")) {
            return createMultiplyButton(input);
        }
        if (input.contains("/")) {
            return createDivideButton(input);
        }
        if (input.contains("->")) {
            return createReplaceButton(input);
        }
        return createAppendButton(input);
    }

    private static Button createAppendButton(String input) {
        String extracted = input.substring(1, 2);
        return new Append(extracted);
    }

    private static Button createReplaceButton(String input) {
        String extractedOld = input.substring(input.indexOf('-') - 1, input.indexOf('-'));
        String extractedNew = input.substring(input.indexOf('>') + 1, input.indexOf('>') + 2);
        return new Replace(extractedOld.charAt(0), extractedNew.charAt (0));
    }

    private static Button createDivideButton(String input) {
        String extractedValue = input.substring(input.indexOf('/') + 1, input.indexOf('/') + 2);
        return new Divide(Integer.parseInt(extractedValue));
    }

    private static Button createMultiplyButton(String input) {
        String extractedValue = input.substring(input.indexOf('*') + 1, input.indexOf('*') + 2);
        return new Multiply(Integer.parseInt(extractedValue));
    }
}
