package de.f1simulation.config;

import com.badlogic.gdx.graphics.Color;

import java.util.ArrayList;
import java.util.Arrays;

public class ApplicationConstants {

    public static final int START_WINDOW_WIDTH = 1280;
    public static final int START_WINDOW_HEIGHT = 720;
    public static final int FOREGROUND_FPS = 60;

    // Background color (RGBA)
    public static final float BACKGROUND_RED = 0.067f;
    public static final float BACKGROUND_GREEN = 0.094f;
    public static final float BACKGROUND_BLUE = 0.129f;
    public static final float BACKGROUND_ALPHA = 1f;

    // Window Limits
    public static final int MINIMAL_WIDTH_LIMIT = 680;
    public static final int MINIMAL_HEIGHT_LIMIT = 450;
    public static final int MAXIMAL_LIMITS = -1; // no limit

    public static final int STANDARD_ACTOR_WIDTH = 600;

    // number of (oriented) points per segment
    public static final int RESOLUTION = 100;

    // scales the shapeRenderer when rendering the track
    public static final float WORLD_WIDTH = 140;
    public static final float WORLD_HEIGTH = 100;
    
    // TODO these should be part of the RaceTrack, no global constant
    public static final int TRACK_X_OFFSET = 50;
    public static final int TRACK_Y_OFFSET = 20;
    public static final float TRACK_ANLGE_DEG = 0.0f;
    public static final int TILE_LEN = 10;

    public static final ArrayList<Color> CAR_COLORS = new ArrayList<>(Arrays.asList(
        Color.BLUE,
        Color.RED,
        Color.GREEN,
        Color.ORANGE,
        Color.PURPLE,
        Color.CYAN,
        Color.PINK,
        Color.YELLOW,
        Color.BROWN,
        Color.TEAL
    ));
}
