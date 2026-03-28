package io.github.dannycoll.slimesurvivor.entities;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Animation;
import com.badlogic.gdx.graphics.g2d.Batch;
import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Vector2;

import io.github.dannycoll.slimesurvivor.core.GameObject;

public class Attack extends GameObject {
  /** World units; modestly larger than the player so sparse slash pixels stay visible. */
  private static final float SIZE = 1.35f;

  /** Elapsed time since spawn; animation and removal are driven from this. */
  private float elapsed;
  private final Animation<Texture> animation;

  private static float calculateSpawnLocation(float playerPos, float direction) {
    return playerPos - SIZE / 2 + direction * SIZE * 0.75f;
  }

  public Attack(Vector2 position, Vector2 direction, Animation<Texture> animation) {
    super(calculateSpawnLocation(position.x, direction.x), calculateSpawnLocation(position.y, direction.y), SIZE, SIZE);
    this.animation = animation;
  }

  @Override
  public void update(float deltaTime) {
    elapsed += deltaTime;
  }

  @Override
  public void draw(Batch batch) {
    float duration = animation.getAnimationDuration();
    float progress = duration > 0f ? MathUtils.clamp(elapsed / duration, 0f, 1f) : 1f;
    float stateTime = duration * progress;
    this.texture = animation.getKeyFrame(stateTime, false);
    super.draw(batch);
  }

  public boolean isFinished() {
    return elapsed >= animation.getAnimationDuration();
  }

}
