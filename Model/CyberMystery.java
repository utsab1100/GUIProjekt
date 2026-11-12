package GUIProjekt.Model;
import java.io.*;
import java.util.*;
import GUIProjekt.Model.*;
public class CyberMystery {
    private Quiz quiz;
    private Verwaltung verwaltung;
    private Mystery mystery;
    public CyberMystery(){
        this.quiz = new Quiz();
        this.mystery = new Mystery();
        this.verwaltung = new Verwaltung();
    }
    public Quiz getQuiz(){
        return quiz;
    }
    public Mystery getMystery(){
        return mystery;
    }
    public Verwaltung getVerwaltung(){
        return verwaltung;
    }
}
