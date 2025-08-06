package com.basic.floatbasic;

import org.andengine.engine.camera.Camera;
import org.andengine.engine.handler.IUpdateHandler;
import org.andengine.engine.handler.physics.PhysicsHandler;
import org.andengine.engine.options.EngineOptions;
import org.andengine.engine.options.ScreenOrientation;
import org.andengine.engine.options.resolutionpolicy.RatioResolutionPolicy;
import org.andengine.entity.Entity;
import org.andengine.entity.primitive.Rectangle;
import org.andengine.entity.scene.Scene;
import org.andengine.entity.scene.background.Background;
import org.andengine.entity.sprite.Sprite;
import org.andengine.entity.text.Text;
import org.andengine.entity.text.TextOptions;
import org.andengine.entity.util.FPSLogger;
import org.andengine.extension.physics.box2d.PhysicsConnector;
import org.andengine.extension.physics.box2d.PhysicsFactory;
import org.andengine.extension.physics.box2d.PhysicsWorld;
import org.andengine.extension.physics.box2d.util.Vector2Pool;
import org.andengine.input.sensor.acceleration.AccelerationData;
import org.andengine.input.sensor.acceleration.IAccelerationListener;
import org.andengine.opengl.font.Font;
import org.andengine.opengl.font.FontFactory;
import org.andengine.opengl.texture.TextureOptions;
import org.andengine.opengl.texture.atlas.bitmap.BitmapTextureAtlas;
import org.andengine.opengl.texture.atlas.bitmap.BitmapTextureAtlasTextureRegionFactory;
import org.andengine.opengl.texture.region.ITextureRegion;
import org.andengine.opengl.texture.region.TextureRegion;
import org.andengine.opengl.vbo.VertexBufferObjectManager;
import org.andengine.ui.activity.SimpleBaseGameActivity;
import org.andengine.util.HorizontalAlign;
import org.andengine.util.debug.Debug;
import org.andengine.util.math.MathUtils;

import android.graphics.Color;
import android.hardware.SensorManager;

import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.Body;
import com.badlogic.gdx.physics.box2d.BodyDef.BodyType;
import com.badlogic.gdx.physics.box2d.FixtureDef;

public class Level_4_Stage_8 extends SimpleBaseGameActivity implements IAccelerationListener {
	// ===========================================================
	// Constants
	// ===========================================================

	private static final int CAMERA_WIDTH = 320;
	private static final int CAMERA_HEIGHT = 480;

	private static final FixtureDef FIXTURE_DEF = PhysicsFactory.createFixtureDef(1, 0.5f, 0.5f);

	// ===========================================================
	// Fields
	// ===========================================================

	private Camera mCamera;

	private BitmapTextureAtlas mBitmapTextureAtlas;

	private TextureRegion mBoxTextureRegion;
	
	private Scene mScene;
	private Font mFont;

	private PhysicsWorld mPhysicsWorld;

	private Text mStageCompleteText;
	private Text mGameOverText;

	// ===========================================================
	// Constructors
	// ===========================================================

	// ===========================================================
	// Getter & Setter
	// ===========================================================

	// ===========================================================
	// Methods for/from SuperClass/Interfaces
	// ===========================================================

	@Override
	public EngineOptions onCreateEngineOptions() {
		this.mCamera = new Camera(0, 0, CAMERA_WIDTH, CAMERA_HEIGHT);

		final EngineOptions engineOptions = new EngineOptions(true, ScreenOrientation.PORTRAIT_FIXED, new RatioResolutionPolicy(CAMERA_WIDTH, CAMERA_HEIGHT), this.mCamera);

		return engineOptions;
	}
	
	@Override
	public void onCreateResources() {
		BitmapTextureAtlasTextureRegionFactory.setAssetBasePath("gfx/");

		this.mBitmapTextureAtlas = new BitmapTextureAtlas(this.getTextureManager(), 32, 32, TextureOptions.BILINEAR);
		
		this.mBoxTextureRegion = BitmapTextureAtlasTextureRegionFactory.createFromAsset(this.mBitmapTextureAtlas, this, "white_box.png", 0, 0);
		this.mBitmapTextureAtlas.load();

		FontFactory.setAssetBasePath("font/");
		this.mFont = FontFactory.createFromAsset(this.getFontManager(), this.getTextureManager(), 200, 200, TextureOptions.BILINEAR, this.getAssets(), "LCD.ttf", 32, true, Color.GREEN);
		this.mFont.load();
	}

