package klassen;

import java.awt.EventQueue;
import javax.swing.*;
import javax.swing.border.EmptyBorder;

public class MainWindow extends JFrame {

    private JPanel contentPane;
    private JTextField txtTrainer;
    private JTextField txtMannschaft;
    private JTextField txtPokale;
    private JLabel lblErgebnis;
    private JComboBox<String> cbLiga;

    private Trainer klopp;
    private Trainer pep;
    private Trainer ancelotti;
    private Trainer zidane;

    public static void main(String[] args) {
        EventQueue.invokeLater(() -> {
            try {
                MainWindow frame = new MainWindow();
                frame.setVisible(true);
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }

    public MainWindow() {
        setTitle("Sportverwaltung");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 500, 350);

        contentPane = new JPanel();
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
        setContentPane(contentPane);
        contentPane.setLayout(null);

        // Trainer + Mannschaft
        klopp = new Trainer("klopp", new Mannschaft("liverpool"));
        pep = new Trainer("pep", new Mannschaft("city"));
        ancelotti = new Trainer("ancelotti", new Mannschaft("brasilien"));
        zidane = new Trainer("zidane", new Mannschaft("real"));

        JTabbedPane tabbedPane = new JTabbedPane();
        tabbedPane.setBounds(10, 10, 460, 290);
        contentPane.add(tabbedPane);

        JPanel paTesten = new JPanel();
        paTesten.setLayout(null);
        tabbedPane.addTab("Testen", paTesten);

        JLabel lblTrainer = new JLabel("Trainer:");
        lblTrainer.setBounds(20, 0, 100, 20);
        paTesten.add(lblTrainer);

        txtTrainer = new JTextField();
        txtTrainer.setBounds(120, 0, 200, 20);
        paTesten.add(txtTrainer);

        JLabel lblMannschaft = new JLabel("Mannschaft:");
        lblMannschaft.setBounds(20, 31, 100, 20);
        paTesten.add(lblMannschaft);

        txtMannschaft = new JTextField();
        txtMannschaft.setBounds(120, 31, 200, 20);
        paTesten.add(txtMannschaft);

        JLabel lblPokale = new JLabel("Pokale:");
        lblPokale.setBounds(20, 62, 100, 20);
        paTesten.add(lblPokale);

        txtPokale = new JTextField();
        txtPokale.setBounds(120, 60, 200, 20);
        paTesten.add(txtPokale);

        JLabel lblLiga = new JLabel("Liga:");
        lblLiga.setBounds(20, 92, 100, 20);
        paTesten.add(lblLiga);

        cbLiga = new JComboBox<>();
        cbLiga.addItem("Champions League");
        cbLiga.addItem("Englische Liga");
        cbLiga.addItem("Spanische Liga");
        cbLiga.setBounds(120, 91, 200, 22);
        paTesten.add(cbLiga);

        JButton btnAnzeigen = new JButton("Anzeigen");
        btnAnzeigen.setBounds(120, 123, 120, 25);
        paTesten.add(btnAnzeigen);

        lblErgebnis = new JLabel("");
        lblErgebnis.setBounds(25, 159, 420, 103);
        paTesten.add(lblErgebnis);

        btnAnzeigen.addActionListener(e -> anzeigen());
    }

    private void anzeigen() {

        String trainerName = txtTrainer.getText().trim().toLowerCase();
        String mannschaftName = txtMannschaft.getText().trim().toLowerCase();
        String pokaleText = txtPokale.getText().trim();
        String liga = cbLiga.getSelectedItem().toString();

        if (trainerName.isEmpty() || mannschaftName.isEmpty() || pokaleText.isEmpty()) {
            lblErgebnis.setText("Bitte alle Felder ausfüllen!");
            return;
        }

        int pokale;
        try {
            pokale = Integer.parseInt(pokaleText);
            if (pokale <= 0) {
                lblErgebnis.setText("Mindestens 1 Pokal erforderlich!");
                return;
            }
        } catch (NumberFormatException e) {
            lblErgebnis.setText("Pokale müssen eine Zahl sein!");
            return;
        }

        Trainer trainer = null;

        if (trainerName.equals("klopp")) trainer = klopp;
        else if (trainerName.equals("pep")) trainer = pep;
        else if (trainerName.equals("ancelotti")) trainer = ancelotti;
        else if (trainerName.equals("zidane")) trainer = zidane;

        if (trainer == null) {
            lblErgebnis.setText("Kein Trainer gefunden!");
            return;
        }

        if (!trainer.getMannschaft().getName().equals(mannschaftName)) {
            lblErgebnis.setText("Der Trainer hat die Mannschaft nicht trainiert!");
            return;
        }

        // Liga-Prüfung
        boolean ligaErlaubt = false;

        if ((trainer == klopp || trainer == pep)
                && (liga.equals("Englische Liga") || liga.equals("Champions League"))) {
            ligaErlaubt = true;
        }

        if (trainer == ancelotti && liga.equals("Champions League")) {
            ligaErlaubt = true;
        }

        if (trainer == zidane
                && (liga.equals("Spanische Liga") || liga.equals("Champions League"))) {
            ligaErlaubt = true;
        }

        if (!ligaErlaubt) {
            lblErgebnis.setText("Hat in der Liga nicht gespielt!");
            return;
        }

        Erfolg erfolg = new Erfolg(pokale);

        lblErgebnis.setText("<html>" +
                "Trainer: " + trainer.getName() +
                "<br>Mannschaft: " + trainer.getMannschaft().getName() +
                "<br>Pokale: " + erfolg.getPokale() +
                "<br>Liga: " + liga +
                "<br>Kategorie: " + erfolg.getKategorie() +
                "</html>");
    }
}
