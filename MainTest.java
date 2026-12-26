class MainTest{
    public static void main(String[]args){
        GestionHistorique g=new GestionHistorique();
        new EnregistrementOperation().enregistrerApresOperationTerminee("utilisateurTest",new Transaction(TypeTransaction.DEPOT,StatutTransaction.REUSSIE));
        java.util.ArrayList<String>copie=g.consulterHistorique("utilisateurTest");
        if(copie.isEmpty()){
            System.out.println("AUCUNE TRANSACTION EFFECTUEE");
            return;
        }
        for(String ligne:copie){
            System.out.println(ligne);
        }
    }
}