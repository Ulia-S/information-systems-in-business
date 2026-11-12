package pr11;

public class ClientCsvParser {
    public ClientDraft parse(String line, int lineNo) {
        String[] parts = line.split(";", -1);
        if (parts.length != 3) {
            throw new IllegalArgumentException("Ожидалось 3 поля, найдено " + parts.length);
        }
        return new ClientDraft(parts[0].trim(), parts[1].trim(), parts[2].trim());
    }
}