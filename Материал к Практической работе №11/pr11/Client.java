package pr11;

public class Client {
    private final String inn;
    private final String email;
    private final String name;
    public Client(String inn, String email, String name) {
        this.inn = inn; this.email = email; this.name = name;
    }
    public String getInn(){ 
        return inn;
    }
    public String getEmail(){ 
        return email;
    }
    public String getName(){ 
        return name;
    }
}