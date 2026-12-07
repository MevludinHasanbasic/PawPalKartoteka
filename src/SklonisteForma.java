import javax.swing.*;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

public class SklonisteForma {
    private JPanel glavniPanel;
    private JTextField txtDob;
    private JTextField txtIme;
    private JTextField txtPasmina;
    private JComboBox cmbStatus;
    private JComboBox cmbVelicina;
    private JTable table1;
    private JButton btnOcisti;
    private JButton btnUdomi;
    private JButton btnObrisi;
    private JButton BtnAzuriraj;
    private JButton btnDodaj;
    private JButton btnExport;

    private final PasDAO pasDAO;
    private List<Pas> trenutnaListaPasa;
    private DefaultTableModel modelTabele;

    //konstruktor forme
    public SklonisteForma(){
        this.pasDAO = new PasDAO();
        this.pasDAO.inicijalizujPocetnePodatke();

        podesiKomponente();
        osvjeziTablelu();
        poveziDogadaje();
    }

    //getter koji nam treba za main
    public JPanel getGlavniPanel(){
        return glavniPanel;
    }

    //popunjava comboboxove i definise kolone u tabeli
    public void podesiKomponente(){
        cmbStatus.addItem("U skloništu");
        cmbStatus.addItem("Na liječenju");
        cmbStatus.addItem("Udomljen");

        cmbVelicina.addItem("Mali");
        cmbVelicina.addItem("Srednji");
        cmbVelicina.addItem("Veliki");

        String[] kolone = {"Ime", "Dob", "Pasmina", "Status", "Veličina", "Historija udomljenja"};
        modelTabele = new DefaultTableModel(kolone, 0){
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        table1.setModel(modelTabele);
        table1.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        table1.setRowHeight(24);
    }

    //povezuje klikove sa odredenim metodama
    private void poveziDogadaje(){
            btnDodaj.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    dodajPsa();
                }
            });
            BtnAzuriraj.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    azurirajPsa();
                }
            });
            btnObrisi.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    obrisiPsa();
                }
            });
            btnUdomi.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    udomiPsa();
                }
            });
            btnOcisti.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    ocistiPolja();
                }
            });
            btnExport.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    exportIzvjestaja();
                }
            });
        //klikanjem na psa u tabeli ispisuju se podaci u gornja polja
                table1.getSelectionModel().addListSelectionListener(new ListSelectionListener() {
                @Override
                public void valueChanged(ListSelectionEvent e) {
                    if (!e.getValueIsAdjusting()) {
                        popuniFormuIzTabele();
                    }
                }
            });
    }

    //povlaci sve pse iz baze i puni tabele
    private void osvjeziTablelu(){
        modelTabele.setRowCount(0);
        trenutnaListaPasa = pasDAO.dohvatiSvePse();

        for(Pas p : trenutnaListaPasa){
            modelTabele.addRow(new Object[]{
                    p.getIme(),
                    p.getDob(),
                    p.getPasmina(),
                    p.getStatus(),
                    p.getVelicina(),
                    p.getInfoUdomljenja()
            });
        }
    }

    private void popuniFormuIzTabele() {
        int red = table1.getSelectedRow();
        if (red >= 0){
            Pas odabrani = trenutnaListaPasa.get(red);
            txtIme.setText(odabrani.getIme());
            txtDob.setText(String.valueOf(odabrani.getDob()));
            txtPasmina.setText(odabrani.getPasmina());
            cmbStatus.setSelectedItem(odabrani.getStatus());
            cmbVelicina.setSelectedItem(odabrani.getVelicina());
        }
    }

    //dugme dodaj psa
    private void dodajPsa(){
        String ime = txtIme.getText().trim();
        String dobTekst = txtDob.getText().trim();
        String pasmina = txtPasmina.getText().trim();

        if(ime.isEmpty() || dobTekst.isEmpty() || pasmina.isEmpty()){
            JOptionPane.showMessageDialog(glavniPanel, "Popunite ime, dob i pasminu!", "Greška", JOptionPane.WARNING_MESSAGE);
            return;
        }

        try {
            int dob = Integer.parseInt(dobTekst);
            if(dob<0){
                JOptionPane.showMessageDialog(glavniPanel, "Dob ne može biti negativan broj! ", "Greška", JOptionPane.WARNING_MESSAGE);
                return;
            }
            Pas noviPas = new Pas(
                    ime,
                    dob,
                    pasmina,
                    (String) cmbStatus.getSelectedItem(),
                    (String) cmbVelicina.getSelectedItem()
            );

            pasDAO.dodajPsa(noviPas);
            osvjeziTablelu();
            ocistiPolja();
            JOptionPane.showMessageDialog(glavniPanel, "Pas je uspješno dodan!");
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(glavniPanel, "Dob mora biti cijeli broj", "Greška", JOptionPane.WARNING_MESSAGE);
        }


    }

    private void azurirajPsa(){
        int red = table1.getSelectedRow();
        if(red == -1){
            JOptionPane.showMessageDialog(glavniPanel, "Prvo kliknite na psa u tabeli kojeg želite izmjeniti","Greška",JOptionPane.WARNING_MESSAGE);
            return;
        }

        try {
            Pas odabrani = trenutnaListaPasa.get(red);
            odabrani.setIme(txtIme.getText().trim());
            odabrani.setDob(Integer.parseInt(txtDob.getText().trim()));
            odabrani.setPasmina(txtPasmina.getText().trim());
            odabrani.setStatus((String) cmbStatus.getSelectedItem());
            odabrani.setVelicina((String) cmbVelicina.getSelectedItem());

            pasDAO.azurirajPsa(odabrani);
            osvjeziTablelu();
            ocistiPolja();
            JOptionPane.showMessageDialog(glavniPanel, "Podaci su ažuirani!");
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(glavniPanel,"Dob mora biti cijeli broj","greška",JOptionPane.WARNING_MESSAGE);
        }
    }

    private void obrisiPsa() {
        int red = table1.getSelectedRow();
        if(red == -1){
            JOptionPane.showMessageDialog(glavniPanel, "Prvo odaberite psa iz tabele!", "Greška", JOptionPane.WARNING_MESSAGE);
            return;
        }

        Pas odabrani = trenutnaListaPasa.get(red);
        int potvrda = JOptionPane.showConfirmDialog(glavniPanel,"Sigurno zelite obrisati psa: " + odabrani.getIme() + "?", "Potvrda brisanja",JOptionPane.YES_NO_OPTION);

        if (potvrda == JOptionPane.YES_OPTION) {
            pasDAO.obrisiPsa(odabrani.getId());
            osvjeziTablelu();
            ocistiPolja();
        }
    }

    private void udomiPsa() {
        int red = table1.getSelectedRow();
        if (red == -1) {
            JOptionPane.showMessageDialog(glavniPanel, "Prvo odaberite psa iz tabele!", "Greška", JOptionPane.WARNING_MESSAGE);
            return;
        }

        Pas odabrani = trenutnaListaPasa.get(red);
        if("Udomljen".equals(odabrani.getStatus())){
            JOptionPane.showMessageDialog(glavniPanel, "Pas je već udomljen", "Greška", JOptionPane.WARNING_MESSAGE);
            return;
        }

        JTextField txtUdomitelj = new JTextField();
        JTextField txtLicnaKarta = new JTextField();
        JTextField txtTelefon = new JTextField();

        JPanel panel = new JPanel(new GridLayout(3,2,5,5));
        panel.add(new JLabel("Ime i prezime udomitelja:"));
        panel.add(txtUdomitelj);
        panel.add(new JLabel("Broj lične karte: "));
        panel.add(txtLicnaKarta);
        panel.add(new JLabel("Telefon: "));
        panel.add(txtTelefon);

        int odgovor = JOptionPane.showConfirmDialog(glavniPanel, panel, "Udomljavanj psa: " + odabrani.getIme(), JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);

        if (odgovor == JOptionPane.OK_OPTION) {
            String ime = txtUdomitelj.getText().trim();
            String lk = txtLicnaKarta.getText().trim();
            String tel = txtTelefon.getText().trim();

            if(ime.isEmpty() || lk.isEmpty() || tel.isEmpty()){
                JOptionPane.showMessageDialog(glavniPanel, "Sva polja su obavezna!", "Greška",JOptionPane.ERROR_MESSAGE);
                return;
            }

            pasDAO.udomiPsa(odabrani.getId(),ime,lk,tel);
            osvjeziTablelu();
            ocistiPolja();
            JOptionPane.showMessageDialog(glavniPanel,"Pas " + odabrani.getIme() + "je uspjesno udomljen!");
        }
    }
    private void ocistiPolja() {
        txtIme.setText("");
        txtDob.setText("");
        txtPasmina.setText("");
        cmbStatus.setSelectedIndex(0);
        cmbVelicina.setSelectedIndex(0);
        table1.clearSelection();
    }

    private void exportIzvjestaja() {
        FajlServis.izveziIzvjestaj(trenutnaListaPasa);
        JOptionPane.showMessageDialog(glavniPanel, "Izvještaj je sačuvan u izvjestaj_sklonista.txt!");
    }
}
