package io.github.dannycoll.slimesurvivor.assets;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Batch;
import com.badlogic.gdx.utils.viewport.Viewport;

import io.github.dannycoll.slimesurvivor.screens.GameScreen;

public class RepeatedTexture extends Texture {

  public RepeatedTexture(String texturePath) {
    super(Gdx.files.internal(texturePath));
    this.setWrap(Texture.TextureWrap.Repeat, Texture.TextureWrap.Repeat);
  }

  // TODO: decouple from GameScreen
  public void draw(Batch batch, Viewport viewport) {
    float u = viewport.getWorldWidth() / GameScreen.WORLD_WIDTH;
    float v = viewport.getWorldHeight() / GameScreen.WORLD_HEIGHT;
    batch.draw(this, 0, 0, viewport.getWorldWidth(), viewport.getWorldHeight(), 0, 0, u, v);
  }
}
