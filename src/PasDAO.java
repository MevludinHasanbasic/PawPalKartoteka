import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import com.mongodb.client.model.Filters;
import com.mongodb.client.model.Updates;
import org.bson.Document;
import org.bson.types.ObjectId;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class PasDAO {
    //kolekcija "psi" u MongoDB
    private final MongoCollection<Document> kolekcija;

    //konstruktor te se povezuje na konekciju psi
    public PasDAO(){
        MongoDatabase db = MongoKonekcija.getDatabase();
        this.kolekcija = db.getCollection("psi");
    }

    //ubacivanje 4 početna psa
    public void inicijalizujPocetnePodatke(){
        if(kolekcija.countDocuments() == 0) {
            dodajPsa(new Pas("Rex", 3, "Mješanac", "U skloništu", "Srednji"));
            dodajPsa(new Pas("Luna", 2, "Labrador", "U skloništu", "Veliki"));
            dodajPsa(new Pas("Boris", 7, "Mješanac", "U skloništu", "Srednji"));
            dodajPsa(new Pas("Zara", 1, "Husky", "U skloništu", "Veliki"));
        }
    }
    //Upis
    public void dodajPsa(Pas pas){
    Document doc = new Document ("ime", pas.getIme())
        .append("dob", pas.getDob())
        .append("pasmina", pas.getPasmina())
        .append("status", pas.getStatus())
        .append("velicina", pas.getVelicina())
        .append("udomiteljIme", "")
        .append("udomiteljLicnaKarta", "")
        .append("udomiteljTelefon", "")
        .append("datumUdomljenja", "");
    kolekcija.insertOne(doc);
    FajlServis.zapisiLog("Upis: Dodan pas " + pas.getIme() + " (" + pas.getPasmina() + ")");
    }

    //čitanje
    public List<Pas> dohvatiSvePse() {
        List<Pas> lista = new ArrayList<>();
        for(Document doc : kolekcija.find()) {
            Pas p = new Pas(
                    doc.getObjectId("_id"),
                    doc.getString("ime"),
                    doc.getInteger("dob", 0),
                    doc.getString("pasmina"),
                    doc.getString("status"),
                    doc.getString("velicina"),
                    doc.getString("udomiteljIme"),
                    doc.getString("udomiteljLicnaKarta"),
                    doc.getString("udomiteljTelefon"),
                    doc.getString("datumUdomljenja")
            );
            lista.add(p);
        }
        return lista;
    }

    //brisanje
    public void obrisiPsa(ObjectId id) {
        kolekcija.deleteOne(Filters.eq("_id", id));
        FajlServis.zapisiLog("Brisanje: Obrisan pas sa ID-jem " + id);
    }

    //udomljavanje, mijenja status
    public void udomiPsa(ObjectId id, String udomiteljIme, String licnaKarta, String telefon){
        String danasnjiDatum = LocalDate.now().toString();
        kolekcija.updateOne(
                Filters.eq("_id", id),
                Updates.combine(
                        Updates.set("status", "Udomljen"),
                        Updates.set("udomiteljIme", udomiteljIme),
                        Updates.set("udomiteljLicnaKarta", licnaKarta),
                        Updates.set("udomiteljTelefon", telefon),
                        Updates.set("datumUdomljenja", danasnjiDatum)
                )
        );
        FajlServis.zapisiLog("Udomljavanje: Udomljen pas (ID: " + id + "), udomitelj: " + udomiteljIme);
    }
    public void azurirajPsa(Pas pas) {
        kolekcija.updateOne(
                Filters.eq("_id", pas.getId()),
                Updates.combine(
                        Updates.set("ime", pas.getIme()),
                        Updates.set("dob", pas.getDob()),
                        Updates.set("pasmina",pas.getPasmina()),
                        Updates.set("status",pas.getStatus()),
                        Updates.set("velicina", pas.getVelicina())
                )
        );
        FajlServis.zapisiLog("Ažuriranje: Izmijenjen pas " + pas.getIme() + " (Status: " + pas.getStatus() + ")");
    }
}
