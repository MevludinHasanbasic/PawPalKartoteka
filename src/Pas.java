import org.bson.types.ObjectId;

public class Pas {
    //opis psa
    private ObjectId id;
    private String ime;
    private int dob;
    private String pasmina;
    private String status;
    private String velicina;

    //podatci o udomljenju
    private String udomiteljIme;
    private String udomiteljLicnaKarta;
    private String udomiteljTelefon;
    private String datumUdomljenja;

    //default konstruktor
    public Pas(){
    }
    //konstruktor za novog psa
    public Pas(String ime, int dob, String pasmina, String status, String velicina){
        this.ime = ime;
        this.dob = dob;
        this.pasmina = pasmina;
        this.status = status;
        this.velicina = velicina;
        this.udomiteljIme = "";
        this.udomiteljLicnaKarta = "";
        this.udomiteljTelefon = "";
        this.datumUdomljenja = "";
    }
    //konstruktor za postojećeg psa
    public Pas(ObjectId id, String ime, int dob, String pasmina, String status, String velicina, String udomiteljIme, String udomiteljLicnaKarta, String udomiteljTelefon, String datumUdomljenja){
    this.id = id;
    this.ime = ime;
    this.dob = dob;
    this.pasmina = pasmina;
    this.status = status;
    this.velicina = velicina;

    if(udomiteljIme != null) {
        this.udomiteljIme = udomiteljIme;
    } else {
        this.udomiteljIme = "";
    }
    if (udomiteljLicnaKarta != null) {
        this.udomiteljLicnaKarta = udomiteljLicnaKarta;
    } else {
        this.udomiteljLicnaKarta = "";
    }
    if (udomiteljTelefon != null) {
        this.udomiteljTelefon = udomiteljTelefon;
    } else {
        this.udomiteljTelefon = "";
    }
    if (datumUdomljenja != null) {
        this.datumUdomljenja = datumUdomljenja;
    } else {
        this.datumUdomljenja = "";
    }
    }
    //getteri i setteri
    public ObjectId getId() {return id;}
    public void setId(ObjectId id) {this.id = id;}

    public String getIme() {return ime;}
    public void setIme(String ime) {this.ime = ime;}

    public int getDob() {return dob;}
    public void setDob(int dob) {this.dob = dob;}

    public String getPasmina() {return pasmina;}
    public void setPasmina(String  pasmina) {this.pasmina = pasmina;}

    public String getStatus() {return status;}
    public void setStatus(String status) {this.status = status;}

    public String  getVelicina() {return velicina;}
    public void setVelicina(String velicina) {this.velicina = velicina;}

    public String getUdomiteljIme() {return udomiteljIme;}
    public void setUdomiteljIme(String udomiteljIme) {this.udomiteljIme = udomiteljIme;}

    public String getUdomiteljLicnaKarta() {return udomiteljLicnaKarta;}
    public void setUdomiteljLicnaKarta(String udomiteljLicnaKarta) {this.udomiteljLicnaKarta = udomiteljLicnaKarta;}

    public String getDatumUdomljenja() {return datumUdomljenja;}
    public void setDatumUdomljenja() {this.datumUdomljenja = datumUdomljenja;}

    //metoda spaja sve podatke o udomitelju
    public String getInfoUdomljenja() {
        if (udomiteljIme == null || udomiteljIme.isEmpty()){
            return "-";
        }
        return udomiteljIme + " (LK: " + udomiteljLicnaKarta + ", Tel: " + udomiteljTelefon + ", Datum: " + datumUdomljenja + ")";
    }
}
