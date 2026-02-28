// Uvozimo vse razrede iz paketa za delo z GUI
import javax.swing.*;
import javax.swing.table.*;
import java.awt.event.*;
import java.util.ArrayList;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;

/**
 *
 * Glavni program za delo s pralnimi stroji preko grafičnega uporabniškega vmesnika (GUI)
 * Omogoča vnos, prikaz in urejanje seznama objektov v tabeli
 *
 * @author Luka Jerkič
 * @version N-36
 *
 */
public class MainPralniStrojGUI extends JFrame implements ActionListener {

    // Polja za vnos lastnosti novega pralnega stroja
    private JTextField kapacitetaText;   // Vnos kapacitete bobna
    private JTextField programText;      // Vnos imena programa

    // Gumb za dodajanje novega stroja in posodabljanje
    private JButton dodajButton;
	private JButton posodobiButton;

    // Tabela za prikaz vseh pralnih strojev
    private JTable tabela;
    private PralniStrojTableModel modelTabele;  // Model tabele, razširja DefaultTableModel

    // Seznam vseh pralnih strojev
    private ArrayList<PralniStroj> seznam;
	
	// Trenutno izbrana vrstica v tabeli
	private int izbranaVrstica = -1;

    /**
     * Glavna metoda programa, ki se zažene ob zagonu
     *
     * @param args Seznam argumentov iz ukazne vrstice
     */
    public static void main(String[] args) {
        // Ustvarimo glavno okno GUI
        new MainPralniStrojGUI();
    }

    /**
     * Konstruktor za inicializacijo grafičnega uporabniškega vmesnika
     */
    public MainPralniStrojGUI() {
		
		// Nastavimo naslov okna
        super("Pralni stroji GUI");   

        // Inicializiramo seznam
		seznam = new ArrayList<>();    
		
		// Zapri aplikacijo ob klik X
        setDefaultCloseOperation(EXIT_ON_CLOSE);
		
		// Nastavimo velikost okna
        setSize(500, 400);                       

        // Ustvarimo panel za vse GUI elemente
        JPanel panel = new JPanel();

        // Polja za vnos kapacitete in programa
        kapacitetaText = new JTextField(5);      // Polje za kapaciteto
        programText = new JTextField(10);        // Polje za program
        panel.add(new JLabel("Kapaciteta (kg):"));
        panel.add(kapacitetaText);
        panel.add(new JLabel("Program:"));
        panel.add(programText);

        // Gumb za dodajanje novega pralnega stroja
        dodajButton = new JButton("Dodaj stroj");
		
		// Dodamo ActionListener, da gumb deluje
        dodajButton.addActionListener(this);   
        panel.add(dodajButton);
		
		// Gumb za posodabljanje izbranega stroja
		posodobiButton = new JButton("Posodobi stroj");
		posodobiButton.addActionListener(this); 
		panel.add(posodobiButton);

        // Tabela za prikaz vseh pralnih strojev
        modelTabele = new PralniStrojTableModel();   // Ustvarimo model tabele
        tabela = new JTable(modelTabele);            // Ustvarimo tabelo z modelom
        panel.add(new JScrollPane(tabela));          // Dodamo tabelo z scrollbarjem na panel

		// Dogodek ob izbiri vrstice v tabeli
        tabela.getSelectionModel().addListSelectionListener(new ListSelectionListener() {
            public void valueChanged(ListSelectionEvent e) {
                izbranaVrstica = tabela.getSelectedRow();
                if (izbranaVrstica >= 0) {
                    // Napolnimo polja s podatki izbrane vrstice
                    PralniStroj stroj = seznam.get(izbranaVrstica);
                    kapacitetaText.setText(String.valueOf(stroj.kapaciteta));
                    programText.setText(stroj.trenutniProgram);
                }
            }
        });
		
        // Dodamo panel na glavno okno
        add(panel);
		
		// Prikažemo okno GUI
        setVisible(true);  
    }

    /**
     * Metoda ActionListener, ki se kliče ob kliku gumba
     *
     * @param e Dogodek ob kliku
     */
    @Override
    public void actionPerformed(ActionEvent e) {

        
		// Dodajanje novega stroja
        if (e.getSource() == dodajButton) {
            int kapaciteta = Integer.parseInt(kapacitetaText.getText());
            String program = programText.getText();
            PralniStroj stroj = new PralniStroj(kapaciteta);
            stroj.nastaviProgram(program);

            seznam.add(stroj);
            modelTabele.addPralniStroj(stroj);

            // Po dodajanju počistimo polja
            kapacitetaText.setText("");
            programText.setText("");

        } 
        // Posodabljanje izbranega stroja
        else if (e.getSource() == posodobiButton) {
            if (izbranaVrstica >= 0) {
                PralniStroj stroj = seznam.get(izbranaVrstica);
                stroj.kapaciteta = Integer.parseInt(kapacitetaText.getText());
                stroj.nastaviProgram(programText.getText());
                modelTabele.updatePralniStroj(izbranaVrstica, stroj);
            } else {
                JOptionPane.showMessageDialog(this, "Najprej izberite stroj iz tabele.");
            }
        }
    }
}

/**
 *
 * Razred za delo s tabelo pralnih strojev
 * Razširja privzeti razred za tabele DefaultTableModel
 *
 */
class PralniStrojTableModel extends DefaultTableModel {

    /**
     * Konstruktor, ki ustvari tabelo pralnih strojev z osnovnimi stolpci
     */
    public PralniStrojTableModel() {
        super();

        addColumn("Kapaciteta");   // Stolpec za kapaciteto bobna
        addColumn("Program");      // Stolpec za program pranja
        addColumn("Napolnjenost"); // Stolpec za trenutno napolnjenost bobna
    }

    /**
     * Javna metoda, ki doda pralni stroj v tabelo
     *
     * @param ps Objekt pralnega stroja
     */
    public void addPralniStroj(PralniStroj ps) {

		// Ustvarimo vrstico tabele iz lastnosti objekta
        Object[] vrstica = {ps.kapaciteta, ps.trenutniProgram, ps.napolnjenost};
		
	    // Dodamo vrstico v tabelo
        addRow(vrstica);  
     }
	
	/**
	 * Posodobi vrstico tabele z novimi podatki iz objektov
	 *
	 * @param row indeks vrstice
	 * @param stroj objekt pralnega stroja
	 */
	public void updatePralniStroj(int row, PralniStroj stroj) {
        
		// Posodobimo vrednost kapacitete v stolpcu 0 iz izbranega objekta
		setValueAt(stroj.kapaciteta, row, 0);
    
		// Posodobimo vrednost trenutnega programa v stolpcu 1
		setValueAt(stroj.trenutniProgram, row, 1);
    
		// Posodobimo vrednost trenutne napolnjenosti bobna v stolpcu 2
		setValueAt(stroj.napolnjenost, row, 2);
    }
	 
}