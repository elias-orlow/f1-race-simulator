package de.f1simulation.view.ui;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Pixmap;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.Skin;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.scenes.scene2d.utils.Drawable;

/**
 * UI-Styles Class.
 * Defines the appearance of UI components.
 */
public class MenuSkin {

    // static factory method
    public static Skin create() {
        // the skin works like a registry of named and typed graphical resources.
        Skin skin = new Skin();

        // TODO: add new custom font
        BitmapFont font = new BitmapFont();
        skin.add("font", font);

        Pixmap pixmap = new Pixmap(
            1, 1, Pixmap.Format.RGBA8888
        );

        pixmap.setColor(Color.WHITE);
        pixmap.fill();

        skin.add("white", new Texture(pixmap));
        pixmap.dispose();

        skin.add("card",
                skin.newDrawable("white", Color.valueOf("1C2733")),
                Drawable.class);

        skin.add("accent",
                skin.newDrawable("white", Color.valueOf("CE3B43")),
                Drawable.class);

        // Labels
        skin.add("default", new Label.LabelStyle(
                font, Color.valueOf("F0F3F6")
        ));

        skin.add("muted", new Label.LabelStyle(
                font, Color.valueOf("B4BECA")
        ));

        // Buttons
        TextButton.TextButtonStyle buttonStyle =
                new TextButton.TextButtonStyle();

        buttonStyle.font = font;
        buttonStyle.fontColor = Color.WHITE;

        buttonStyle.up = skin.newDrawable(
                "white", Color.valueOf("344354")
        );

        buttonStyle.over = skin.newDrawable(
                "white", Color.valueOf("46596D")
        );

        buttonStyle.down = skin.newDrawable(
                "white", Color.valueOf("263442")
        );

        skin.add("default", buttonStyle);

        return skin;
    }

}
