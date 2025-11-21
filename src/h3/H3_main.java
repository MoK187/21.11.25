package h3;

public class H3_main {

    public static void main(String[] args) {

        int[][] einheiten = {
                {50000, 20000, 10000, 5000, 2000, 1000,
                        500, 200, 100, 50, 20, 10, 5, 2, 1},
                {0, 0, 0, 0, 0, 0,
                        0, 0, 0, 0, 0, 0, 0, 0, 0}
        };

        int input = 10;  // die zahl aus der Übung

        // betrag zerlegen oder teilen
        for (int i = 0; i < einheiten[0].length; i++) {

            int zahl = einheiten[0][i];

            einheiten[1][i] = input / zahl;  // wie viele Stück?

            input = input % zahl;           // Rest aktualisieren
        }

        // Ausgabe
        for (int i = 0; i < einheiten[0].length; i++) {
            System.out.println(
                    einheiten[0][i] + " Cent: " + einheiten[1][i] + " Stück");
        }
    }
}

