/**
 *
 * razširja osnovni razred PralniStroj
 *
 *
 * @author Luka Jerkič
 * @version N-34
 *
 */
 public class PralniStrojEco extends PralniStroj implements PorabaEnergije {
	
	// Deklariramo dodatne lastnosti
	private double porabaEnergije;		//KWH na program
	
	/**
	 *
	 * Konstruktor za inicializacijo novega PralniStrojEco
	 * 
	 * @param kapaciteta kapaciteta PralniStrojEco
	 * @param porabaEnergije poraba energije na program (kWh)
	 */
	 public PralniStrojEco(int kapaciteta, double porabaEnergije) {
		super(kapaciteta);							//pokličemo konstruktor osnovnega razreda
		this.porabaEnergije = porabaEnergije;		//Deklariramo in inicializiramo novo metodo poraba energije
	 }
	 
	/**
	 * Implementacija metode vmesnika 
	 */
	 @Override
	 public void prikaziPorabo() {
		System.out.println("Poraba energije za trenutni program (" + trenutniProgram + "): " + porabaEnergije + " kWh.");
	 }
	  
	/**
	* metoda getTip() za izpis stroja
	*/
	@Override
	public String toString() {
		return "PralniStrojEco {kapaciteta=" + kapaciteta + " kg, vklopljen=" + jeVklopljen + 
						", trenutniProgram='" + trenutniProgram + "'" + ", napolnjenost=" + napolnjenost +
						" kg, porabaEnergije=" + porabaEnergije + " kWh}";
	}
 }