
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map; 
class HistoriqueTransactions implements java.io.Serializable{

private ArrayList<Transaction> liste = new ArrayList<>();
private int compteur = 1;

public ArrayList<Transaction> getListe() {
return this.liste;
}
public void setListe(ArrayList<Transaction> liste) {
this.liste = liste;
}
public int getCompteur() {
return this.compteur;
}
public void setCompteur(int compteur) {
this.compteur = compteur;
}
public void enregistrerApresOperationTerminee(Transaction transaction){
    transaction.setTID(compteur);
    compteur++;
    liste.add(transaction);
}
public void consulterHistorique() {
    if(liste.isEmpty()){
        System.out.println("AUCUNE TRANSACTION EFFECTUEE");
        return;
    }
    for (int i=liste.size()-1;i>0;i--) {
         System.out.println(liste.get(i).afficher());
    }
    }
}class GestionHistorique{
    private java.util.HashMap<String,HistoriqueTransactions>pilesParUtilisateur=new java.util.HashMap<>();
    private BaseDeDonneesHistorique base=new BaseDeDonneesHistorique();
    public void ajouterTransactionTerminee(String identifiantUtilisateur,Transaction transaction){
        HistoriqueTransactions pile=pilesParUtilisateur.get(identifiantUtilisateur);
        if(pile==null){
            pile=base.copier(identifiantUtilisateur);
            if(pile==null){
                pile=new HistoriqueTransactions();
            }
           pilesParUtilisateur.put(identifiantUtilisateur,pile); 
        }
        pile.enregistrerApresOperationTerminee(transaction);
        base.inserer(identifiantUtilisateur,pile);
    }
    public java.util.ArrayList<String>consulterHistorique(String identifiantUtilisateur){
        HistoriqueTransactions pile=base.copier(identifiantUtilisateur);
        java.util.ArrayList<String> copie=new java.util.ArrayList<>();
        if(pile==null){
            return copie;
        }
        java.util.ArrayList<Transaction>liste=pile.getListe();
        int compteur=0;
        for(int i=liste.size()-1;i>=0 && compteur<10;i--){
            copie.add(liste.get(i).afficher());
            compteur++;
        }
        return copie;
        
    }
}



