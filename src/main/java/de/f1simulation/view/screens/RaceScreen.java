package de.f1simulation.view.screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.ScreenAdapter;
import com.badlogic.gdx.graphics.Camera;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.utils.ScreenUtils;
import com.badlogic.gdx.utils.viewport.ExtendViewport;
import com.badlogic.gdx.utils.viewport.Viewport;

import de.f1simulation.config.ApplicationConstants;
import de.f1simulation.controller.RaceSimulatorApp;
import de.f1simulation.model.render.PointRacetrack;
import de.f1simulation.util.Racetrack2DRenderer;

public class RaceScreen extends ScreenAdapter {

    private final RaceSimulatorApp app;
    private final PointRacetrack track;
    
    private SpriteBatch spriteBatch; 
    private ShapeRenderer shapeRenderer; // currently renders the track
    private Camera camera;
    private Viewport viewport;

    private float worldWidth;
    private float worldHeigth;

    private Texture carTexture;

    public RaceScreen(RaceSimulatorApp app, PointRacetrack track, float worldWidth, float worldHeigth) {
        this.app = app;
        this.track = track;
        this.worldWidth = worldWidth;
        this.worldHeigth = worldHeigth;
    }

    @Override
    public void show() {
        this.camera = new OrthographicCamera();
        this.viewport = new ExtendViewport(this.worldWidth, this.worldHeigth, this.camera);
        this.shapeRenderer = new ShapeRenderer();
        this.spriteBatch = new SpriteBatch();
        this.carTexture = new Texture(Gdx.files.classpath("car/sample_car.png"));


        System.out.println("Application created");
    }

    @Override
    public void render(float delta) {
        ScreenUtils.clear(0.1f, 0.15f, 0.2f, 1f);
        
        viewport.apply();
        shapeRenderer.setProjectionMatrix(this.camera.combined);
        spriteBatch.setProjectionMatrix(this.camera.combined);

        Racetrack2DRenderer.render(this.shapeRenderer, this.spriteBatch, this.carTexture, this.track);
    }

    @Override
    public void resize(int width, int height) {
        System.out.println("Window resized: " + width + "x" + height);
        this.viewport.update(width, height, true);
    }

    @Override
    public void pause() {
        System.out.println("Application paused");
    }

    @Override
    public void resume() {
        System.out.println("Application resumed");
    }

    @Override
    public void dispose() {
        System.out.println("Application disposed");
        if (shapeRenderer != null) {
            shapeRenderer.dispose();
        }
    }

}
