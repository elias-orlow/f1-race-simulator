package de.f1simulation.util;

import java.util.ArrayList;
import java.util.UUID;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer.ShapeType;
import com.badlogic.gdx.math.Matrix3;
import com.badlogic.gdx.math.Vector2;
import de.f1simulation.config.ApplicationConstants;
import de.f1simulation.model.render.OrientedPoint2;
import de.f1simulation.model.render.PointRacetrack;
import de.f1simulation.model.render.PointSegment;

public class Racetrack2DRenderer {

    private static final float CAR_LEN = 7f;
    private static final float CAR_HEIGTH = 3f;
    private static final float LINE_THICKNESS = 0.3f;

    public static void render(ShapeRenderer shapeRenderer, SpriteBatch spriteBatch, Texture carTexture, PointRacetrack racetrack) {
        ArrayList<PointSegment> pointSegments = racetrack.getPointTrack();

        for (PointSegment ps : pointSegments) {

            drawLineFromPoints(shapeRenderer, ps.getLeftBound(), Color.BLUE, 0);
            drawLineFromPoints(shapeRenderer, ps.getRightBound(), Color.BLUE, 0);

            for (int i = 0; i < ps.getCarMiddleLanes().size(); i++) {
                ArrayList<OrientedPoint2> middleLane = ps.getCarMiddleLanes().get(i);
                int centerPointIndex = ps.getCenterPoints().size() / 2;

                drawLineFromPoints(shapeRenderer, middleLane, Color.GRAY, 0);

                UUID occupyingCarId = ps.getTiles().get(i).getOccupyingCarId();
                if (occupyingCarId != null) {
                    Color highlightColor = colorFromUUIDHash(occupyingCarId);
                    OrientedPoint2 centerPoint = middleLane.get(centerPointIndex);
                
                    spriteBatch.begin();
                    spriteBatch.draw(
                        carTexture,
                        centerPoint.x - CAR_LEN / 2f, centerPoint.y - CAR_HEIGTH / 2f,
                        CAR_LEN / 2f, CAR_HEIGTH / 2f,
                        CAR_LEN, CAR_HEIGTH,
                        1f, 1f,
                        centerPoint.getOrientationAngle(),
                        0, 0,
                        carTexture.getWidth(), carTexture.getHeight(),
                        false, false
                    );
                    spriteBatch.end();

                    drawThickRectangle(shapeRenderer,
                            calculateRectPointsForCar(centerPoint, CAR_LEN, CAR_HEIGTH),
                            LINE_THICKNESS,
                            highlightColor);

                }
            }
        }
    }

    private static float[] calculateRectPointsForCar(OrientedPoint2 origin, float rectLength, float rectHeigth) {
        float[] rectPointComponents = new float[8];

        Matrix3 R = new Matrix3().setToRotation(origin.getOrientationAngle());

        // center in (0,0) so that it gets rotated correctly
        Vector2[] rectPointOffsets = {
                new Vector2(-rectLength / 2, -rectHeigth / 2),
                new Vector2(-rectLength / 2, rectHeigth / 2),
                new Vector2(rectLength / 2, rectHeigth / 2),
                new Vector2(rectLength / 2, -rectHeigth / 2)
        };

        int rectPointComponentsIndex = 0;
        for (int i = 0; i < rectPointOffsets.length; i++) {
            rectPointOffsets[i].mul(R);

            // add rotated x offset to origin x and write to float array
            rectPointComponents[rectPointComponentsIndex] = origin.x + rectPointOffsets[i].x;
            rectPointComponentsIndex++;

            // add rotated y offset to origin y and write to float array
            rectPointComponents[rectPointComponentsIndex] = origin.y + rectPointOffsets[i].y;
            rectPointComponentsIndex++;
        }

        return rectPointComponents;
    }

    private static Color colorFromUUIDHash(UUID uuid) {
        ArrayList<Color> colors = ApplicationConstants.CAR_COLORS; 
        int index = Math.floorMod(uuid.hashCode(), colors.size());;
        return colors.get(index);
    }

    /**
     * I could use the beginshape line and polygon method, but its limited to a
     * width to 1px.
     */
    private static void drawThickRectangle(ShapeRenderer shapeRenderer, float[] points, float thickness, Color color) {
        if (points == null || points.length < 2)
            return;

        shapeRenderer.begin(ShapeType.Filled);
        shapeRenderer.setColor(color);

        for (int i = 0; i < points.length; i += 2) {
            float x1 = points[i];
            float y1 = points[i + 1];
            float x2 = points[(i + 2) % points.length];
            float y2 = points[(i + 3) % points.length];
            shapeRenderer.rectLine(x1, y1, x2, y2, thickness);
        }

        shapeRenderer.end();
    }

    private static void drawLineFromPoints(ShapeRenderer shapeRenderer, ArrayList<OrientedPoint2> pointList,
            Color color,
            int highlightIndex) {
        shapeRenderer.begin(ShapeType.Filled);

        for (int i = 0; i < pointList.size() - 1; i++) {

            if (i == highlightIndex) {
                shapeRenderer.setColor(Color.GREEN);
            } else {
                shapeRenderer.setColor(color);
            }

            Vector2 a = pointList.get(i);
            Vector2 b = pointList.get(i + 1);
            shapeRenderer.rectLine(a.x, a.y, b.x, b.y, LINE_THICKNESS);
        }

        shapeRenderer.end();
    }
}
