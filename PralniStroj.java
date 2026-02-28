/**
 *
 * Razred za delo s pralnim strojem
 *
 * @author Luka Jerkič
 * @version N-32
 *
 */
public class PralniStroj {
	
	// Deklariramo lastnosti
	protected int kapaciteta;			 // kapaciteta bobna v kg
	protected boolean jeVklopljen;	 // ali je stroj vklopljen
	protected String trenutniProgram;	 // "bombaž", "sintetika", "hitro",...
	protected int napolnjenost;		 // koliko kg perila je trenutno v bobnu
	
	/**
	 * Konstruktor za inicializacijo novega pralnega stroja
	 *
	 * @param kapaciteta Kapaciteta bobna v kg
	 *
	 */
	public PralniStroj(int kapaciteta) {
		
		// Izpišemo da ustvarjamo novi pralni stroj
		System.out.println("Ustvarjam pralni stroj z kapaciteto " + kapaciteta + " kg.");
		
		//Inicializiramo lastnosti
		this.kapaciteta = kapaciteta;
		this.jeVklopljen = false;
		this.trenutniProgram = "Ni nastavljen";
		this.napolnjenost = 0;
		
	}

	/**
	 * Metoda za vklop pralnega stroja
	 *
	 * @return uspeh vrne true, če je stroj vklopljen, false, če je že vklopljen
	 *
	 */
	 public boolean vklopi() {
			
			// če stroj še ni vklopljen 
			if(!jeVklopljen) {
				jeVklopljen = true;
				System.out.println("Pralni stroj je vklopljen.");
				return true;
			}
				// če je stroj že vklopljen
				else {
					System.out.println("Pralni stroj je že vklopljen.");
					return false;
				}
	}
	 
	/**
	* Metoda za nastavitev pralnega programa
	*
	* @param program ime programa
	*
	*/
	 public void nastaviProgram(String program) {
			
		// nastavimo program pralnega stroja
		trenutniProgram = program;
		
		// izpišemo na kakšen program imamo nastavljen trenutno pralni stroj
		System.out.println("Program je nastavljen na: " + trenutniProgram);
	}

	/**
	* Metoda za dodajanje perila v boben
	*
	* @param kolicina količina perila v kg
	*
	*/
	public void dodajPerilo(int kolicina) {
		
		//dodajamo perilo do kapacitete pralnega stroja
		if(napolnjenost + kolicina <= kapaciteta) {
			napolnjenost += kolicina;
			System.out.println("Dodano " + kolicina + " kg perila. Trenutna napolnjenost: " + napolnjenost + " kg.");
		}
			else {
				System.out.println("Ne morem dodati " + kolicina + " kg perila. Kapaciteta je " + kapaciteta + " kg.");
			}
	}
	 
	/**
	* Metoda za začetek pranja
	*
	*/
	public void zacniPranje() {
		
		// iščemo pogoje za pričetek pranja stroja
		if(!jeVklopljen) {
			System.out.println("Pralni stroj ni vklopljen! Najprej ga vklopite. ");
			return;
		}
			else if (napolnjenost == 0) {
				System.out.println("Boben je prazen! Dodajte perilo, da začnete pranje.");
			}
			else {
				System.out.println("Začenjam pranje s programom " + trenutniProgram + " z " + napolnjenost + " kg perila.");
				napolnjenost = 0;
				System.out.println("Pranje končano. Boben je sedaj prazen.");
			}
	}
	
	/**
	* Metoda toString() za lep izpis v seznamu
	*
	*/
	@Override
	public String toString() {
		return "PralniStroj {kapaciteta=" + kapaciteta + " kg, vklopljen=" + jeVklopljen + 
			   ", trenutniProgram='" + trenutniProgram + "'" + ", napolnjenost=" + napolnjenost + " kg}" ;
	}
}