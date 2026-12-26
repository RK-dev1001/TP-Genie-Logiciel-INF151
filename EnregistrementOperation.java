class EnregistrementOperation{
    private int compteur;
    private GestionHistorique historique=new GestionHistorique();

public void enregistrerApresOperationTerminee(String identifiantUtilisateur,Transaction transaction) {
compteur++;
historique.ajouterTransactionTerminee(identifiantUtilisateur,transaction);
}
}