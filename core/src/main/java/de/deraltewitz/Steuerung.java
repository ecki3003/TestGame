package de.deraltewitz;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;

public class Steuerung {
    private float speed = 100;

    private Player player;  // variable player erstellt

    Steuerung(Player player) {
        this.player = player;   // die variable player erhält den original player
    }
    public void update(float dt,float worldwith, float worldhigh){

        if(Gdx.input.isKeyPressed(Input.Keys.LEFT)) player.move(-speed*dt,0,worldwith,worldhigh); //die methode player move steuern
        if(Gdx.input.isKeyPressed(Input.Keys.RIGHT)) player.move(speed*dt,0,worldwith, worldhigh);
        if(Gdx.input.isKeyPressed(Input.Keys.DOWN)) player.move(0,-speed*dt,worldwith, worldhigh);
        if(Gdx.input.isKeyPressed(Input.Keys.UP)) player.move(0,speed*dt,worldwith,worldhigh);

    }
}
