package de.deraltewitz;

import com.badlogic.gdx.ApplicationAdapter;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.OrthographicCamera; //import kamera
import com.badlogic.gdx.utils.ScreenUtils;

/** {@link com.badlogic.gdx.ApplicationListener} implementation shared by all platforms. */
public class Main extends ApplicationAdapter {
    private SpriteBatch batch;

    private OrthographicCamera camera; //variable cammera

    private float worldwith=3000;
    private float worldhigh=2000;

    Welt welt1 = new Welt();
    Player p1 = new Player(100,120);
    Steuerung steuerung = new Steuerung(p1);  //verbindet Player und Steuerung


    private final Assetsmanager playergrafik = new Assetsmanager();


      float halfW; //für die halbe ansicht camera berechnung damit sie nicht über die border geht
      float halfH;




    @Override
    public void create() {
        batch = new SpriteBatch();
        playergrafik.load();
        camera = new OrthographicCamera();    // camera erstellen
        camera.setToOrtho(false, 800,480);
        camera.zoom = 1.0f;

        halfW = camera.viewportWidth / 2;       //berechnet die halbe größe der camera, wird benutzt
        halfH = camera.viewportHeight / 2;      //das cam nicht über bildschirmrand geht

    }

    @Override
    public void render() {
        welt1.render();
        float dt = Gdx.graphics.getDeltaTime();  // Delta Time
        steuerung.update(dt,worldwith,worldhigh);  //Steuerung aufrufen
        camera.position.set(Math.min(p1.getXp(),worldwith-halfW),Math.min(p1.getYp(),worldhigh-halfH),0);
        camera.update(); //erst Kamera updaten
        p1.update(dt);
        batch.setProjectionMatrix(camera.combined); //dann batch.setProjectionMatrix(camera.combined)
        batch.begin();
        p1.zeichnespieler(batch,playergrafik);
        batch.end();
    }

    @Override
    public void dispose() {
        batch.dispose();
        playergrafik.dispose();

    }
}
