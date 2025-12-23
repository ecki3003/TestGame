package de.deraltewitz;

import com.badlogic.gdx.graphics.Texture;
import java.util.ArrayList;
import java.util.Random;

public class Assetsmanager {


    private Texture playerkopf;
    private Texture playerrumpf;
    private Texture playerschuh1;
    private Texture playerschuh2;


    public void load() {//Grafiken laden

        playerkopf =new Texture("eigene/normalkopf2a.png");

        playerrumpf =new Texture("eigene/rumpf2.png");

        playerschuh1 =new Texture("eigene/schuh2.png");

        playerschuh2 = new Texture("eigene/schuh2.png");


    }


    public void dispose() {     //hier dispose , Grafiken werden wieder aus speicher gelöscht , sonst crash


    }

        public Texture getPlayerkopf(){return playerkopf;}

        public Texture getPlayerschuh1(){ return playerschuh1; }

        public Texture getPlayerschuh2() { return playerschuh2; }

        public Texture getPlayerrumpf() {return playerrumpf;}


}




