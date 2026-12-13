package de.f1simulation.view.screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.ScreenAdapter;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.*;
import com.badlogic.gdx.scenes.scene2d.utils.ChangeListener;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import com.badlogic.gdx.scenes.scene2d.utils.Drawable;
import com.badlogic.gdx.utils.Align;
import com.badlogic.gdx.utils.Scaling;
import com.badlogic.gdx.utils.ScreenUtils;
import com.badlogic.gdx.utils.viewport.ScreenViewport;
import de.f1simulation.config.ApplicationConstants;
import de.f1simulation.config.SetupConstants;
import de.f1simulation.model.RaceSetup;
import de.f1simulation.controller.RaceSimulatorApp;
import de.f1simulation.view.ui.MenuSkin;


/**
 * Displays the race configuration.
 */
public class RaceConfigScreen extends ScreenAdapter {

    private final RaceSimulatorApp app;

    private final Stage stage;
    private final Skin skin;

    private record TrackOption(
            RaceSetup.Track track,
            String cityName,
            Drawable cityImage
    ) {}

    private TrackOption[] trackOptions;

    private int selectedTrackIndex = 0;
    private boolean showTrackPreview = false;
    private int carCount = 10;

    private Image previewImage;
    private Label cityNameLabel;
    private Label previewHintLabel;
    private Label carCountLabel;

    private Drawable trackPlaceholder;
    private TextButton startButton;

    public RaceConfigScreen(RaceSimulatorApp app) {
        this.app = app;

        stage = new Stage(new ScreenViewport());
        skin = MenuSkin.create();

        buildConfigMenu();
    }

    private void buildConfigMenu() {
        Table root = new Table();
        root.setFillParent(true);
        root.setDebug(false);

        stage.addActor(root);

        root.add(createTitle()).width(ApplicationConstants.STANDARD_ACTOR_WIDTH).padBottom(30).row();
        root.add(createTrackMap()).width(ApplicationConstants.STANDARD_ACTOR_WIDTH).padBottom(25).row();
        root.add(createTrackSetup()).width(ApplicationConstants.STANDARD_ACTOR_WIDTH).padBottom(35).row();
        root.add(createStartButton()).width(ApplicationConstants.STANDARD_ACTOR_WIDTH).height(55);

    }


    private Actor createTitle() {
        Label title = new Label("RACE SETUP", skin);
        title.setFontScale(2.2f);
        title.setAlignment(Align.center);

        return title;
    }


    private Actor createTrackMap() {

        trackOptions = new TrackOption[]{
                new TrackOption(
                        RaceSetup.Track.MONACO,
                        "Monaco",
                        loadImage("cities/monaco.png")
                ),
                new TrackOption(
                        RaceSetup.Track.BARCELONA,
                        "Barcelona",
                        loadImage("cities/barcelona.png")
                ),
                new TrackOption(
                        RaceSetup.Track.LAS_VEGAS,
                        "Las Vegas",
                        loadImage("cities/las_vegas.png")
                )
        };

        // TODO: in the future - change it to the pics of generated tracks
        trackPlaceholder = skin.newDrawable(
                "white",
                Color.valueOf("555B63")
        );

        Table trackMap = new Table();

        // Navigation buttons
        ImageButton leftButton = new ImageButton(
                loadImage("ui/btn_arrow_left.png")
        );

        ImageButton rightButton = new ImageButton(
                loadImage("ui/btn_arrow_right.png")
        );

        leftButton.getImageCell().size(48);
        rightButton.getImageCell().size(48);

        // Preview image
        previewImage = new Image(
                trackOptions[0].cityImage(),
                Scaling.fit
        );

        // City name
        cityNameLabel = new Label("", skin);
        cityNameLabel.setFontScale(1.6f);
        cityNameLabel.setAlignment(Align.center);

        // Preview hint
        previewHintLabel = new Label("", skin, "muted");
        previewHintLabel.setAlignment(Align.center);

        // Navigation events
        leftButton.addListener(new ChangeListener() {
            @Override
            public void changed(ChangeEvent event, Actor actor) {
                selectTrack(-1);
            }
        });

        rightButton.addListener(new ChangeListener() {
            @Override
            public void changed(ChangeEvent event, Actor actor) {
                selectTrack(1);
            }
        });

        // Toggle city/track preview
        previewImage.addListener(new ClickListener() {
            @Override
            public void clicked(
                    InputEvent event, float x, float y) {

                showTrackPreview = !showTrackPreview;
                updateTrackPreview();
            }
        });

        // Layout
        trackMap.add(leftButton)
                .size(48)
                .padRight(25);

        trackMap.add(previewImage)
                .size(240, 240);

        trackMap.add(rightButton)
                .size(48)
                .padLeft(25);

        trackMap.row();

        trackMap.add(cityNameLabel)
                .colspan(3)
                .growX()
                .padTop(12)
                .row();

        trackMap.add(previewHintLabel)
                .colspan(3)
                .growX()
                .padTop(5);

        updateTrackPreview();

        return trackMap;
    }


