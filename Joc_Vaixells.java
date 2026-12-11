import java.util.Scanner;


public class Joc_Vaixells {
    public static void main(String[] args) {
        // Joc d'enfonsar vaixells


        Scanner llegir = new Scanner(System.in);
        String opcio;
        String coordenada;


        // ALEATORI COMENTAT PER PROVAR ES POT TREURE PER PROVAR
        // int filaAleatoria = (int) (Math.random() * 4); // 0..3
        // int colAleatoria = (int) (Math.random() * 4);  // 0..3
 
        int filaAleatoria = (int) (Math.random() * 4);// 0..3
        int colAleatoria = (int) (Math.random() * 4);  // 0..3


        char columna = ' ';
        int fila = filaAleatoria + 1;


        if (colAleatoria == 0) {
            char lletra1 = 'A';
            int pos1 = lletra1 - 65; // 65 = A
            int colAleatori = pos1;
            columna = lletra1;
            System.out.println("Posició si és A: " + pos1);
        } else if (colAleatoria == 1) {
            char lletra2 = 'B';
            int pos2 = lletra2 - 66 + 1; // 66 = B
            int colAleatori = pos2;
            columna = lletra2;
            System.out.println("Posició si és B: " + pos2);
        } else if (colAleatoria == 2) {
            char lletra3 = 'C';
            int pos3 = lletra3 - 67 + 2; // 67 = C
            int colAleatori = pos3;
            columna = lletra3;
            System.out.println("Posició si és C: " + pos3);
        } else if (colAleatoria == 3) {
            char lletra4 = 'D';
            int pos4 = lletra4 - 68 + 3; // 68 = D
            int colAleatori = pos4;
            columna = lletra4;
            System.out.println("Posició si és D: " + pos4);
        }


        coordenada = String.valueOf(columna) + String.valueOf(fila);


        String[][] matriu = {{"*","*","*","*",},{"*","*","*","*",},{"*","*","*","*",},{"*","*","*","*",}};


        do {
            System.out.println("  A B C D ");
            for (int f = 0; f < matriu.length; f++) {
                System.out.print((f + 1));
                for (int c = 0; c < matriu[f].length; c++) {
                    System.out.print(" ");
                    System.out.print(matriu[f][c]);
                }
                System.out.println(" ");
            }


            System.out.println("A quina posició creus q està el vaixell? \nLletra de la A a la D i número del 1 al 4 (Ex: A1, C3)");
            opcio = llegir.nextLine().trim();


            if (opcio.equals(coordenada)) {
                matriu[filaAleatoria][colAleatoria] = "X";


                System.out.println("  A B C D ");
                for (int f = 0; f < matriu.length; f++) {
                    System.out.print((f + 1));
                    for (int c = 0; c < matriu[f].length; c++) {
                        System.out.print(" ");
                        System.out.print(matriu[f][c]);
                    }
                    System.out.println(" ");
                }
                System.out.println("GUANYAT: TOCAT I ENFONSAT");
            } else {
                System.out.println("AIGUA");
            }


        } while (!opcio.equals(coordenada));


        llegir.close();
    }
}



