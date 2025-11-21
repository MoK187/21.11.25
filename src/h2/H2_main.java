package h2;

public class H2_main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int n = 299;
        int digits = 0;
        int[] a = {0,0,0,0,0,0,0,0,0};
        
        
        int kopie = n;

        if (kopie == 0) {
            digits = 1;   // Spezialfall bei der Zahl 0 hat 1 Ziffer
        } else {
            while (kopie > 0) {
                kopie = kopie / 10;
                digits++;
            }
        }


        int i = 8;   // letzter Index im Array
        int kopie_2 = n;  // Kopie von n, damit n unverändert bleibt

        while (kopie_2 > 0) {
            a[i] = kopie_2 % 10;  // letzte Ziffer
            kopie_2 = kopie_2 / 10;    // letzte Ziffer entfernen
            i--;                 // eins nach links gehen
        }


        // 3. Ausgabe des Arrays
        
        for (int x : a) {
            System.out.print(x + " ");
        }

	}

}
