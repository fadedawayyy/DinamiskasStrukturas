package saraksts;

import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;

import javax.swing.JOptionPane;

public class uzd1 {
	static boolean jauEksiste(LinkedList<String> saraksts, String elements) {
	for(int i=0; i<saraksts.size(); i++) {
		if(saraksts.get(i).equalsIgnoreCase(elements)) {
			JOptionPane.showMessageDialog(null, "Šads produkts jau pievienots sarakstam!", "Kļūda",
					JOptionPane.WARNING_MESSAGE);
					return true;
		}
		}
	return false;
	}
	
	public static void main(String[] args) {
		String izvele, koPievienot, koAtrast, koNonemt,
		arKoAizstat;
		int kurPievienot, kurNonemt, kuruMainit;
		LinkedList<String> saraksts = new LinkedList<>();
		
		do {
			do {
				izvele = JOptionPane.showInputDialog(
				"1 - Pievienot produktu\n2 - Produktu skaits\n"
				+ "3 - Izvadit produktus\n4 - Atrast prduktu\n"
				+ "5 - Pievienot konkreta pozicija\n"
				+ "6 - Nonemt produktu\n7 - Nonemt pec indeksa"
				+ "8 - Nonemt pirmo\n9 - Nonemt pedejo\n"
				+ "10 - Mainit produktu\n11 - Sakartot alfabetiski\n"
				+ "12 - NOdzest sarakstu\n0 - Apturet");
				
				if(izvele == null)
					izvele = "0";
			}while(!izvele.matches("\\d+"));
			
			switch(izvele) {
			case "1":
				do {
					koPievienot = JOptionPane.showInputDialog("Kadu produktu pievienot?");
				}while((jauEksiste(saraksts, koPievienot) == true) ||
						!koPievienot.matches("^[\\p{L} ]+$"));
				
				saraksts.add(koPievienot.toLowerCase());
				JOptionPane.showMessageDialog(null, "Produkt pivienots sarakstam!", "Informācija",
						JOptionPane.INFORMATION_MESSAGE);
				break;
				
			case "2":
				JOptionPane.showMessageDialog(null, "Produktu skaits: "+saraksts.size(),
						"Informācija", JOptionPane.INFORMATION_MESSAGE);
				break;
				
			case "3":
				if(saraksts.size() == 0)
					JOptionPane.showMessageDialog(null, "Nav sarakstā produktu", "Informācija",
							JOptionPane.INFORMATION_MESSAGE);
				
				else {
					Iterator<String> izvade = saraksts.iterator();
					String str = "";
					while(izvade.hasNext()) {
						str += izvade.next()+"\n";
					}
					JOptionPane.showMessageDialog(null, str,
							"Produktu saraksts", JOptionPane.INFORMATION_MESSAGE);
				}
				break;
				
			case "4":
				do {
					koAtrast = JOptionPane.showMessageDialog(null, 
					"Kadu produktu meklet sarakstā?", "Jautājums",
					"Informācija",
					JOptionPane.INFORMATION_MESSAGE);
				}while(!koAtrast.matches("^[\\p{L} ]+$"));
				
				JOptionPane.showMessageDialog(null,
				((saraksts.indexOf(koAtrast))>-1)?
				"Produktu saraksts "+saraksts.indexOf(koAtrast)+" .pozicija"
				: "Produkts netika atrasts sarakstā!",
				"Informācija",
				JOptionPane.INFORMATION_MESSAGE);
				break;
				
			case "5":
				do {
					koPievienot = JOptionPane.showInputDialog("Kādu produktu pievienot?");
					kurPievienot = Integer.parseInt("Kurā pozicijā pivienot?");
					
				}while((jauEksiste(saraksts, koPievienot) == true || 
						!koPievienot.matches("^[\\p{L} ]+$")) ||
						kurPievienot > saraksts.size() ||
						kurPievienot < 0);
				saraksts.add(kurPievienot-1, koPievienot);
				break;
				
			case "6":
				do {
					koNonemt = JOptionPane.showInputDialog("Kuru produktu pievienot?");
				}while(!koNonemt.matches("^[\\p{L} ]+$")
						|| !jauEksiste(saraksts, koNonemt));
				
				System.out.println();
				if(saraksts.remove(koNonemt))
				JOptionPane.showMessageDialog(null,
				"Produkts Nonemts!", "Pazinojums",
				JOptionPane.INFORMATION_MESSAGE);
				break;
				
			case "7":
				do {
				kurNonemt = Integer.parseInt(
				JOptionPane.showInputDialog("Kuras pozicijas elementu nonemt?"));
			}while((kurNonemt < saraksts.size()  &&  kurNonemt >= 0));
				
				
					JOptionPane.showMessageDialog(null, 
					"Produkts Nonemts!", "Pazinojums",
					JOptionPane.INFORMATION_MESSAGE);
					break;
					
			case "8":
				saraksts.removeFirst();
				break;
				
			case "9":
				saraksts.removeLast();
				break;
				
			case "10":
				do {
					kuruMainit = Integer.parseInt(JOptionPane.showInputDialog("Kura indeksa elementu mainit?"));
					arKoAizstat = JOptionPane.showInputDialog("Kads bus jaunais produkts?");
				}while(!arKoAizstat.matches("^[\\p{L} ]+$"));
				break;
				
			case "11":
				Collections.sort(saraksts);
				break;
				
			case "12":
				saraksts.clear();
				JOptionPane.showMessageDialog(null, 
				"Viss sarakstss attirits!", "Zinojums",
				JOptionPane.WARNING_MESSAGE);
				break;
				
			case "0":
				JOptionPane.showMessageDialog(null,
				"Programma aptureta!", "Pazinojums",
				JOptionPane.WARNING_MESSAGE);
				break;
				
			default:
				JOptionPane.showMessageDialog(null, 
				"Sada darbiba nepastāv!", "Bridinājums",
				JOptionPane.WARNING_MESSAGE);
			}
		}while(!izvele.equals("0"));
	}

	}

