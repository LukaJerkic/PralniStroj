/**
 *
 * Lastna izjema za napačno stanje pralnega stroja
 * Ta podrazred deduje od standardnega razreda Exception
 *
 * @author Luka Jerkič
 * @version N-31
 *
 */
 public class NapakaStanjaStroja extends Exception {
	 
	/**
	 *
	 * Konstruktor izjeme, ki sprejme sporočilo o napaki
	 * 
	 * @param message Tekst, ki opisuje napako		
	 * 	
	 */
	public NapakaStanjaStroja(String message) {
		
		//Pokliče konstruktor in shrani sporočilo napake
		super(message);
	}
 }