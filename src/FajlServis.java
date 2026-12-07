import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.zip.DataFormatException;

public class FajlServis {
    private static final DateTimeFormatter FORMAT_VREMENA = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
    //upisuje radnje u log.txt
    public static void zapisiLog(String poruka) {
        try (PrintWriter out =  new PrintWriter(new FileWriter("log.txt", true))) {
            String vrijeme = LocalDateTime.now().format(FORMAT_VREMENA);
            out.println("[" + vrijeme + "] " + poruka);
        }   catch(IOException e){
            System.out.println("Greška pri upisivanju u log.txt" + e.getMessage());
        }
    }
    //pravi izvjestaj_sklonista.txt i stavlja u njega spisak pasa i statistiku
    public static void izveziIzvjestaj(List<Pas> sviPsi) {
        int ukupno = sviPsi.size();
        int uSklonistu = 0;
        int udomljeni = 0;
        int naLijecenju = 0;
        int mali = 0;
        int srednji = 0;
        int veliki = 0;

        for (Pas p : sviPsi) {
            if ("U skloništu".equals(p.getStatus())) uSklonistu++;
            else if ("Udomljen".equals(p.getStatus())) udomljeni++;
            else if ("Na liječenju".equals(p.getStatus())) naLijecenju++;

            if ("Mali".equals(p.getVelicina())) mali++;
            else if ("Srednji".equals(p.getVelicina())) srednji++;
            else if ("Veliki".equals(p.getVelicina())) veliki++;
        }
        try (PrintWriter out = new PrintWriter(new FileWriter("izvjestaj_sklonista.txt"))) {
            out.println("Ukupno pasa: " + ukupno);
            out.println("U skloništu: " + uSklonistu);
            out.println("Udomljeni: " + udomljeni);
            out.println("Na liječenju: " + naLijecenju);
            out.println();
            out.println("Po veličini:");
            out.println("Mali: " + mali);
            out.println("Srednji: " + srednji);
            out.println("Veliki: " + veliki);
            out.println();
            out.println("=== DETALJAN SPISAK PASA ===");

            for (Pas p : sviPsi) {
                out.println(p.getIme()
                        + " | Dob: " + p.getDob() + " god."
                        + " | Pasmina: " + p.getPasmina()
                        + " | Status: " + p.getStatus()
                        + " | Veličina: " + p.getVelicina()
                        + " | Udomljenje: " + p.getInfoUdomljenja());
            }
        } catch (IOException e) {
            System.out.println("Greška pri izvozu izvještaja: " + e.getMessage());
        }
    }
}
