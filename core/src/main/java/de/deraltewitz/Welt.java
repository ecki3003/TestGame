package de.deraltewitz;
import java.util.Random;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.utils.ScreenUtils;

public class Welt {
    private int[][] weltkarte = new int[33][48];  // erstellt ein 2D Array (einige Kacheln mehr das man den Rand nicht sieht)
    Random zufall = new Random();


    Welt() {

        for (int i = 0; i < weltkarte.length; i++) {                //Das 2D Array befüllen mit Zufallzahlen
            for (int a = 0; a < weltkarte[i].length; a++) {
                weltkarte[i][a] = zufall.nextInt(2);
            }
        }


    }

    public void zeichnen(SpriteBatch batch, Assetsmanager playergrafik) {


        for (int i = 0; i < weltkarte.length; i++) {                //Das 2D Array befüllen mit Grafik
            for (int a = 0; a < weltkarte[i].length; a++) {
                if (weltkarte[i][a] == 0) {
                    batch.draw(
                        playergrafik.getWiese1(),
                        a * 64,
                        i * 64
                    );
                } else {
                    batch.draw(
                        playergrafik.getWiese2(),
                        a * 64,
                        i * 64
                    );
                }

            }
        }
    }


    public void render() {
        ScreenUtils.clear(0.15f, 0.15f, 0.2f, 1f);
    }
}


