class BaseDeDonneesHistorique{
    private java.sql.Connection connexion;
    public BaseDeDonneesHistorique(){
        try{
            Class.forName("org.sqlite.JDBC");
            connexion=java.sql.DriverManager.getConnection("jdbc:sqlite:historique.db");
            java.sql.Statement instruction=connexion.createStatement();
            instruction.execute("CREATE TABLE IF NOT EXISTS utilisateur(identifiant TEXT PRIMARY KEY)");
            instruction.execute("CREATE TABLE IF NOT EXISTS pile(identifiant TEXT PRIMARY KEY,pile BLOB)");
            System.out.println("Base de donnee prete");
        }
        catch(Exception e){
            System.out.println("Erreur base de donnees:"+e.getMessage());
        }
    }
    public void inserer(String identifiantUtilisateur,HistoriqueTransactions pile){
        try{
            java.sql.PreparedStatement registre=connexion.prepareStatement("INSERT OR IGNORE INTO utilisateur(identifiant)VALUES(?)");
            registre.setString(1,identifiantUtilisateur);
            registre.executeUpdate();
            java.io.ByteArrayOutputStream sortie=new java.io.ByteArrayOutputStream();
            java.io.ObjectOutputStream object=new java.io.ObjectOutputStream(sortie);
            object.writeObject(pile);
            object.close();
            byte[]pileEnOctets=sortie.toByteArray();
            java.sql.PreparedStatement depot=connexion.prepareStatement("INSERT OR REPLACE INTO pile(identifiant,pile)VALUES(?,?)");
            depot.setString(1,identifiantUtilisateur);
            depot.setBytes(2,pileEnOctets);
            depot.executeUpdate();
        }
        catch(Exception e){
            System.out.println("Erreur insertion:"+e.getMessage());
        }
    }
    public HistoriqueTransactions copier(String identifiantUtilisateur){
        HistoriqueTransactions pile=null;
        try{
            java.sql.PreparedStatement peche=connexion.prepareStatement("SELECT pile FROM pile WHERE identifiant=?");
            peche.setString(1,identifiantUtilisateur);
            java.sql.ResultSet resultat=peche.executeQuery();
            if(resultat.next()){
                byte[]pileEnOctets=resultat.getBytes(1);
                java.io.ObjectInputStream object= new java.io.ObjectInputStream(new java.io.ByteArrayInputStream(pileEnOctets));
                pile=(HistoriqueTransactions)object.readObject();
                object.close();

            }
        }
        
        catch(Exception e){
            System.out.println("Erreur copie:"+e.getMessage());
        }
        return pile;
        }
    }
