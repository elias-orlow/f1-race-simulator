package de.f1simulation.model.factory;

import java.util.ArrayList;

import de.f1simulation.model.RaceTrackConfig;
import de.f1simulation.model.track.RaceTrack;
import de.f1simulation.model.track.Segment;

/**
 * FactoryClass for RaceTrack implements the necessary logic for creating a
 * RaceTrack with the correct segments and angles.
 */
public class RaceTrackFactory {
    /**
     * Creates a Racetrack length = 200 Segments, width 3 to 6 Tiles.
     * 
     * @return RaceTracke
     */
    public static RaceTrack createTrackOne() {
        ArrayList<Segment> segments = new ArrayList<>();
        SegmentFactory segmentFactory = new SegmentFactory();

        // HÄLFTE 1 (100 Segmente, Winkel-Summe: -180°)

        // 1. Start/Ziel-Gerade (20 Segmente, 0°)
        for (int i = 0; i < 12; i++)
            segments.add(segmentFactory.createSegment(6, 0f)); // breit (Start/Ziel)
        for (int i = 0; i < 4; i++)
            segments.add(segmentFactory.createSegment(5, 0f)); // langsam schmaler
        for (int i = 0; i < 4; i++)
            segments.add(segmentFactory.createSegment(4, 0f)); // weiter verengen

        // 2. Schikane 1 – Rechts-Links-Schwung (16 Segmente, Netto: 0°)
        for (int i = 0; i < 3; i++)
            segments.add(segmentFactory.createSegment(4, 5f)); // Rechtsknick Beginn
        for (int i = 0; i < 3; i++)
            segments.add(segmentFactory.createSegment(3, 5f)); // engste Stelle
        for (int i = 0; i < 4; i++)
            segments.add(segmentFactory.createSegment(3, 0f)); // Mittelstück
        for (int i = 0; i < 3; i++)
            segments.add(segmentFactory.createSegment(3, -5f)); // Linksknick Beginn
        for (int i = 0; i < 3; i++)
            segments.add(segmentFactory.createSegment(4, -5f)); // Ausgang öffnet sich

        // 3. Kurze Anbremsgerade vor Kurve 1 (4 Segmente, 0°)
        for (int i = 0; i < 4; i++)
            segments.add(segmentFactory.createSegment(5, 0f));

        // 4. Kurve 1 – Schnelle, weite 90°-Linkskurve (18 Segmente, -90°)
        for (int i = 0; i < 12; i++)
            segments.add(segmentFactory.createSegment(5, -5f));
        for (int i = 0; i < 6; i++)
            segments.add(segmentFactory.createSegment(4, -5f));

        // 5. Seitengerade rechts (18 Segmente, 0°)
        for (int i = 0; i < 5; i++)
            segments.add(segmentFactory.createSegment(4, 0f));
        for (int i = 0; i < 5; i++)
            segments.add(segmentFactory.createSegment(5, 0f));
        for (int i = 0; i < 5; i++)
            segments.add(segmentFactory.createSegment(6, 0f));
        for (int i = 0; i < 3; i++)
            segments.add(segmentFactory.createSegment(5, 0f));

        // 6. Kurve 2 – Engere 90°-Linkskurve (9 Segmente, -90°)
        for (int i = 0; i < 3; i++)
            segments.add(segmentFactory.createSegment(4, -10f)); // Einlenken
        for (int i = 0; i < 3; i++)
            segments.add(segmentFactory.createSegment(3, -10f)); // Scheitelpunkt
        for (int i = 0; i < 3; i++)
            segments.add(segmentFactory.createSegment(4, -10f)); // Öffnen am Ausgang

        // 7. Gegengerade – Teil 1 (15 Segmente, 0°)
        for (int i = 0; i < 5; i++)
            segments.add(segmentFactory.createSegment(4, 0f));
        for (int i = 0; i < 5; i++)
            segments.add(segmentFactory.createSegment(5, 0f));
        for (int i = 0; i < 5; i++)
            segments.add(segmentFactory.createSegment(6, 0f));

        // =====================================================================
        // HÄLFTE 2 (100 Segmente, exakt gleiche Winkel → Winkel-Summe: -180°)
        // =====================================================================

        // 8. Gegengerade – Teil 2 (20 Segmente, 0°)
        for (int i = 0; i < 10; i++)
            segments.add(segmentFactory.createSegment(6, 0f)); // volle Breite
        for (int i = 0; i < 5; i++)
            segments.add(segmentFactory.createSegment(5, 0f)); // leicht schmaler
        for (int i = 0; i < 5; i++)
            segments.add(segmentFactory.createSegment(4, 0f)); // Anbremszone

        // 9. Schikane 2 – Rechts-Links-Schwung (16 Segmente, Netto: 0°)
        for (int i = 0; i < 3; i++)
            segments.add(segmentFactory.createSegment(4, 5f));
        for (int i = 0; i < 3; i++)
            segments.add(segmentFactory.createSegment(3, 5f));
        for (int i = 0; i < 4; i++)
            segments.add(segmentFactory.createSegment(3, 0f));
        for (int i = 0; i < 3; i++)
            segments.add(segmentFactory.createSegment(3, -5f));
        for (int i = 0; i < 3; i++)
            segments.add(segmentFactory.createSegment(4, -5f));

        // 10. Kurze Anbremsgerade vor Kurve 3 (4 Segmente, 0°)
        for (int i = 0; i < 4; i++)
            segments.add(segmentFactory.createSegment(4, 0f));

        // 11. Kurve 3 – Schnelle, weite 90°-Linkskurve (18 Segmente, -90°)
        for (int i = 0; i < 6; i++)
            segments.add(segmentFactory.createSegment(5, -5f));
        for (int i = 0; i < 12; i++)
            segments.add(segmentFactory.createSegment(6, -5f));

        // 12. Seitengerade links (18 Segmente, 0°)
        for (int i = 0; i < 6; i++)
            segments.add(segmentFactory.createSegment(6, 0f));
        for (int i = 0; i < 6; i++)
            segments.add(segmentFactory.createSegment(5, 0f));
        for (int i = 0; i < 6; i++)
            segments.add(segmentFactory.createSegment(4, 0f));

        // 13. Kurve 4 – Engere 90°-Linkskurve (9 Segmente, -90°)
        for (int i = 0; i < 3; i++)
            segments.add(segmentFactory.createSegment(4, -10f));
        for (int i = 0; i < 6; i++)
            segments.add(segmentFactory.createSegment(3, -10f)); // enger Scheitel & Ausgang

        // 14. Zielgerade – Beschleunigung zu Start/Ziel (15 Segmente, 0°)
        for (int i = 0; i < 4; i++)
            segments.add(segmentFactory.createSegment(4, 0f));
        for (int i = 0; i < 5; i++)
            segments.add(segmentFactory.createSegment(5, 0f));
        for (int i = 0; i < 6; i++)
            segments.add(segmentFactory.createSegment(6, 0f)); // schließt mit Breite 6 an Segment 1 an

        return new RaceTrack(segments);
    }

