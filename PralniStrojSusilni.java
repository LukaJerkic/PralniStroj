/**
 *
 * razširja osnovni razred PralniStroj
 *
 *
 * @author Luka Jerkič
 * @version N-32
 *
 */
 public class PralniStrojSusilni extends PralniStroj {
 
	// Deklariramo dodatne lastnosti
	private boolean aliSusi;
	
	/**
	 *
	 * Konstruktor za inicializacijo novega PralniStrojSusilni
	 * 
	 * @param kapaciteta kapaciteta PralniStrojSusilni
	 */
	public PralniStrojSusilni(int kapaciteta) {
		super(kapaciteta);  	//pokličemo konstruktor osnovnega razreda
		this.aliSusi = false;   //Deklariramo in inicializiramo novo metodo začni sušenje
	}
	
	/**
	 * metoda za začetek sušenja
	 */
	public void zacniSusenje() {
		if(!jeVklopljen) {
			System.out.println("Stroj ni vklopljen! Ni možno sušenje.");
		}
			else if(napolnjenost > 0) {
				System.out.println("Boben ni prazen! Najprej dokončajte pranje.");
			}
				else {
					aliSusi = true;
					System.out.println("Začenjam sušenje...");
					aliSusi = false;
					System.out.println("Sušenje končano.");
				}
	}
	
	/**
	 * metoda getTip() za izpis stroja
	 */
	@Override
	public String toString() {
		return "PralniStrojSusilni {kapaciteta=" + kapaciteta + " kg, vklopljen=" + jeVklopljen + 
						", trenutniProgram='" + trenutniProgram + "'" + ", napolnjenost=" + napolnjenost +
						" kg, aliSusi=" + aliSusi +"}";
	}
 }