	@Override
	public Scene onCreateScene() {
		this.mEngine.registerUpdateHandler(new FPSLogger());

		this.mScene = new Scene();
		this.mScene.setBackground(new Background(0, 0, 0));
		
		final Obstacle obstacle = new Obstacle(100, 104, this.mBoxTextureRegion, this.getVertexBufferObjectManager());
		final Obstacle2 obstacle2 = new Obstacle2(120, 224, this.mBoxTextureRegion, this.getVertexBufferObjectManager());
		final Obstacle3 obstacle3 = new Obstacle3(200, 324, this.mBoxTextureRegion, this.getVertexBufferObjectManager());

		this.mPhysicsWorld = new PhysicsWorld(new Vector2(0, SensorManager.GRAVITY_EARTH), false);

		final VertexBufferObjectManager vertexBufferObjectManager = this.getVertexBufferObjectManager();
		final Rectangle ground = new Rectangle(0, CAMERA_HEIGHT - 2, CAMERA_WIDTH, 2, vertexBufferObjectManager);
		final Rectangle roof = new Rectangle(0, 0, CAMERA_WIDTH, 2, vertexBufferObjectManager);
		final Rectangle left = new Rectangle(0, 0, 2, CAMERA_HEIGHT, vertexBufferObjectManager);
		final Rectangle right = new Rectangle(CAMERA_WIDTH - 2, 0, 2, CAMERA_HEIGHT, vertexBufferObjectManager);

		final FixtureDef wallFixtureDef = PhysicsFactory.createFixtureDef(0, 0.5f, 0.5f);
		PhysicsFactory.createBoxBody(this.mPhysicsWorld, ground, BodyType.StaticBody, wallFixtureDef);
		PhysicsFactory.createBoxBody(this.mPhysicsWorld, roof, BodyType.StaticBody, wallFixtureDef);
		PhysicsFactory.createBoxBody(this.mPhysicsWorld, left, BodyType.StaticBody, wallFixtureDef);
		PhysicsFactory.createBoxBody(this.mPhysicsWorld, right, BodyType.StaticBody, wallFixtureDef);
		
		this.mScene.attachChild(ground);
		this.mScene.attachChild(roof);
		this.mScene.attachChild(left);
		this.mScene.attachChild(right);
		this.mScene.attachChild(obstacle);
		this.mScene.attachChild(obstacle2);
		this.mScene.attachChild(obstacle3);

		this.mScene.registerUpdateHandler(this.mPhysicsWorld);		
		this.mEngine.registerUpdateHandler(new FPSLogger());

		/* Create A spinning rectangle and a line. */
		final Rectangle RectangleFinish = new Rectangle(130, 460, 60, 20, this.getVertexBufferObjectManager());
		this.mScene.attachChild(RectangleFinish);
		
		final Sprite box = new Sprite(40, 20, this.mBoxTextureRegion, this.getVertexBufferObjectManager());
		final PhysicsHandler physicsHandler = new PhysicsHandler(box);
		box.registerUpdateHandler(physicsHandler);
		this.mScene.attachChild(box);
		
		final Body body;
		body = PhysicsFactory.createBoxBody(this.mPhysicsWorld, box, BodyType.DynamicBody, FIXTURE_DEF);
		
		this.mPhysicsWorld.registerPhysicsConnector(new PhysicsConnector(box, body, true, true));

		/* The actual collision-checking. */
		this.mScene.registerUpdateHandler(new IUpdateHandler() {
			@Override
			public void reset() { }

			@Override
			public void onUpdate(final float pSecondsElapsed) {
				if(RectangleFinish.collidesWith(box)) {
					onStageComplete();
				} else {
					RectangleFinish.setColor(0, 1, 0);
				}				
				
				if(obstacle.collidesWith(box)) {
					onGameOver();
				} else {
					obstacle.setColor(1, 0, 0);
				}	
				
				if(obstacle2.collidesWith(box)) {
					onGameOver();
				} else {
					obstacle2.setColor(1, 0, 0);
				}

				if(obstacle3.collidesWith(box)) {
					onGameOver();
				} else {
					obstacle3.setColor(1, 0, 0);
				}

				if(!mCamera.isRectangularShapeVisible(box)) {
					RectangleFinish.setColor(1, 0, 1);
				}
			}
		});
		this.mStageCompleteText = new Text(100, 200, this.mFont, "Stage\nComplete", new TextOptions(HorizontalAlign.CENTER), this.getVertexBufferObjectManager());
		this.mStageCompleteText.setPosition(10, 230);

		this.mGameOverText = new Text(100, 200, this.mFont, "Game\nOver", new TextOptions(HorizontalAlign.CENTER), this.getVertexBufferObjectManager());
		this.mGameOverText.setPosition(10, 230);

		return this.mScene;
	}

