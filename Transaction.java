import java.time.LocalDateTime;
enum TypeTransaction {
DEPOT,
RETRAIT,
CONSULTATION_SOLDE,
MODIFICATION_CODE_PIN,
CONVERSION_DEVISE,
ANNULATION_TRANSACTION
}

enum StatutTransaction {
REUSSIE,
ECHOUEE
}
class Transaction implements java.io.Serializable{
protected int TID;
protected TypeTransaction nature;
protected StatutTransaction statut;
protected LocalDateTime dateheure;

Transaction(TypeTransaction nature, StatutTransaction statut) {
this.statut = statut;
this.nature=nature;
this.dateheure = LocalDateTime.now();
}

public int getTID() {
return this.TID;
}
public void setTID(int TID) {
this.TID = TID;
}

public TypeTransaction getNature() {
return this.nature;
}
public void setNature(TypeTransaction nature) {
this.nature = nature;
}
public StatutTransaction getStatut() {
return this.statut;
}
public void setStatut(StatutTransaction statut) {
this.statut = statut;
}
public LocalDateTime getDateheure() {
return this.dateheure;
}
public void setDateheure(LocalDateTime dateheure) {
this.dateheure = dateheure;
}

public String afficher() {
return "TID:" + TID + " Nature:" + nature + " Statut:" + statut + " Date:" + dateheure;
}
}

class TransactionDepot extends Transaction {
private String identifiantDestinataire;
private double sommeDeposee;
private double nouveauMontant;

TransactionDepot(StatutTransaction statut, String identifiantDestinataire, double sommeDeposee, double nouveauMontant) {
super( TypeTransaction.DEPOT, statut);
this.identifiantDestinataire = identifiantDestinataire;
this.sommeDeposee = sommeDeposee;
this.nouveauMontant = nouveauMontant;
}

public String getIdentifiantDestinataire() {
return this.identifiantDestinataire;
}
public void setIdentifiantDestinataire(String identifiantDestinataire) {
this.identifiantDestinataire = identifiantDestinataire;
}
public double getSommeDeposee() {
return this.sommeDeposee;
}
public void setSommeDeposee(double sommeDeposee) {
this.sommeDeposee = sommeDeposee;
}
public double getNouveauMontant() {
return this.nouveauMontant;
}
public void setNouveauMontant(double nouveauMontant) {
this.nouveauMontant = nouveauMontant;
}

public String afficher() {
return super.afficher() + " Destinataire:" + identifiantDestinataire + " SommeDeposee:" + sommeDeposee + " NouveauMontant:" + nouveauMontant;
}
}

class TransactionRetrait extends Transaction {
private double sommeRetiree;
private double nouveauMontant;

TransactionRetrait(StatutTransaction statut, double sommeRetiree, double nouveauMontant) {
super( TypeTransaction.RETRAIT, statut);
this.sommeRetiree = sommeRetiree;
this.nouveauMontant = nouveauMontant;
}

public double getSommeRetiree() {
return this.sommeRetiree;
}
public void setSommeRetiree(double sommeRetiree) {
this.sommeRetiree = sommeRetiree;
}
public double getNouveauMontant() {
return this.nouveauMontant;
}
public void setNouveauMontant(double nouveauMontant) {
this.nouveauMontant = nouveauMontant;
}

public String afficher() {
return super.afficher() + " SommeRetiree:" + sommeRetiree + " NouveauMontant:" + nouveauMontant;
}
}

class TransactionConsultationSolde extends Transaction {
private double soldeConsulte;

TransactionConsultationSolde(StatutTransaction statut, double soldeConsulte) {
super( TypeTransaction.CONSULTATION_SOLDE, statut);
this.soldeConsulte = soldeConsulte;
}

public double getSoldeConsulte() {
return this.soldeConsulte;
}
public void setSoldeConsulte(double soldeConsulte) {
this.soldeConsulte = soldeConsulte;
}

public String afficher() {
return super.afficher() + " SoldeConsulte:" + soldeConsulte;
}
}

class TransactionModificationCodePin extends Transaction {
private String identifiantCompte;

TransactionModificationCodePin(StatutTransaction statut, String identifiantCompte) {
super( TypeTransaction.MODIFICATION_CODE_PIN, statut);
this.identifiantCompte = identifiantCompte;
}

public String getIdentifiantCompte() {
return this.identifiantCompte;
}
public void setIdentifiantCompte(String identifiantCompte) {
this.identifiantCompte = identifiantCompte;
}

public String afficher() {
return super.afficher() + " Compte:" + identifiantCompte;
}
}

class TransactionConversionDevise extends Transaction {
private String deviseDepart;
private String deviseArrivee;
private double sommeConvertie;
private double resultatConversion;

TransactionConversionDevise(StatutTransaction statut, String deviseDepart, String deviseArrivee, double sommeConvertie, double resultatConversion) {
super( TypeTransaction.CONVERSION_DEVISE, statut);
this.deviseDepart = deviseDepart;
this.deviseArrivee = deviseArrivee;
this.sommeConvertie = sommeConvertie;
this.resultatConversion = resultatConversion;
}

public String getDeviseDepart() {
return this.deviseDepart;
}
public void setDeviseDepart(String deviseDepart) {
this.deviseDepart = deviseDepart;
}
public String getDeviseArrivee() {
return this.deviseArrivee;
}
public void setDeviseArrivee(String deviseArrivee) {
this.deviseArrivee = deviseArrivee;
}
public double getSommeConvertie() {
return this.sommeConvertie;
}
public void setSommeConvertie(double sommeConvertie) {
this.sommeConvertie = sommeConvertie;
}
public double getResultatConversion() {
return this.resultatConversion;
}
public void setResultatConversion(double resultatConversion) {
this.resultatConversion = resultatConversion;
}

public String afficher() {
return super.afficher() + " De:" + deviseDepart + " Vers:" + deviseArrivee + " SommeConvertie:" + sommeConvertie + " Resultat:" + resultatConversion;
}
}

class TransactionAnnulation extends Transaction {
private int tidTransactionAnnulee;
private double sommeRemboursee;

TransactionAnnulation(StatutTransaction statut, int tidTransactionAnnulee, double sommeRemboursee) {
super( TypeTransaction.ANNULATION_TRANSACTION, statut);
this.tidTransactionAnnulee = tidTransactionAnnulee;
this.sommeRemboursee = sommeRemboursee;
}

public int getTidTransactionAnnulee() {
return this.tidTransactionAnnulee;
}
public void setTidTransactionAnnulee(int tidTransactionAnnulee) {
this.tidTransactionAnnulee = tidTransactionAnnulee;
}
public double getSommeRemboursee() {
return this.sommeRemboursee;
}
public void setSommeRemboursee(double sommeRemboursee) {
this.sommeRemboursee = sommeRemboursee;
}

public String afficher(){
    return super.afficher()+"TransactionAnnulee:"+tidTransactionAnnulee+"SommeRemboursee:"+sommeRemboursee;
}
}

