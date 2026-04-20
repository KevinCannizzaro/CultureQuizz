public class Question {

    private String enonce;
    private String [] choix;
    private int bonneReponse;

    public Question(String enonce, String[] choix, int bonneReponse) {
        this.enonce = enonce;
        this.choix = choix;
        this.bonneReponse = bonneReponse;
    }

    public void afficher() {
        System.out.println(enonce);
        for (int i =0; i<choix.length; i++){
            System.out.println((i + 1) + "." + choix[i]);
        }
    }

    public boolean verifierReponse(int reponseJoueur) {
        return reponseJoueur - 1 == bonneReponse;
    }
}