	@Override
	public void onAccelerationAccuracyChanged(final AccelerationData pAccelerationData) {

	}

	@Override
	public void onAccelerationChanged(final AccelerationData pAccelerationData) {
		final Vector2 gravity = Vector2Pool.obtain(pAccelerationData.getX(), pAccelerationData.getY());
		this.mPhysicsWorld.setGravity(gravity);
		Vector2Pool.recycle(gravity);
	}

	@Override
	public void onResumeGame() {
		super.onResumeGame();

		this.enableAccelerationSensor(this);
	}

	@Override
	public void onPauseGame() {
		super.onPauseGame();

		this.disableAccelerationSensor();
	}

	@Override
	public void onStageComplete() {
		super.onStageComplete();

		this.disableAccelerationSensor();
		this.mScene.attachChild(this.mStageCompleteText);
	}

	@Override
	public void onGameOver() {
		super.onGameOver();

		this.disableAccelerationSensor();
		this.mScene.attachChild(this.mGameOverText);
	}

	// ===========================================================
	// Methods
	// ===========================================================

	// ===========================================================
	// Inner and Anonymous Classes
	// ===========================================================
	
	private static class Obstacle extends Sprite {
		private final PhysicsHandler mPhysicsHandler;

		public Obstacle(final float pX, final float pY, final TextureRegion pTextureRegion, final VertexBufferObjectManager pVertexBufferObjectManager) {
			super(pX, pY, pTextureRegion, pVertexBufferObjectManager);
			this.mPhysicsHandler = new PhysicsHandler(this);
			this.registerUpdateHandler(this.mPhysicsHandler);
			this.mPhysicsHandler.setVelocity(50, 50);
		}

		@Override
		protected void onManagedUpdate(final float pSecondsElapsed) {
			if(this.mX < 0) {
				this.mPhysicsHandler.setVelocityX(50);
			} else if(this.mX > 288) {
				this.mPhysicsHandler.setVelocityX(-50);
			}
	    		
			if(this.mY < 0) {
				this.mPhysicsHandler.setVelocityY(50);
			} else if(this.mY > 400) {
				this.mPhysicsHandler.setVelocityY(-50);
			}
			super.onManagedUpdate(pSecondsElapsed);
		}
	}
	
	private static class Obstacle2 extends Sprite {
		private final PhysicsHandler mPhysicsHandler;

		public Obstacle2(final float pX, final float pY, final TextureRegion pTextureRegion, final VertexBufferObjectManager pVertexBufferObjectManager) {
			super(pX, pY, pTextureRegion, pVertexBufferObjectManager);
			this.mPhysicsHandler = new PhysicsHandler(this);
			this.registerUpdateHandler(this.mPhysicsHandler);
			this.mPhysicsHandler.setVelocity(100, 100);
		}

		@Override
		protected void onManagedUpdate(final float pSecondsElapsed) {
			if(this.mX < 0) {
				this.mPhysicsHandler.setVelocityX(100);
			} else if(this.mX > 288) {
				this.mPhysicsHandler.setVelocityX(-100);
			}

			if(this.mY < 0) {
				this.mPhysicsHandler.setVelocityY(100);
			} else if(this.mY > 400) {
				this.mPhysicsHandler.setVelocityY(-100);
			}
			super.onManagedUpdate(pSecondsElapsed);
		}
	}

	private static class Obstacle3 extends Sprite {
		private final PhysicsHandler mPhysicsHandler;

		public Obstacle3(final float pX, final float pY, final TextureRegion pTextureRegion, final VertexBufferObjectManager pVertexBufferObjectManager) {
			super(pX, pY, pTextureRegion, pVertexBufferObjectManager);
			this.mPhysicsHandler = new PhysicsHandler(this);
			this.registerUpdateHandler(this.mPhysicsHandler);
			this.mPhysicsHandler.setVelocity(50, 50);
		}

		@Override
		protected void onManagedUpdate(final float pSecondsElapsed) {
			if(this.mX < 0) {
				this.mPhysicsHandler.setVelocityX(50);
			} else if(this.mX > 288) {
				this.mPhysicsHandler.setVelocityX(-50);
			}

			if(this.mY < 0) {
				this.mPhysicsHandler.setVelocityY(50);
			} else if(this.mY > 400) {
				this.mPhysicsHandler.setVelocityY(-50);
			}
			super.onManagedUpdate(pSecondsElapsed);
		}
	}
}
