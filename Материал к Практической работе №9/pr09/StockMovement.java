package pr09;

import java.time.LocalDateTime;

public class StockMovement {
    private final String code;
    private final int delta;
    private final LocalDateTime at;

    public StockMovement(String code, int delta) {
        this.code = code;
        this.delta = delta;
        this.at = LocalDateTime.now();
    }

    public String getCode() { return code; }
    public int getDelta() { return delta; }
    public LocalDateTime getAt() { return at; }
}