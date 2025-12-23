package de.deraltewitz;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;


public class Player {
    private float xp;   //x-Position
    private float yp;   // Y Position

    private boolean isWalking = false;  // wird benötigt für laufbewegung


    private float walktime = 0;  // walktime soll die zeit zählen wenn sich bewegt wird
    private boolean movedplayer = false;  // hier soll gesagt werden bewegt sich der player true oder nicht false
    boolean stepA=true;

    private float playerschuhscale=0.08f;
    private float playerrumpfscale=0.12f;
    private float playerkopfscale=0.15f;

    Player(float xp,float yp){
        this.xp=xp;
        this.yp=yp;
    }
    public void move(float xp2, float yp2,float worldwith, float worldhigh){  // die methode move erstellt über die die steuerung läuft

        xp += xp2;
        yp += yp2;

        // links / rechts begrenzen
        xp = Math.max(0, xp);
        xp = Math.min(worldwith-100, xp);  //-100 damit der player nicht über die border läuft

        // unten / oben begrenzen
        yp = Math.max(0, yp);
        yp = Math.min(worldhigh-100, yp);

        if(xp2 != 0 || yp2 != 0){
            movedplayer = true;  //Das ist nur ein Merker: „In diesem Frame wurde der Spieler bewegt.“
        }                        //Wichtig: movedplayer ist nicht “läuft dauerhaft”, sondern “wurde gerade bewegt”.
    }

    public void update(float dt){
        isWalking = movedplayer;
        //Du kopierst den Merker:
        //movedplayer sagt: “in diesem Frame bewegt”
        //isWalking sagst du damit: “also laufe ich gerade”
        //isWalking wird benutzt fürs Zeichnen (Wippen).

        if(movedplayer){
            walktime += dt; // „Zähle Zeit hoch, solange ich laufe.“
            if(walktime>0.3){  // Sobald diese Zeit über 0,3 Sekunden ist:
                stepA = !stepA;  // stepA ist dein Umschalter für “linker Fuß / rechter Fuß” (bzw. Phase A / Phase B).
                walktime=0;  // Wenn du nicht läufst: Animation zurück auf „Startposition“.
            }
        }
        else{
            walktime = 0;  // wenn movedplayer false ist
            stepA=true;
        }
        movedplayer = false; //„Okay, Frame ist vorbei. Ich setze den Merker wieder zurück.“


    }

    public void zeichnespieler(SpriteBatch batch, Assetsmanager playergrafik){
        float schritt = 0;   //Wenn du nicht läufst → bleibt alles 0 → Player steht still.
        float bodywippen = 0;
        float kopfwippen = 0;

        if (isWalking) {
            if (stepA) {  //wenn isWalking true Dann wird je nach Phase (stepA) entschieden: Phase A:
                schritt = 3;  // Schuh1 hoch
                bodywippen = 1;  // Körper leicht hoch
                kopfwippen = 2;  // Kopf etwas mehr hoch
            } else {
                schritt = -3;  //Phase B: genau anders rum (negative Werte)
                bodywippen = -1;
                kopfwippen= -1;
            }
        }

        batch.draw(playergrafik.getPlayerschuh1(),xp+28,yp-12+schritt,playergrafik.getPlayerschuh1().getWidth()*playerschuhscale,playergrafik.getPlayerschuh1().getHeight()*playerschuhscale);
        batch.draw(playergrafik.getPlayerrumpf(),xp,yp+bodywippen,playergrafik.getPlayerrumpf().getWidth()*playerrumpfscale,playergrafik.getPlayerrumpf().getHeight()*playerrumpfscale);
        batch.draw(playergrafik.getPlayerkopf(),xp-15,yp+30+kopfwippen,playergrafik.getPlayerkopf().getWidth()*playerkopfscale,playergrafik.getPlayerkopf().getHeight()*playerkopfscale);
        batch.draw(playergrafik.getPlayerschuh2(),xp+6,yp-14-schritt,playergrafik.getPlayerschuh2().getWidth()*playerschuhscale,playergrafik.getPlayerschuh2().getHeight()*playerschuhscale);

    }

    public float getXp() {  // Getter für x und Y position um an die camera die postion des spieler zu geben
        return xp;
    }
    public float getYp(){
        return yp;
    }
}
