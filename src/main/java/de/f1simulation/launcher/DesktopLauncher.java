package de.f1simulation.launcher;

import com.badlogic.gdx.backends.lwjgl3.Lwjgl3Application;
import com.badlogic.gdx.backends.lwjgl3.Lwjgl3ApplicationConfiguration;
import de.f1simulation.config.ApplicationConstants;
import de.f1simulation.controller.RaceSimulatorApp;

/**
 * Startet die Desktopanwendung mit LWJGL3
 */
public class DesktopLauncher {

    private static final String START_WINDOW_TITLE = "F1 Race Simulator";

    public static void main(String[] args) {
        Lwjgl3ApplicationConfiguration configuration = new Lwjgl3ApplicationConfiguration();

        configuration.setTitle(START_WINDOW_TITLE);
        configuration.setWindowedMode(ApplicationConstants.START_WINDOW_WIDTH,
                ApplicationConstants.START_WINDOW_HEIGHT);
        configuration.setForegroundFPS(ApplicationConstants.FOREGROUND_FPS);
        configuration.useVsync(true);
        configuration.setResizable(true);

        new Lwjgl3Application(new RaceSimulatorApp(), configuration);
    }
}