    public static RaceTrackConfig createTrackOneConfig() {
        return new RaceTrackConfig(RaceTrackFactory.createTrackOne(), 400, 300, 0f, 1400, 1000);
    }

    /**
     * Creates a small oval racetrack consisting of 30 segments
     * with a variable width of 3 to 6 tiles.
     *
     * @return the generated racetrack
     */
    public static RaceTrack createTrackTwo() {
        ArrayList<Segment> segments = new ArrayList<>();
        SegmentFactory segmentFactory = new SegmentFactory();

        for (int half = 0; half < 2; half++) {

            // Straight (6 segments)
            for (int i = 0; i < 4; i++)
                segments.add(segmentFactory.createSegment(6, 0f));

            for (int i = 0; i < 2; i++)
                segments.add(segmentFactory.createSegment(5, 0f));

            // 180-degree left turn (9 segments)
            for (int i = 0; i < 3; i++)
                segments.add(segmentFactory.createSegment(4, -20f));

            for (int i = 0; i < 3; i++)
                segments.add(segmentFactory.createSegment(3, -20f));

            for (int i = 0; i < 2; i++)
                segments.add(segmentFactory.createSegment(4, -20f));

            segments.add(segmentFactory.createSegment(5, -20f));
        }

        return new RaceTrack(segments);
    }

    public static RaceTrackConfig createTrackTwoConfig() {
        return new RaceTrackConfig(RaceTrackFactory.createTrackTwo(), 50, 20, 0f, 140, 100);
    }

}
