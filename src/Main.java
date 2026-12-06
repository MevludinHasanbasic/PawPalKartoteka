import com.mongodb.client.MongoDatabase;

public class Main {
    public static void main(String[] args) {
        PasDAO dao = new PasDAO();
        dao.inicijalizujPocetnePodatke();

        for (Pas p : dao.dohvatiSvePse()) {
            System.out.println(p.getIme() + " | " + p.getDob() + " god. |" + p.getPasmina() + " | " + p.getStatus() + " | " + p.getVelicina());
        }
    }
}
