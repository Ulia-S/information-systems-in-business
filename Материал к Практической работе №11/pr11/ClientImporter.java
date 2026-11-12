package pr11;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class ClientImporter {
    private final ClientCsvParser parser;
    private final ClientValidator validator;
    private final ClientRepository repository;

    public ClientImporter(ClientCsvParser parser,
                          ClientValidator validator,
                          ClientRepository repository) {
        this.parser = parser;
        this.validator = validator;
        this.repository = repository;
    }

    public ImportResult importFile(Path path) throws IOException {
        ImportResult result = new ImportResult();

        try (BufferedReader reader = Files.newBufferedReader(path)) {
            reader.readLine();
            String line;
            int lineNo = 1;

            while ((line = reader.readLine()) != null) {
                lineNo++;
                try {
                    ClientDraft draft = parser.parse(line, lineNo);
                    ValidationResult vr = validator.validate(draft);

                    if (!vr.isOk()) {
                        result.addError(lineNo, vr.getReason());
                        continue;
                    }

                    if (repository.findByInn(draft.getInn()) != null) {
                        result.addError(lineNo, "Дубликат ИНН");
                        continue;
                    }

                    repository.save(new Client(
                            draft.getInn(), draft.getEmail(), draft.getName()));
                    result.addAccepted();

                } catch (RuntimeException e) {
                    result.addError(lineNo, e.getMessage());
                }
            }
        }
        return result;
    }
}
