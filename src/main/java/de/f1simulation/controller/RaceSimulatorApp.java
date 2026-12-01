package de.f1simulation.controller;

import com.badlogic.gdx.Game;
import com.badlogic.gdx.utils.ScreenUtils;
import de.f1simulation.config.ApplicationConstants;

/**
 * Grundlegender Anwendungslebenszyklus
 * verwaltet die Anwendung und ihre Szene.
 */
public class RaceSimulatorApp extends Game {

    private RaceController raceController;

    @Override
    public void create() {
        raceController = new RaceController();
        raceController.startRace();
        System.out.println("Application created");
    }

    @Override
    public void render() {
        ScreenUtils.clear(
                ApplicationConstants.BACKGROUND_RED,
                ApplicationConstants.BACKGROUND_GREEN,
                ApplicationConstants.BACKGROUND_BLUE,
                ApplicationConstants.BACKGROUND_ALPHA
        );
    }

    @Override
    public void resize(int width, int height) {
        System.out.println("Window resized: " + width + "x" + height);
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
        raceController.stopRace();
        System.out.println("Application disposed");
    }
}
