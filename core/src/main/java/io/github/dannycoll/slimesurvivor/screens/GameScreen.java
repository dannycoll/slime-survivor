package io.github.dannycoll.slimesurvivor.screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.Texture.TextureFilter;
import com.badlogic.gdx.graphics.g2d.Animation;
import com.badlogic.gdx.graphics.g2d.Batch;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.GlyphLayout;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.utils.Array;
import com.badlogic.gdx.utils.ScreenUtils;
import com.badlogic.gdx.utils.viewport.ExtendViewport;
import com.badlogic.gdx.utils.viewport.ScreenViewport;
import com.badlogic.gdx.utils.viewport.Viewport;

import io.github.dannycoll.slimesurvivor.GdxGame;
import io.github.dannycoll.slimesurvivor.assets.RepeatedTexture;
import io.github.dannycoll.slimesurvivor.entities.Attack;
import io.github.dannycoll.slimesurvivor.entities.Enemy;
import io.github.dannycoll.slimesurvivor.entities.Player;

public class GameScreen implements Screen {
  private final RepeatedTexture backgroundTexture = new RepeatedTexture("bgd.png");
  private final Texture playerTexture = new Texture("player.png");
  private final Texture enemyTexture = new Texture("slime.png");
  private final Array<Texture> attackTextures = loadAttackTextures();
  private final Animation<Texture> attackAnimation = new Animation<>(1 / 12f, attackTextures);
  // TOOD: Move numbers to a config file
  public static final float WORLD_WIDTH = 16f;
  public static final float WORLD_HEIGHT = 9f;
  private final Viewport gameViewport = new ExtendViewport(WORLD_WIDTH, WORLD_HEIGHT);
  private final Viewport uiViewport = new ScreenViewport();

  private final Batch batch;
  private final BitmapFont font;
  private final GlyphLayout layout = new GlyphLayout();

  private final Player player = new Player(WORLD_WIDTH / 2, WORLD_HEIGHT / 2, gameViewport, playerTexture,
      attackAnimation);
  private final Vector2 inputMovement = new Vector2();

  private final Array<Enemy> enemies = new Array<>();

  private float spawnTimer = 0f;
  private int score = 0;
  private static final float SPAWN_INTERVAL = 2f;
  private static final int DAMAGE_PER_SECOND = 1;

  public GameScreen(GdxGame game) {
    this.batch = game.getBatch();
    this.font = new BitmapFont();
  }

  private Array<Texture> loadAttackTextures() {
    Array<Texture> textures = new Array<>();
    for (int i = 0; i <= 13; i++) {
      Texture t = new Texture(String.format("slash_%02d.png", i));
      t.setFilter(TextureFilter.Nearest, TextureFilter.Nearest);
      textures.add(t);
    }
    return textures;
  }

  @Override
  public void show() {
    resetGame();
  }

  private void processInput() {
    inputMovement.setZero();
    if (Gdx.input.isKeyPressed(Input.Keys.W)) {
      inputMovement.y += 1;
    }
    if (Gdx.input.isKeyPressed(Input.Keys.S)) {
      inputMovement.y -= 1;
    }
    if (Gdx.input.isKeyPressed(Input.Keys.A)) {
      inputMovement.x -= 1;
    }
    if (Gdx.input.isKeyPressed(Input.Keys.D)) {
      inputMovement.x += 1;
    }
    player.changeDirection(inputMovement);
  }

  private void updateEntities(float deltaTime) {
    player.update(deltaTime);
    enemies.forEach(enemy -> enemy.update(deltaTime));
  }

  private void processSpawn(float deltaTime) {
    spawnTimer += deltaTime;
    if (spawnTimer >= SPAWN_INTERVAL) {
      spawnTimer = 0f;
      enemies.add(Enemy.spawn(gameViewport, enemyTexture, player));
    }
  }

  private void checkCollisions(float deltaTime) {
    for (Attack attack : player.getAttacks()) {
      var iterator = enemies.iterator();
      while (iterator.hasNext()) {
        var enemy = iterator.next();
        if (attack.overlaps(enemy)) {
          iterator.remove();
          score++;
        }
      }
    }

    int numHits = 0;
    for (Enemy enemy : enemies) {
      if (enemy.overlaps(player)) {
        numHits++;
      }
    }
    player.damage(DAMAGE_PER_SECOND * numHits * deltaTime);
  }

  private void drawUI() {
    uiViewport.apply();
    batch.setProjectionMatrix(uiViewport.getCamera().combined);
    batch.begin();
    font.draw(batch, "Life: " + player.getLife(), 10, uiViewport.getWorldHeight() - 10);
    font.draw(batch, "Score: " + score, 10, uiViewport.getWorldHeight() - 30);
    if (player.isDead()) {
      String msg = "Game Over! Press R to Restart";
      layout.setText(font, msg);
      font.draw(batch, msg, (uiViewport.getWorldWidth() - layout.width) / 2, uiViewport.getWorldHeight() / 2);
    }
    batch.end();
  }

  private void draw() {
    ScreenUtils.clear(Color.BLACK);
    gameViewport.apply();
    batch.setProjectionMatrix(gameViewport.getCamera().combined);
    batch.begin();
    backgroundTexture.draw(batch, gameViewport);
    enemies.forEach(enemy -> enemy.draw(batch));
    player.draw(batch);
    player.getAttacks().forEach(attack -> attack.draw(batch));
    batch.end();

    drawUI();
  }

  @Override
  public void render(float deltaTime) {
    if (player.isAlive()) {
      processInput();
      updateEntities(deltaTime);
      processSpawn(deltaTime);
      checkCollisions(deltaTime);
    } else if (Gdx.input.isKeyJustPressed(Input.Keys.R)) {
      resetGame();
    }

    draw();

  }

  @Override
  public void resize(int width, int height) {
    gameViewport.update(width, height, true);
    uiViewport.update(width, height, true);
  }

  @Override
  public void pause() {

  }

  @Override
  public void resume() {

  }

  @Override
  public void hide() {

  }

  @Override
  public void dispose() {
    playerTexture.dispose();
    backgroundTexture.dispose();
    enemyTexture.dispose();
    attackTextures.forEach(Texture::dispose);
    font.dispose();
  }

  private void resetGame() {
    player.reset(WORLD_WIDTH / 2, WORLD_HEIGHT / 2);
    enemies.clear();
    score = 0;
  }

}
