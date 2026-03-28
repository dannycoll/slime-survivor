package io.github.dannycoll.slimesurvivor.screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input.Keys;
import com.badlogic.gdx.ScreenAdapter;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.Batch;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.GlyphLayout;
import com.badlogic.gdx.utils.ScreenUtils;
import com.badlogic.gdx.utils.viewport.ScreenViewport;
import com.badlogic.gdx.utils.viewport.Viewport;

import io.github.dannycoll.slimesurvivor.GdxGame;

public class ControlsScreen extends ScreenAdapter {
  private final GdxGame game;
  private final Batch batch;
  private final BitmapFont font;
  private final Viewport viewport = new ScreenViewport();
  private final GlyphLayout layout = new GlyphLayout();

  public ControlsScreen(GdxGame game) {
    this.game = game;
    this.batch = game.getBatch();
    this.font = game.getFont();
  }

  @Override
  public void resize(int width, int height) {
    viewport.update(width, height, true);
  }

  @Override
  public void render(float delta) {
    if (Gdx.input.isKeyJustPressed(Keys.SPACE)) {
      game.setScreen(new GameScreen(game));
    }
    ScreenUtils.clear(Color.BLACK);

    viewport.update(Gdx.graphics.getWidth(), Gdx.graphics.getHeight(), true);
    viewport.apply();
    batch.setProjectionMatrix(viewport.getCamera().combined);
    batch.begin();

    layout.setText(font, "Controls");

    font.draw(batch, layout, 20, viewport.getWorldHeight() - 20);
    layout.setText(font, "WASD to move");
    font.draw(batch, layout, viewport.getWorldWidth() / 2 - layout.width / 2, viewport.getWorldHeight() - 60);

    layout.setText(font, "SPACE to start");
    font.draw(batch, layout, viewport.getWorldWidth() / 2 - layout.width / 2, viewport.getWorldHeight() - 100);
    batch.end();
  }
}
