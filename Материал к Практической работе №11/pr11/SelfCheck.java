package pr11;

import java.nio.file.Files;
import java.nio.file.Path;

public class SelfCheck {
    public static void main(String[] args) throws Exception {
        Path csv = Files.createTempFile("clients", ".csv");
        Files.writeString(csv,
                "inn;email;name\n" +
                "1234567890;ivan@mail.ru;Иван Иванович Иванов-Петров\n" +
                "123456789;petr@mail.ru;Пётр Петров\n" +  
                "123456789012;anna@mail.ru;Анна Сергеевна Кузнецова\n" +
                "1234567890;dup@mail.ru;Дубликат Иванович Тестов\n" +
                "1234567890;badmail.ru;Иван Иванович Иванов-Петров\n" 
        );

        ClientRepository repo = new ClientRepository();
        ClientImporter importer = new ClientImporter(
                new ClientCsvParser(), new ClientValidator(), repo);

        ImportResult r = importer.importFile(csv);

        boolean ok = r.getAccepted() == 2
                  && r.getErrors().size() == 3;

        System.out.println("accepted = " + r.getAccepted());
        for (ImportError e : r.getErrors()) {
            System.out.println("line " + e.getLineNo() + ": " + e.getReason());
        }
        System.out.println(ok ? "PASS" : "FAIL");
    }
}