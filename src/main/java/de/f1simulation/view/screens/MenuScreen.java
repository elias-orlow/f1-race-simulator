package de.f1simulation.view.screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.ScreenAdapter;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.Skin;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.scenes.scene2d.utils.ChangeListener;
import com.badlogic.gdx.utils.Align;
import com.badlogic.gdx.utils.ScreenUtils;
import com.badlogic.gdx.utils.viewport.ScreenViewport;
import de.f1simulation.config.ApplicationConstants;
import de.f1simulation.controller.RaceSimulatorApp;
import de.f1simulation.view.ui.MenuSkin;

/**
 * Displays the main menu.
 */
public class MenuScreen extends ScreenAdapter {

    private final RaceSimulatorApp app;

    private final Stage stage;
    private final Skin skin;

    public MenuScreen(RaceSimulatorApp app) {
        this.app = app;

        // a stage manages a hierarchy of actors
        stage = new Stage(new ScreenViewport());
        skin = MenuSkin.create();

        buildMenu();
    }

    private void buildMenu() {
        Table root = new Table();
        root.setFillParent(true);
        root.setDebug(false);

        stage.addActor(root);

        root.add(createHeader())
                .width(ApplicationConstants.STANDARD_ACTOR_WIDTH)
                .padBottom(20)
                .row();

        root.add(createRaceCard())
                .width(ApplicationConstants.STANDARD_ACTOR_WIDTH)
                .padBottom(15)
                .row();

        root.add(createExitCard())
                .width(ApplicationConstants.STANDARD_ACTOR_WIDTH);
    }

    private Table createHeader() {
        Table header = new Table();

        Label logo = new Label("F1", skin);
        logo.setAlignment(Align.center);
        logo.setFontScale(1.5f);
        logo.setStyle(new Label.LabelStyle(logo.getStyle()));
        logo.getStyle().background = skin.getDrawable("accent");

        Label title = new Label("RACE SIMULATOR", skin);
        title.setFontScale(1.8f);

        header.add(logo).size(50, 45).padRight(15);
        header.add(title).expandX().left();

        return header;
    }

    private Table createRaceCard() {
        Table card = new Table();

        card.setBackground(skin.getDrawable("card"));
        card.pad(20);

        Label title = new Label("New Race", skin);
        title.setFontScale(1.5f);

        Label description = new Label(
                "Fahrzeuge, Strecke und Rennbedingungen konfigurieren",
                skin, "muted"
        );

        description.setWrap(true);

        TextButton button = new TextButton(
                "Race configuration", skin
        );

        button.getLabel().setFontScale(1.2f);

        // Event handling
        button.addListener(event -> {
            if (event instanceof ChangeListener.ChangeEvent) {
                Gdx.app.postRunnable(app::showRaceConfiguration); // method reference
                return true;
            }
            return false;
        });

        card.add(title).left().padBottom(12).row();

        card.add(description)
                .growX()
                .left()
                .padBottom(20)
                .row();

        card.add(button).growX().height(45);

        return card;
    }

    private Table createExitCard() {
        Table card = new Table();

        card.setBackground(skin.getDrawable("card"));
        card.pad(20);

        Label description = new Label(
                "Anwendung beenden", skin, "muted"
        );

        TextButton button = new TextButton("Exit", skin);
        button.getLabel().setFontScale(1.2f);

        // Event handling
        button.addListener(event -> {
            if (event instanceof ChangeListener.ChangeEvent) {
                Gdx.app.exit();
                return true;
            }
            return false;
        });

        card.add(description).left().padBottom(15).row();
        card.add(button).growX().height(40);

        return card;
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
