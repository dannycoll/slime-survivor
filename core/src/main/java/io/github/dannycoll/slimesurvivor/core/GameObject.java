package io.github.dannycoll.slimesurvivor.core;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Batch;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.math.Vector2;

public abstract class GameObject {

  protected final Rectangle rect;
  protected Texture texture;

  public GameObject(Rectangle rect, Texture texture) {
    this.rect = rect;
    this.texture = texture;
  }

  public GameObject(float x, float y, float width, float height, Texture texture) {
    this(new Rectangle(x, y, width, height), texture);
  }

  public GameObject(float x, float y, float width, float height) {
    this(x, y, width, height, null);
  }

  public boolean overlaps(GameObject other) {
    return rect.overlaps(other.rect);
  }

  public void draw(Batch batch) {
    if (texture == null) {
      return;
    }
    // ShapeRenderer shapeRenderer = new ShapeRenderer();
    // shapeRenderer.setProjectionMatrix(batch.getProjectionMatrix());
    // shapeRenderer.begin(ShapeRenderer.ShapeType.Line);
    // shapeRenderer.setColor(Color.RED);
    // shapeRenderer.rect(rect.x, rect.y, rect.width, rect.height);
    // shapeRenderer.end();
    batch.draw(texture, rect.x, rect.y, rect.width, rect.height);
  }

  public Vector2 getCenter(Vector2 out) {
    out.set(rect.x + rect.width / 2, rect.y + rect.height / 2);
    return out;
  }

  public Vector2 getCenter() {
    return getCenter(new Vector2());
  }

  public abstract void update(float deltaTime);

}
