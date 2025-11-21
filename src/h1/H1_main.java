package h1;

public class H1_main {

    public static void main(String[] args) {

        int[] myArray = {5, 6, 7, 10}; 
        // Indizes: 0, 1, 2, 3
        // length = 4 (Anzahl der Elemente)

        // Array umdrehen
        for (int i = 0; i < myArray.length / 2; i++) {  
            // Wir gehen nur bis zur Hälfte,
            // weil jeder Schleifendurchlauf zwei Elemente tauscht
            // (z.B. 0↔3, 1↔2). Wenn wir weitergehen würden,
            // würden wir die bereits getauschten Elemente wieder zurücktauschen.

            int Block = myArray[i];  
            // Block speichert den linken Wert,
            // damit er nicht verloren geht, wenn wir ihn gleich überschreiben.

            myArray[i] = myArray[myArray.length - 1 - i];  
            // Rechts → Links kopieren (erster Teil des Tauschs).
            // myArray.length - 1 - i gibt den "Spiegelindex" an.

            myArray[myArray.length - 1 - i] = Block;  
            // Den ursprünglichen linken Wert aus Block auf die rechte Seite setzen.
            // Damit ist der Tausch vollständig.
        }

        // Ausgabe des Arrays
        for (int x : myArray) {  
            // x nimmt nacheinander jeden Wert des Arrays an,
            // um ihn auszugeben.
            System.out.print(x + " ");
        }
    }
}
