package GUIProjekt.Model;

public class Mystery {
    private int punkte;
    private int leben;
    private String[] hinweise;
    private String[] verdaechtige;
    private String taeter;
    private String loesungswort;
    public Mystery(){
        this.punkte = 0;
        this.leben = 3;
        this.aktuellerHinweis = 0;
        this.hinweise = new String[]{
                "",
                "",
                ""
        };
        this.verdaechtige = new String[]{
                "Verdaechtiger 1",
                "Verdaechtiger 2",
                "Verdaechtiger 3",
                "Verdaechtiger 4",
                "Verdaechtiger 5"
        };
        this.taeter = "Verdaechtiger 2";
    }
    private int aktuellerHinweis;
    public int getPunkte() {
        return punkte;
    }
    public int getLeben() {
        return leben;
    }
    public int getAktuellerHinweis(){return aktuellerHinweis;}
    public String[] getVerdaechtige(){return verdaechtige;}
    public String getLoesungswort(){return loesungswort;}
    public void lebenVerlieren(){
        if(this.leben > 0){
            this.leben--;
        }
    }
}
