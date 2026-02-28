/**
 *
 * Lastna izjema za neveljavno količino perila
 * Ta podrazred deduje od standardnega razreda Exception
 *
 * @author Luka Jerkič
 * @version N-31
 *
 */
 public class NeveljavnaKolicinaStroja extends Exception {
	 
	/**
	 *
	 * Konstruktor izjeme, ki sprejme sporočilo o napaki
	 * 
	 * @param message Tekst, ki opisuje napako		
	 * 	
	 */
	public NeveljavnaKolicinaStroja(String message) {
		
		//Pokliče konstruktor in shrani sporočilo napake
		super(message);
	}
 }