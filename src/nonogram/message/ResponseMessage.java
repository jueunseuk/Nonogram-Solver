package nonogram.message;

public class ResponseMessage {
    public static final String INVALID_VALUE = """
            =========================SYSTEM MESSAGE=========================
            잘못된 값입니다.
            다시 입력해주세요.
            ================================================================
            """;

    public static final String TOO_LONG_ELEMENTS_SUM = """
            =========================SYSTEM MESSAGE=========================
            요소의 길이 합이 배열의 길이를 초과합니다.
            ================================================================
            """;
}