    private void selectTrack(int direction) {

        selectedTrackIndex = Math.floorMod( // TODO: change this method for better understanding
                selectedTrackIndex + direction,
                trackOptions.length
        );

        showTrackPreview = false;

        updateTrackPreview();
    }


    private void updateTrackPreview() {

        TrackOption selected = trackOptions[selectedTrackIndex];

        Drawable drawable = showTrackPreview
                ? trackPlaceholder
                : selected.cityImage();

        previewImage.setDrawable(drawable);

        cityNameLabel.setText(selected.cityName());

        previewHintLabel.setText(
                showTrackPreview
                        ? "Click to show city"
                        : "Click to show track"
        );
    }


    private Actor createTrackSetup() {

        Table trackSetup = new Table();

        Label description = new Label(
                "Number of cars:", skin
        );

        // The minimal and maximal amount of cars on slider can be changed here
        Slider carSlider = new Slider(
                0, SetupConstants.MAX_CAR_NUMBER, 1, false, skin
        );

        // predefined number of cars
        carSlider.setValue(carCount);

        carCountLabel = new Label(
                String.valueOf(carCount), skin
        );

        carCountLabel.setAlignment(Align.center);

        carSlider.addListener(new ChangeListener() {
            @Override
            public void changed(ChangeEvent event, Actor actor) {

                carCount = (int) carSlider.getValue();

                carCountLabel.setText(
                        String.valueOf(carCount)
                );

                if (startButton != null) {
                    startButton.setDisabled(carCount == 0);
                }
            }
        });

        trackSetup.add(description).padRight(15);
        trackSetup.add(new Label("0", skin)).padRight(10);

        trackSetup.add(carSlider)
                .growX()
                .height(30);

        trackSetup.add(new Label(Integer.toString(SetupConstants.MAX_CAR_NUMBER), skin)).padLeft(10);

        trackSetup.add(carCountLabel)
                .width(40)
                .padLeft(15);

        return trackSetup;
    }


    private Actor createStartButton() {

        startButton = new TextButton("START", skin, "primary");

        startButton.getLabel().setFontScale(1.5f);
        startButton.setDisabled(carCount == 0);

        startButton.addListener(new ChangeListener() {
            @Override
            public void changed(ChangeEvent event, Actor actor) {

                if (carCount == 0) {
                    return;
                }

                RaceSetup setup = new RaceSetup(
                        trackOptions[selectedTrackIndex].track(),
                        carCount
                );

                app.startRace(setup);
            }
        });

        return startButton;
    }


    private Drawable loadImage(String path) {
        Texture texture = new Texture(Gdx.files.classpath(path));

        texture.setFilter(
                Texture.TextureFilter.Nearest,
                Texture.TextureFilter.Nearest
        );

        skin.add(path, texture);

        return skin.getDrawable(path);
    }


    @Override
    public void show() {
        Gdx.input.setInputProcessor(stage);
    }

    @Override
    public void render(float delta) {
        ScreenUtils.clear(ApplicationConstants.BACKGROUND_RED,
                ApplicationConstants.BACKGROUND_GREEN,
                ApplicationConstants.BACKGROUND_BLUE,
                ApplicationConstants.BACKGROUND_ALPHA);

        stage.act(delta);
        stage.draw();
    }

    @Override
    public void resize(int width, int height) {
        stage.getViewport().update(width, height, true);
    }

    @Override
    public void hide() {
        if (Gdx.input.getInputProcessor() == stage) {
            Gdx.input.setInputProcessor(null);
        }
    }

    @Override
    public void dispose() {
        stage.dispose();
        skin.dispose();
    }


}
