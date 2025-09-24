public class point
{
    private String nom;
    private int abscisse;
    private int ordonnée;
    public point(String nom, int abscisse, int ordonnée){
        this.nom=nom;
        this.abscisse=abscisse;
        this.ordonnée=ordonnée;
    }
    public point(int abscisse,int ordonnée){
        this.abscisse=abscisse;
        this.ordonnée=ordonnée; 
        this.nom=".";   
        }
        public point(String nom){
        this.abscisse=abscisse;
        this.nom=nom;   
        }
    public void Affiche(){
        System.out.println(nom+"("+abscisse+","+ordonnée+")");
    }
    public void TranslHoriz (int a){
        abscisse+=a;
    }
    public void TranslVert (int a){
        ordonnée+=a;
    }
    public void Translation (int a, int b){
        ordonnée+=a;
        abscisse+=a;
    }
    public  boolean Coincide (point p){
        return p.abscisse==abscisse && p.ordonnée==ordonnée;
    }
    public String getNom(){
        return nom;
    }
    public int getAbscisse(){
        return abscisse;
    }
    public int getOrdonnées(){
        return ordonnée;
    }
    public void setNom(String ch){
        nom=ch;
    }
    public void setAbscisse(int a){
        abscisse=a;
    }
    public void setOrdonnée(int a){
        ordonnée=a;
    }
}
