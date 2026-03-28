package io.github.dannycoll.slimesurvivor;

import com.badlogic.gdx.Game;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.Batch;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.freetype.FreeTypeFontGenerator;

import io.github.dannycoll.slimesurvivor.screens.ControlsScreen;

/**
 * {@link com.badlogic.gdx.ApplicationListener} implementation shared by all
 * platforms.
 */
public class GdxGame extends Game {
    private Batch batch;
    private BitmapFont font;

    @Override
    public void create() {
        batch = new SpriteBatch();

        var generator = new FreeTypeFontGenerator(Gdx.files.internal("CherryCreamSoda-Regular.ttf"));
        var parameters = new FreeTypeFontGenerator.FreeTypeFontParameter();
        parameters.size = 24;
        parameters.color = Color.WHITE;
        font = generator.generateFont(parameters);
        generator.dispose();

        setScreen(new ControlsScreen(this));

    }

    @Override
    public void dispose() {
        super.dispose();
        if (batch != null)
            batch.dispose();
        if (font != null)
            font.dispose();
    }

    public Batch getBatch() {
        return batch;
    }

    public BitmapFont getFont() {
        return font;
    }
}
