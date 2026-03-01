package program_java;

public enum Test_Enum {

    CREATE("GET", 200), NOTFOUND("NotFound", 404);
    private final int code;
    private final String message;
    Test_Enum(String message, int code) {
        this.code = code;
        this.message = message;
    }

    public int code() {
        return code;
    }
    public String message() {
        return message;
    }
}

