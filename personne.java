public class personne{
    private String nom;
    private String prenom;
    private int age;
    private String sexe;
    public personne(){
        this.nom="Ben ALI";
        this.prenom="med";
        this.age=30;
        this.sexe="femme";
    }
    public personne(String nom,String prenom,int age,String sexe){
        this.nom=nom;
        this.prenom=prenom;
        this.age=age;
        this.sexe=sexe;
    }
    public String getnom(){
    return nom;
    }

public String getprenom(){
    return prenom;}

public int getage(){
    return age;
}
public String getsexe(){
    return sexe;
}
public void Affiche(){
        System.out.println(nom+","+prenom+","+age+","+sexe);
    }
public boolean sameLastName(personne p){
    return p.nom ==nom ;
}
public static void main(String [] args){
    personne p1;
    personne p2;
p1 =new personne();
p2 =new personne("ben naver","salah",31,"femme");
p1.Affiche();
p2.Affiche();
System.out.println(p1.sameLastName(p2));
if (p1.age > p2.age){
    System.out.println("\n"+p1.nom+"est plus ager");
}
else if( p1.age < p2.age){
    System.out.println("\n"+p2.nom+"est plus ager");
}
else{
   System.out.println("\n"+p2.nom+"meme age"); 
}}}