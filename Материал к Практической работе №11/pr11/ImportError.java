package pr11;

public class ImportError {
    private final int lineNo;
    private final String reason;

    public ImportError(int lineNo, String reason) {
        this.lineNo = lineNo;
        this.reason = reason;
    }

    public int getLineNo(){
        return lineNo;
    }
    public String getReason(){
        return reason;
    }
}