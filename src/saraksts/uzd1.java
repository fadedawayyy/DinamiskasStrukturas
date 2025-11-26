package saraksts;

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
				+ "10 - Mainit produkt\n11 - Sakartot alfabetiski\n"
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
			}
			
		}while(!izvele.equals("0"));
	}

}
