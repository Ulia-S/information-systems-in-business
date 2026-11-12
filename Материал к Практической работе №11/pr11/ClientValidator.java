package pr11;

public class ClientValidator {
    public static final int NAME_MIN_LENGTH = 25;

    public ValidationResult validate(ClientDraft d) {
        String inn = d.getInn();
        if (inn == null || inn.isEmpty())
            return ValidationResult.fail("Пустой ИНН");
        if (!inn.matches("\\d{10}|\\d{12}"))
            return ValidationResult.fail("ИНН должен быть 10 или 12 цифр");

        String email = d.getEmail();
        if (email == null || email.isEmpty())
            return ValidationResult.fail("Пустой email");
        int at = email.indexOf('@');
        if (at <= 0 || at != email.lastIndexOf('@') || at == email.length() - 1)
            return ValidationResult.fail("Некорректный email");

        String name = d.getName();
        if (name == null || name.isEmpty())
            return ValidationResult.fail("Пустое имя");
        if (name.length() < NAME_MIN_LENGTH)
            return ValidationResult.fail("Имя короче " + NAME_MIN_LENGTH + " символов");

        return ValidationResult.ok();
    }
}