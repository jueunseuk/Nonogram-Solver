package nonogram;

public enum ExceptionMessage {
    INVALID_NUMBER_FORMAT("숫자만 입력 가능합니다."),
    INVALID_NUMBER_VALUE("논리적으로 유효하지 않은 숫자가 입력됐습니다."),
    ELEMENT_COUNT_MISMATCH("입력 가능한 요소의 개수와 다릅니다."),
    NEGATIVE_NUMBER_INPUT("음수가 입력되었습니다."),
    EMPTY_INPUT("아무것도 입력되지 않았습니다."),
    INVALID_ELEMENT_VALUE("요소들의 합이 논리적으로 가능한 값보다 큽니다."),
    UNEXPECTED_EXCEPTION_OCCUR("예기치 못한 예외가 발생했습니다.");
    ;

    private final String message;

    ExceptionMessage(String message) {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }
}
