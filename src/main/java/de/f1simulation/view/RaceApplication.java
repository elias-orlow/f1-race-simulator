package de.f1simulation.view;

import java.util.ArrayList;

import com.badlogic.gdx.ApplicationAdapter;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.utils.ScreenUtils;

import de.f1simulation.controller.PointShifter;
import de.f1simulation.controller.Racetrack2DMapper;
import de.f1simulation.model.MockSegment;
import de.f1simulation.model.OrientedPoint2;

public class RaceApplication extends ApplicationAdapter {

    // Scales the shapeRenderer
    private static final int RESOLUTION = 20;

    // These are used to either draw the points of transfer them between the
    // create()- and the render()-function
    private ShapeRenderer shapeRenderer;
    private ArrayList<OrientedPoint2> middleLine = new ArrayList<OrientedPoint2>();
    private ArrayList<OrientedPoint2> leftBorder = new ArrayList<OrientedPoint2>();
    private ArrayList<OrientedPoint2> rightBorder = new ArrayList<OrientedPoint2>();

    @Override
    public void create() {
        System.out.println("Application created");

        /*
         * Kleiner Disclaimer:
         * Ich habe diese Methode ein bisschen als main()-methode missbraucht, die
         * Berechnungen leben aber in den hier verwendeten und instantiierten Klassen.
         * Das zeichnen wird in der render()-methode ausgefuehrt, hier in der
         * create()-methode erstelle ich zuerst eine mock-rennstrecke. Danach uebersetze
         * ich diese erst in "points", also einer Liste aus Punkten jeweils mit der
         * orientierung in der Rennstrecke gespeichert. Danach verwende ich die Klasse
         * PointShifter, um die Punkte parallel entlang der Rennstrecke (dafür brauche
         * den Winkel) zu verschieben. Somit kann ich nicht nur die Mittellinie der
         * Rennstrecke zeichnen, sondern theoretisch auch die Mittellinen der 1-3
         * Spruren oder halt die Linken und Rechten Grenzen der Rennstrecke.
         */

        // important for rendering, see render()
        this.shapeRenderer = new ShapeRenderer();
        float scale = 7;
        shapeRenderer.scale(scale, scale, 1f);

        // setup sample racetrack
        ArrayList<MockSegment> racetrack = new ArrayList<MockSegment>();
        racetrack.add(new MockSegment(0));
        racetrack.add(new MockSegment(0));
        racetrack.add(new MockSegment(-45));
        racetrack.add(new MockSegment(45));
        racetrack.add(new MockSegment(-45));
        racetrack.add(new MockSegment(-45));
        racetrack.add(new MockSegment(-45));
        racetrack.add(new MockSegment(-45));
        racetrack.add(new MockSegment(0));
        racetrack.add(new MockSegment(0));
        racetrack.add(new MockSegment(0));
        racetrack.add(new MockSegment(-45));
        racetrack.add(new MockSegment(45));
        racetrack.add(new MockSegment(-45));
        racetrack.add(new MockSegment(-45));
        racetrack.add(new MockSegment(-45));
        racetrack.add(new MockSegment(-45));
        racetrack.add(new MockSegment(0));

        // map to 2D
        Racetrack2DMapper mapper2D = new Racetrack2DMapper(50, 25, 0, RESOLUTION);
        ArrayList<OrientedPoint2> points = mapper2D.mapRacetrackTo2D(racetrack);

        // shift parallel for borders
        PointShifter shifter = new PointShifter(points);
        ArrayList<OrientedPoint2> leftBorder = shifter.shiftPointsInList(5);
        ArrayList<OrientedPoint2> rightBorder = shifter.shiftPointsInList(-5);

        // send to render
        renderPositionsToScreen(points, leftBorder, rightBorder);
    }

    private void renderPositionsToScreen(ArrayList<OrientedPoint2> positions, ArrayList<OrientedPoint2> leftBorder,
            ArrayList<OrientedPoint2> rightBorder) {
        this.middleLine = (positions != null) ? new ArrayList<OrientedPoint2>(positions) : new ArrayList<>();
        this.leftBorder = (leftBorder != null) ? new ArrayList<OrientedPoint2>(leftBorder) : new ArrayList<>();
        this.rightBorder = (rightBorder != null) ? new ArrayList<OrientedPoint2>(rightBorder) : new ArrayList<>();
    }

    @Override
    public void render() {
        ScreenUtils.clear(0.1f, 0.15f, 0.2f, 1f);

        // draw all of the lists with shapeRenderer
        shapeRenderer.begin(ShapeRenderer.ShapeType.Filled);

        drawPointList(this.middleLine, Color.GREEN, Color.RED);
        drawPointList(this.leftBorder, Color.GRAY, Color.RED);
        drawPointList(this.rightBorder, Color.GRAY, Color.RED);

        shapeRenderer.end();

    }

    private void drawPointList(ArrayList<OrientedPoint2> pointList, Color color1, Color color2) {
        for (int i = 0; i < pointList.size(); i++) {

            Vector2 p = pointList.get(i);
            boolean istGrenze = (i % RESOLUTION == 0);

            if (istGrenze) {
                shapeRenderer.setColor(color2);
            } else {
                shapeRenderer.setColor(color1);
            }
            shapeRenderer.circle(p.x, p.y, 0.3f);
        }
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
