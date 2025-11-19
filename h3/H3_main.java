package h3;

public class H3_main {
    public static void main(String[] args) {
        
        int[][] einheiten = {
            {50000, 20000, 10000, 5000, 2000, 1000, 500, 200, 100, 50, 20, 10, 5, 2, 1},
            {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0}
        };

        int input = 6279;
        int restbetrag = input;
        int anzahlEinheiten = einheiten[0].length;

        for (int i = 0; i < anzahlEinheiten; i++) {
            int aktuellerWert = einheiten[0][i];

            int stueckzahl = restbetrag / aktuellerWert;

            einheiten[1][i] = stueckzahl;
            
            restbetrag = restbetrag % aktuellerWert;

            if (restbetrag == 0) {
                break;
            }
        }
        
        System.out.println("Zerlegung des Betrags: " + input + " Cent");
        System.out.println("---------------------------------------------------------------------------------");
        
        System.out.print("Einheiten (Cent): ");
        printArrayRow(einheiten[0]);
        
        System.out.print("Stückzahl:      ");
        printArrayRow(einheiten[1]);
        System.out.println("---------------------------------------------------------------------------------");
    
    }
    
    public static void printArrayRow(int[] row) {
        System.out.print("[");
        for (int i = 0; i < row.length; i++) {
            System.out.printf("%5d", row[i]);
            if (i < row.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println("]");
    }
}
  