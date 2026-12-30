package de.f1simulation.controller;

import com.badlogic.gdx.Game;
import com.badlogic.gdx.Screen;
import de.f1simulation.model.RaceSetup;
import de.f1simulation.view.screens.MenuScreen;
import de.f1simulation.view.screens.RaceConfigScreen;
import de.f1simulation.view.screens.RaceScreen;

/**
 * Basic application lifecycle.
 * Manages the application lifecycle and navigation.
 */
public class RaceSimulatorApp extends Game {

    private RaceController raceController;

    @Override
    public void create() {
        raceController = new RaceController();
        showMenu();
        System.out.println("Application created");
    }

    public void showMenu() {
        changeScreen(new MenuScreen(this));
    }

    public void showRaceConfiguration() {
        changeScreen(new RaceConfigScreen(this));
    }

    public void startRace(RaceSetup setup) {
        raceController.prepareRace(setup);
        changeScreen(new RaceScreen(this, raceController.getPointRaceTrack(),
                raceController.getRaceTrackConfig().worldWidth(), raceController.getRaceTrackConfig().worldHeigth()));
        // TODO: Start simulation threads
    }

    private void changeScreen(Screen nextScreen) {
        Screen previousScreen = getScreen();

        // hides the previous screen and assigns the new one
        setScreen(nextScreen);

        // LibGDX does not automatically destroy the previous screen
        if (previousScreen != null) {
            previousScreen.dispose();
        }
    }

    @Override
    public void resize(int width, int height) {
        super.resize(width, height);
        System.out.println("Window resized: " + width + "x" + height);
    }

    @Override
    public void pause() {
        super.pause();
        System.out.println("Application paused");
    }

    @Override
    public void resume() {
        super.resume();
        System.out.println("Application resumed");
    }

    @Override
    public void dispose() {
        raceController.stopRace();

        Screen currentScreen = getScreen();
        setScreen(null);

        if (currentScreen != null) {
            currentScreen.dispose();
        }

        System.out.println("Application disposed");
    }

}
