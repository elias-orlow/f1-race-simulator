package de.f1simulation.model;

import java.util.ArrayList;

import de.f1simulation.model.mockups.MockTile;

public class PointSegment {
    private ArrayList<OrientedPoint2> centerPoints;
    private ArrayList<OrientedPoint2> leftBound;
    private ArrayList<OrientedPoint2> rightBound;
    private ArrayList<ArrayList<OrientedPoint2>> carMiddleLanes;

    private MockTile[] tiles;

    public PointSegment(MockTile[] tiles) {
        this.tiles = tiles;
        this.centerPoints = new ArrayList<OrientedPoint2>();

        this.leftBound = new ArrayList<OrientedPoint2>();
        this.rightBound = new ArrayList<OrientedPoint2>();

        this.carMiddleLanes = new ArrayList<ArrayList<OrientedPoint2>>();
        for (int i = 0; i < tiles.length; i++) {
            ArrayList<OrientedPoint2> middleLane = new ArrayList<OrientedPoint2>();
            this.carMiddleLanes.add(middleLane);
        }
    }

    public ArrayList<OrientedPoint2> getCenterPoints() {
        return centerPoints;
    }

    public int getTileNum() {
        return this.tiles.length;
    }

    public void addCenterPoint(OrientedPoint2 point) {
        this.centerPoints.add(point);
    }

    public ArrayList<OrientedPoint2> getLeftBound() {
        return leftBound;
    }

    public ArrayList<OrientedPoint2> getRightBound() {
        return rightBound;
    }

    public ArrayList<ArrayList<OrientedPoint2>> getCarMiddleLanes() {
        return carMiddleLanes;
    }

    public MockTile[] getTiles() {
        return tiles;
    }

    public void setCenterPoints(ArrayList<OrientedPoint2> centerPoints) {
        this.centerPoints = centerPoints;
    }

    public void setLeftBound(ArrayList<OrientedPoint2> leftBound) {
        this.leftBound = leftBound;
    }

    public void setRightBound(ArrayList<OrientedPoint2> rightBound) {
        this.rightBound = rightBound;
    }

    public void setCarMiddleLanes(ArrayList<ArrayList<OrientedPoint2>> carMiddleLanes) {
        this.carMiddleLanes = carMiddleLanes;
    }

    public void setTiles(MockTile[] tiles) {
        this.tiles = tiles;
    }

}
