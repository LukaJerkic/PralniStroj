// Uvozimo paket vseh razredov za delo z vhodno-izhodnimi napravami
import java.io.*;
import java.util.ArrayList;		// Dodano za uporabo dinamičnega seznama

/**
 *
 * Razred za prikaz delovanja objektno orientiranega programiranja z pralnimi stroji
 *
 * @author Luka Jerkič
 * @version N-33
 */
public class MainPralniStroj {
	
	// Deklariramo lastnost za branje vhoda iz konzole - tipkovnice
	private static BufferedReader in = new BufferedReader(new InputStreamReader(System.in));
	
	/**
	 * Glavna metoda programa, ki se zažene vedno ob zagonu.
	 *
	 * @param args Seznam argumentov iz ukazne vrstice
	 *
	 */
	public static void main(String[] args) {
		
		/** Preberemo dodajanje novega stroja preko tipkovnice **/
		
		//Dodamo dinamični seznam za vse pralne stroje
		ArrayList<PralniStroj> seznam = new ArrayList<>();
		
		// Poskusimo prebrati s tipkovnice
		try {
			
			// Izpišemo pozdrav v konzolo
			System.out.println("Pozdravljen, v svet pralnih strojev!");
			
			//Izpišemo navodilo kako prekiniti vnos novih strojev
			System.out.println("Za prenehanje vnosa pritisnite Enter brez vnosa. ");
			
			while(true) {
				//Preberemo vrsto stroja
				System.out.println("\nVrsta stroja (osnovni, susilni, eco): ");
				String vrsta = in.readLine();
				
				//zanka se prekine v kolikor je prazno
				if(vrsta.isEmpty()) {
					break;
				}
			vrsta = vrsta.toLowerCase();
			
			// Deklariramo in inicializiramo spremenljivke za nov pralni stroj,
			//in jim damo pogoje iz razreda BufferedReader da v primeru napake vrže izjemo
			
			//Preberemo kapaciteto novega pralnega stroja
			System.out.println("Vnesi kapaciteto novega pralnega stroja (kg): ");	
			int kapaciteta = Integer.parseInt(in.readLine());
			
			//Preberemo količino perila, ki jo želimo dodati
			System.out.println("Vnesi količino perila za nov stroj (kg): ");				
			int kolicina = Integer.parseInt(in.readLine());	
			
			//Preberemo program pranja, ki ga želi uporabnikovo
			System.out.println("Vnesi program pranja(Sintetika, Hitro, Bombaž): ");	
			String program = in.readLine();
			
			// Ustvarjanje novih objektov glede na vrsto
			if(vrsta.equals("osnovni")) {
				PralniStroj stroj = new PralniStroj(kapaciteta);
				stroj.vklopi();
				stroj.dodajPerilo(kolicina);
				stroj.nastaviProgram(program);
				stroj.zacniPranje();
				
				//Dodamo stroj v dinamični seznam
				seznam.add(stroj);
			}
			else if(vrsta.equals("susilni")) {
				PralniStrojSusilni stroj = new PralniStrojSusilni(kapaciteta);
				stroj.vklopi();
				stroj.dodajPerilo(kolicina);
				stroj.nastaviProgram(program);
				stroj.zacniPranje();
				stroj.zacniSusenje();	// metoda podrazreda
					
				//Dodamo stroj v dinamični seznam
				seznam.add(stroj);
			}
			else if(vrsta.equals("eco")) {
				System.out.println("Poraba energije na pranje (kwh): ");
				double poraba = Double.parseDouble(in.readLine());
				PralniStrojEco stroj = new PralniStrojEco(kapaciteta, poraba);
				stroj.vklopi();
				stroj.dodajPerilo(kolicina);
				stroj.nastaviProgram(program);
				stroj.zacniPranje();
				stroj.prikaziPorabo();	//metoda podrazreda
						
				//Dodamo stroj v dinamični seznam
				seznam.add(stroj);
			}
				else {
					System.out.println("Neveljavna vrsta stroja, preskočim.");
				}
			}
		
		
			//Izpis vseh objektov iz seznama
			System.out.println("\n===IZPIS VSEH STROJEV===");
			for(PralniStroj stroj : seznam) {
				System.out.println(stroj);
			}
		}
		// Ulovimo in obravnavamo izjemo, ki jo lahko vrže metoda readLine
		// Kot vhodni parameter prejme objekt razreda Exception
		catch(Exception e) {
			// izpišemo morebitne napake
			System.out.println("Napaka pri branju podatkov: " + e);
		}
	}
}

