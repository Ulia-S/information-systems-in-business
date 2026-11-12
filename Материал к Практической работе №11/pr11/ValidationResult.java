package pr11;

public class ValidationResult {
    private final boolean ok;
    private final String reason;
    private ValidationResult(boolean ok, String reason) {
        this.ok = ok; this.reason = reason;
    }
    public static ValidationResult ok(){ 
        return new ValidationResult(true, ""); 
    }
    public static ValidationResult fail(String r){ 
        return new ValidationResult(false, r); 
    }
    public boolean isOk(){
        return ok;
    }
    public String getReason(){
        return reason;
    }
}