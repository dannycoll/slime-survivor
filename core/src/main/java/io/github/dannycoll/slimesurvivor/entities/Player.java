package io.github.dannycoll.slimesurvivor.entities;

import com.badlogic.gdx.utils.Array;
import com.badlogic.gdx.utils.viewport.Viewport;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Animation;
import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Vector2;

import io.github.dannycoll.slimesurvivor.core.GameObject;

public class Player extends GameObject {
  private static final float SCALE = 1 / 32f;
  private static final float SPEED = 2f;
  private static final float ATTACK_COOLDOWN = 1.5f;
  private static final int LIFE = 5;

  private final Viewport viewport;
  private int life = LIFE;
  private final Vector2 moveDirection = new Vector2();
  private final Vector2 attackDirection = new Vector2(1, 0);

  private float attackTimer;
  private final Animation<Texture> attackAnimation;
  private Array<Attack> attacks;

  public Player(float x, float y, Viewport viewport, Texture texture, Animation<Texture> attackAnimation) {
    super(x, y, texture.getWidth() * SCALE, texture.getHeight() * SCALE, texture);
    this.viewport = viewport;
    this.attackAnimation = attackAnimation;
    this.attacks = new Array<>();
  }

  public void reset(float x, float y) {
    rect.setPosition(x, y);
    life = LIFE;
    attacks.clear();
    attackTimer = 0f;
  }

  @Override
  public void update(float deltaTime) {
    var iterator = attacks.iterator();
    while (iterator.hasNext()) {
      var attack = iterator.next();
      attack.update(deltaTime);
      if (attack.isFinished()) {
        iterator.remove();
      }
    }
    if (canAttack(deltaTime)) {
      attacks.add(new Attack(getCenter(), attackDirection, attackAnimation));
    }
    move(deltaTime);
  }

  public boolean canAttack(float deltaTime) {
    attackTimer -= deltaTime;
    if (attackTimer <= 0f) {
      attackTimer = ATTACK_COOLDOWN;
      return true;
    }
    return false;
  }

  public void changeDirection(Vector2 newDirection) {
    moveDirection.set(newDirection).nor();
    if (!newDirection.isZero()) {
      attackDirection.set(newDirection).nor();
    }
  }

  public boolean isAlive() {
    return life > 0;
  }

  public boolean isDead() {
    return !isAlive();
  }

  public void damage(float amount) {
    life -= amount;
    if (life <= 0) {
      life = 0;
    }
  }

  private void move(float deltaTime) {
    if (moveDirection.isZero())
      return;

    float newX = rect.getX() + moveDirection.x * SPEED * deltaTime;
    float newY = rect.getY() + moveDirection.y * SPEED * deltaTime;

    newX = MathUtils.clamp(newX, 0, viewport.getWorldWidth() - rect.getWidth());
    newY = MathUtils.clamp(newY, 0, viewport.getWorldHeight() - rect.getHeight());

    rect.setPosition(newX, newY);
  }

  public String getLife() {
    return String.valueOf(life);
  }

  public Array<Attack> getAttacks() {
    return attacks;
  }
}
