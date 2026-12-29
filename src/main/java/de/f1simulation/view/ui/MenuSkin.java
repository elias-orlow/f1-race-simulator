package de.f1simulation.view.ui;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Pixmap;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.Skin;
import com.badlogic.gdx.scenes.scene2d.ui.Slider;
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

        // Slider style
        Slider.SliderStyle sliderStyle = new Slider.SliderStyle();

        sliderStyle.background = skin.newDrawable(
                "white",
                Color.valueOf("344354")
        );

        sliderStyle.background.setMinHeight(6);

        sliderStyle.knob = skin.newDrawable(
                "white",
                Color.WHITE
        );

        sliderStyle.knob.setMinWidth(18);
        sliderStyle.knob.setMinHeight(24);

        sliderStyle.knobBefore = skin.newDrawable(
                "white",
                Color.valueOf("CE3B43")
        );

        sliderStyle.knobBefore.setMinHeight(6);

        skin.add("default-horizontal", sliderStyle);


        TextButton.TextButtonStyle primaryButtonStyle =
                new TextButton.TextButtonStyle(buttonStyle);

        primaryButtonStyle.up = skin.newDrawable(
                "white", Color.valueOf("CE3B43")
        );

        primaryButtonStyle.over = skin.newDrawable(
                "white", Color.valueOf("E34F57")
        );

        primaryButtonStyle.down = skin.newDrawable(
                "white", Color.valueOf("A82B32")
        );

        primaryButtonStyle.disabled = skin.newDrawable(
                "white", Color.valueOf("344354")
        );

        primaryButtonStyle.disabledFontColor =
                Color.valueOf("8794A2");

        skin.add("primary", primaryButtonStyle);

        return skin;
    }

}
