package de.deraltewitz;

import com.badlogic.gdx.graphics.Texture;
import java.util.ArrayList;
import java.util.Random;

public class Assetsmanager {


    private Texture playerkopf;                         //Variablen der Texturen erstellen
    private Texture playerrumpf;
    private Texture playerschuh1;
    private Texture playerschuh2;

    private Texture wiese1;
    private Texture wiese2;



    public void load() {//Grafiken laden

        playerkopf =new Texture("eigene/normalkopf2a.png");    //Bilder werden geladen

        playerrumpf =new Texture("eigene/rumpf2.png");

        playerschuh1 =new Texture("eigene/schuh2.png");

        playerschuh2 = new Texture("eigene/schuh2.png");


        wiese1 = new Texture("welt/wiese/wiese3a.png");
        wiese2 = new Texture("welt/wiese/wiese3b.png");


    }


    public void dispose() {     //hier dispose , Grafiken werden wieder aus speicher gelöscht , sonst crash


    }

        public Texture getPlayerkopf(){return playerkopf;}   //Getter für die Grafiken

        public Texture getPlayerschuh1(){ return playerschuh1; }

        public Texture getPlayerschuh2() { return playerschuh2; }

        public Texture getPlayerrumpf() {return playerrumpf;}

    public Texture getWiese1(){return wiese1;}

    public Texture getWiese2(){return wiese2;}


}




