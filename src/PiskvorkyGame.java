import java.util.Scanner;


public class PiskvorkyGame {


    public static void main(String[] args) {

        // Welcome message
        System.out.println("Piskvorky");

        // Players
        System.out.println("Hello player X, please write your name:");
        Scanner input = new Scanner(System.in);
        String playerNameX = input.nextLine();
        System.out.println("Welcome " + playerNameX);

        System.out.println("Hello player O, please write your name:");
        String playerNameO = input.nextLine();
        System.out.println("Welcome " + playerNameO);
        System.out.println("Let's play");

        // vytvorím hraciu plochu 3x3
        String[][] hraciaPlocha = new String[3][3];

        // správne naplním pole prázdnym stringom
        for (int riadok = 0; riadok < 3; riadok++) {
            for (int stlpec = 0; stlpec < 3; stlpec++) {
                hraciaPlocha[riadok][stlpec] = " ";
            }
        }

        String currentPlayer = "X";
        String currentName = playerNameX;
        int pocetTahov = 0;

        // hlavný herný cyklus – max 9 ťahov
        while (true) {
            System.out.println();
            System.out.println(currentName + " (" + currentPlayer + ") it's your turn, please write number 1-9");
            vypisHraciuPlochu(hraciaPlocha);

            int tah;
            try {
                tah = input.nextInt();  // prečítame číslo od usera
            } catch (Exception e) {
                System.out.println("Please enter a number.");
                input.nextLine(); // vyčistí zvyšok riadka
                continue;
            }

            if (tah < 1 || tah > 9) {
                System.out.println("Invalid number, it must be 1-9.");
                continue; // spýta sa znova toho istého hráča
            }

            int index = tah - 1;
            int riadok = index / 3;
            int stlpec = index % 3;

            // zapíšeme symbol, ak je políčko voľné
            if (!hraciaPlocha[riadok][stlpec].equals(" ")) {
                System.out.println("This field is already taken, choose another one.");
                continue; // hráč si musí vybrať iné políčko
            }

            hraciaPlocha[riadok][stlpec] = currentPlayer;
            pocetTahov++;

            // skontrolujeme výhru
            if (jeVyhra(hraciaPlocha, currentPlayer)) {
                System.out.println();
                System.out.println("Congratulations, " + currentName + "! You WIN!");
                vypisHraciuPlochu(hraciaPlocha);
                break;
            }

            // remíza – plná plocha, nikto nevyhral
            if (pocetTahov == 9) {
                System.out.println();
                System.out.println("It's a draw! Nobody wins.");
                break;
            }

            // prepnutie hráča
            if (currentPlayer.equals("X")) {
                currentPlayer = "O";
                currentName = playerNameO;
            } else {
                currentPlayer = "X";
                currentName = playerNameX;
            }

        }
        input.close();
        System.out.println("Thanks for playing!");
    }

    public static void vypisHraciuPlochu(String[][] hraciaPlocha) {
        for (int r = 0; r < 3; r++) {
            for (int c = 0; c < 3; c++) {
                // ak je políčko prázdne, zobrazíme číslo 1-9
                if (hraciaPlocha[r][c].equals(" ")) {
                    int cislo = r * 3 + c + 1; // 1–9
                    System.out.print(" " + cislo + " ");
                } else {
                    System.out.print(" " + hraciaPlocha[r][c] + " ");
                }

                if (c < 2) {
                    System.out.print("|");
                }
            }
            if (r < 2) {
                System.out.println("\n---+---+---");
            }
        }
        System.out.println();
    }

    // kontrola výhry pre daný symbol (X alebo O)
    public static boolean jeVyhra(String[][] b, String s) {
        // riadky
        for (int r = 0; r < 3; r++) {
            if (b[r][0].equals(s) && b[r][1].equals(s) && b[r][2].equals(s)) {
                return true;
            }
        }

        // stĺpce
        for (int c = 0; c < 3; c++) {
            if (b[0][c].equals(s) && b[1][c].equals(s) && b[2][c].equals(s)) {
                return true;
            }
        }

        // diagonály
        if (b[0][0].equals(s) && b[1][1].equals(s) && b[2][2].equals(s)) {
            return true;
        }
        if (b[0][2].equals(s) && b[1][1].equals(s) && b[2][0].equals(s)) {
            return true;
        }

        return false;
    }
}
