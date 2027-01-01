package todo.model;

public class PasswordHash {

    private final String value;

    public PasswordHash(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }
}