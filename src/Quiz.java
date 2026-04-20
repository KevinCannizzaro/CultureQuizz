import java.util.ArrayList;
import java.util.Scanner;

public class Quiz {

    // 1. Les attributs
    private String playerName;
    private ArrayList<Question> questions;
    private int score;

    // 2. Le constructeur
    public Quiz (String playerName) {
        this.playerName = playerName;
        this.score = 0;
        this.questions = new ArrayList<>();
        // Remplissage de la liste de questions
        chargerQuestions();
    }

    // 3. Charge toutes les questions du quiz
    private void chargerQuestions() {
        questions.add(new Question(
                "Quelle est la capitale de la France ?",
                new String[]{"Berlin","Paris","Rome", "Madrid"},
                1
        ));
        questions.add(new Question(
                "Combien font 7 X 8 ?",new String[]{"54", "56", "64", "48"},
                1
        ));
        questions.add(new Question (
                "Quel est le plus grand océan du monde ?",
                new String[]{"Atlantique", "Indien","Arctique", "Pacifique"},
                3
        ));
        questions.add(new Question(
           "Qui à peint la Joconde ?",
           new String[]{"Michel-Ange", "Raphaël","Léonard de Vinci", "Botticelli"},
                2
        ));
        questions.add(new Question(
           "Combien y a-t-il de couleurs dans un arc-en-ciel ?",
           new String[]{"5", "6", "7", "8"},
                2
        ));
    }

    // 4. Lance le quizz et retourne le score final
    public int play (Scanner scanner) {
        System.out.println("\n Bienvenue" + playerName + "! Le quiz commence !\n");

        for (int i = 0; i < questions.size(); i++) {
            System.out.println("--- Question" + (i + 1) + "/" + questions.size() + " ---");

            Question q = questions.get(i);
            q.afficher();

            int reponse = lireReponse(scanner);

            if(q.verifierReponse(reponse)) {
                System.out.println("✓ Bonne réponse !\n");
                score++;
            } else  {
                    System.out.println("x Mauvaise réponse:\n");
            }
        }
        return score;
    }

    // 5. Lit et valide la saisie du joueur
    private int lireReponse(Scanner scanner) {
        int reponse = 0;
        while (reponse <1 || reponse >4) {
            System.out.println("Votre réponse (1-4) : ");
            if (scanner.hasNextInt()) {
                reponse = scanner.nextInt();
                if (reponse <1 || reponse >4) {
                    System.out.println("Entrez un nombre entre 1 et 4 ! ");
                }
            } else {
                    System.out.println("Entrez un nombre entre 1 et 4 !");
                    scanner.next(); // vide la saisie invalide
                }
            }
            return reponse;
        }

    // 6. Affiche le résultat final
    public void afficherResultat() {
        System.out.println("=================================");
        System.out.println("    Résultat de " + playerName);
        System.out.println("    score " + score + "/" + questions.size());

        double pourcentage = (double) score / questions.size() * 100;

        if (pourcentage == 100) {
            System.out.println(" Parfait ! Tu es un génie !");
        } else if (pourcentage >= 60) {
            System.out.println("    Bien joué !");
        } else {
            System.out.println(" Continue à t'entrainer !");
        }
        System.out.println("=================================");
    }

}
