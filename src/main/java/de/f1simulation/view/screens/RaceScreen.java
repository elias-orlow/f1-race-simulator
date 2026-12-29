package de.f1simulation.view.screens;

import com.badlogic.gdx.ScreenAdapter;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.utils.ScreenUtils;
import de.f1simulation.config.ApplicationConstants;
import de.f1simulation.controller.RaceSimulatorApp;
import de.f1simulation.controller.Racetrack2DMapper;
import de.f1simulation.controller.Racetrack2DRenderer;
import de.f1simulation.model.PointRacetrack;
import de.f1simulation.model.track.RaceTrack;

import java.util.ArrayList;
import java.util.UUID;


public class RaceScreen extends ScreenAdapter {

    private final RaceSimulatorApp app;
    private final RaceTrack track;

    public RaceScreen (RaceSimulatorApp app, RaceTrack track){
        this.app = app;
        this.track = track;

    }


    // number of points per segment
    private static final int RESOLUTION = 100;
    // scales the shapeRenderer
    private static final float RENDER_SCALE = 6f;

    // currently renders the track
    private ShapeRenderer shapeRenderer;
    // attribute to transfer from create() -> render()
    private PointRacetrack pointRacetrack;

    @Override
    public void show() {
        System.out.println("Application created");

        /*
         * Kleiner Disclaimer:
         * Ich habe diese Methode ein bisschen als main()-methode missbraucht, die
         * Berechnungen leben aber in den hier verwendeten und instantiierten Klassen.
         * Das zeichnen wird in der render()-methode ausgefuehrt.
         */

        /*
         * temporary creation of racetrack to test functionality
         */
        createTestColorPalette();

        // currently, the track gets rendered here
        this.shapeRenderer = new ShapeRenderer();
        shapeRenderer.scale(RENDER_SCALE, RENDER_SCALE, 1f);

        // create test racetrack
        //ArrayList<MockSegment> track = createTestRacetrack();

        // map track to 2D
        Racetrack2DMapper mapper2D = new Racetrack2DMapper(100, 40, 0, RESOLUTION);
        PointRacetrack pointRacetrack = mapper2D.mapTo2DPointRacetrack(this.track);

        // send to render
        renderPositionsToScreen(pointRacetrack);
    }

//    /**
//     * Temporary Method for creating test racetrack
//     */
//    private ArrayList<MockSegment> createTestRacetrack() {
//        MockTile[] usedSegementThreeWidth = new MockTile[3];
//        usedSegementThreeWidth[0] = new MockTile(UUID.randomUUID());
//        usedSegementThreeWidth[2] = new MockTile(UUID.randomUUID());
//
//        MockTile[] usedSegementTwoWidth = new MockTile[2];
//        usedSegementTwoWidth[1] = new MockTile(UUID.randomUUID());
//
//        MockTile[] usedSegementOneWidth = new MockTile[1];
//        usedSegementOneWidth[0] = new MockTile(UUID.randomUUID());
//
//        ArrayList<MockSegment> track = new ArrayList<MockSegment>();
//        track.add(new MockSegment(0f, usedSegementThreeWidth)); // Start/Ziel-Gerade (breit)
//        track.add(new MockSegment(0, new MockTile[3]));
//        track.add(new MockSegment(-45, new MockTile[2])); // Anbremszone
//        track.add(new MockSegment(-45, new MockTile[1])); // Enge 90°-Kurve (schmal)
//        track.add(new MockSegment(0, usedSegementOneWidth)); // Kurzes, enges Verbindungsstück
//        track.add(new MockSegment(-45, new MockTile[2])); // Kurvenausgang öffnet sich
//        track.add(new MockSegment(-45, new MockTile[2]));
//        track.add(new MockSegment(0, new MockTile[3])); // Gegengerade (breit)
//        track.add(new MockSegment(0, new MockTile[3]));
//        track.add(new MockSegment(45, usedSegementTwoWidth)); // Schikane (Rechtsknick)
//        track.add(new MockSegment(-45, new MockTile[2])); // Schikane (Linksknick)
//        track.add(new MockSegment(-45, new MockTile[2]));
//        track.add(new MockSegment(-45, new MockTile[1])); // Enge Kurvenpassage
//        track.add(new MockSegment(0, new MockTile[2])); // Kurze Gerade nach oben
//        track.add(new MockSegment(-45, new MockTile[2]));
//        track.add(new MockSegment(-45, new MockTile[2]));
//        track.add(new MockSegment(45, new MockTile[2])); // „Bus-Stop“-Schikane vor Start/Ziel
//        track.add(new MockSegment(-45, new MockTile[3])); // Rausbeschleunigen auf Start/Ziel
//        return track;
//    }

    /**
     * Temporary Method for creating test color palette
     */
    private void createTestColorPalette() {
        // CAR_COLORS.add(Color.BLUE);
        ApplicationConstants.CAR_COLORS.add(Color.RED);
        // CAR_COLORS.add(Color.GREEN);
        ApplicationConstants.CAR_COLORS.add(Color.ORANGE);
        ApplicationConstants.CAR_COLORS.add(Color.PURPLE);
        ApplicationConstants.CAR_COLORS.add(Color.CYAN);
        ApplicationConstants.CAR_COLORS.add(Color.PINK);
        ApplicationConstants.CAR_COLORS.add(Color.YELLOW);
        ApplicationConstants.CAR_COLORS.add(Color.BROWN);
        ApplicationConstants.CAR_COLORS.add(Color.TEAL);
    }

    /**
     * Temporary method for transfer from create() -> render()
     */
    private void renderPositionsToScreen(PointRacetrack pointRacetrack) {
        this.pointRacetrack = (pointRacetrack != null) ? pointRacetrack : new PointRacetrack(new ArrayList<>());
    }

    @Override
    public void render(float delta) {
        ScreenUtils.clear(0.1f, 0.15f, 0.2f, 1f);

        Racetrack2DRenderer.render(this.shapeRenderer, this.pointRacetrack);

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
        System.out.println("Application disposed");
        if (shapeRenderer != null) {
            shapeRenderer.dispose();
        }
    }

}
