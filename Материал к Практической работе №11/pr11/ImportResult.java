package pr11;

import java.util.ArrayList;
import java.util.List;

public class ImportResult {
    private int accepted = 0;
    private final List<ImportError> errors = new ArrayList<>();

    public void addAccepted(){
        accepted++;
    }
    public void addError(int lineNo, String r){
        errors.add(new ImportError(lineNo, r));
    }

    public int getAccepted(){
        return accepted;
    }
    public List<ImportError> getErrors(){
        return errors;
    }
}