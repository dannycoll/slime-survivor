package io.github.dannycoll.slimesurvivor.entities;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.utils.viewport.Viewport;

import io.github.dannycoll.slimesurvivor.core.GameObject;

public class Enemy extends GameObject {
  private static final float SCALE = 1 / 32f;
  private static final int SPEED = 1;

  private final Player player;
  private final Vector2 moveDirection = new Vector2();

  public Enemy(float x, float y, Texture texture, Player player) {
    super(x, y, texture.getWidth() * SCALE, texture.getHeight() * SCALE, texture);
    this.player = player;
  }

  @Override
  public void update(float deltaTime) {
    // follow the player
    // TODO: Implement enemy AI to follow the player
    Vector2 direction = player.getCenter(moveDirection).sub(getCenter()).nor().scl(SPEED * deltaTime);
    rect.setPosition(rect.x + direction.x, rect.y + direction.y);

  }

  public static Enemy spawn(Viewport viewport, Texture texture, Player player) {
    int edge = MathUtils.random(3);
    float x, y;
    switch (edge) {
      case 0: // top
        x = MathUtils.random(0, viewport.getWorldWidth() - texture.getWidth() * SCALE);
        y = viewport.getWorldHeight();
        break;
      case 1: // right
        x = viewport.getWorldWidth();
        y = MathUtils.random(0, viewport.getWorldHeight() - texture.getHeight() * SCALE);
        break;
      case 2: // bottom
        x = MathUtils.random(0, viewport.getWorldWidth() - texture.getWidth() * SCALE);
        y = -texture.getHeight() * SCALE;
        break;
      case 3: // left
      default:
        x = -texture.getWidth() * SCALE;
        y = MathUtils.random(0, viewport.getWorldHeight() - texture.getHeight() * SCALE);
        break;
    }
    return new Enemy(x, y, texture, player);
  }

}
