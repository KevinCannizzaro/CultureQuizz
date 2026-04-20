import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        // 1. Accueil
        System.out.println("=================================");
        System.out.println(" Bienvenue dans le Quiz ! ");
        System.out.println("=================================");
        System.out.println("Entrez votre prénom : ");
        String nomJoueur = scanner.nextLine();

        // 2. Lancement du quiz
        Quiz quiz = new Quiz(nomJoueur);
        quiz.play(scanner);

        // 3. Résultat final
        quiz.afficherResultat();

        // 4. Rejouer ?
        boolean rejouer = true;
        while (rejouer) {
            System.out.println("\nVoulez-vous rejouer ? (o/n) : ");
            String choix = scanner.nextLine().trim().toLowerCase();

            if (choix.equals("o")){
                quiz = new Quiz(nomJoueur);
                quiz.play(scanner);
                quiz.afficherResultat();
            } else if (choix.equals("n")) {
                rejouer = false;
            } else {
                System.out.println("Entrez 'o' pour oui ou 'n' pour non.");
            }
        }

        // 5. Au revoir
        System.out.println(("\nMerci d'avoir joué, " + nomJoueur + " ! A Bientôt "));
        scanner.close();
    }
}