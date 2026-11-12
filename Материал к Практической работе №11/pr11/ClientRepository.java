package pr11;

import java.util.ArrayList;
import java.util.List;

public class ClientRepository {
    private final List<Client> clients = new ArrayList<>();

    public void save(Client c) {
        clients.add(c);
    }

    public Client findByInn(String inn) {
        for (Client c : clients) {
            if (c.getInn().equals(inn)) return c;
        }
        return null;
    }

    public List<Client> findAll() {
        return clients;
    }
}