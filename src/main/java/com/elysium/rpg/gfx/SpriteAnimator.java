package com.elysium.rpg.gfx;

import javafx.animation.Animation;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.util.Duration;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Memutar sprite per-frame dengan mengganti ImageView.setImage().
 *
 * <p>Frame 0 langsung dipakai saat play(). Callback frame dipanggil di JavaFX
 * Application Thread, jadi aman untuk memanggil logika battle di sana.</p>
 */
public final class SpriteAnimator {
    private final List<Image> frames;
    private final double fps;
    private final boolean loop;
    private final Map<Integer, Runnable> frameCallbacks = new HashMap<>();

    private Timeline timeline;
    private ImageView target;
    private int index;
    private Runnable finishedCallback;

    public SpriteAnimator(List<Image> frames, double fps, boolean loop) {
        if (frames == null || frames.isEmpty()) {
            throw new IllegalArgumentException("frames tidak boleh kosong");
        }
        this.frames = List.copyOf(frames);
        this.fps = Math.max(1, fps);
        this.loop = loop;
    }

    public void setFrameCallback(int frameIndex, Runnable callback) {
        if (callback != null) {
            frameCallbacks.put(frameIndex, callback);
        }
    }

    public void setOnFinished(Runnable callback) {
        this.finishedCallback = callback;
    }

    public void play(ImageView view) {
        stop();
        this.target = view;
        view.setSmooth(false);
        view.setPreserveRatio(true);
        this.index = 0;
        applyFrame(0);

        if (frames.size() == 1) {
            notifyFinished();
            return;
        }

        timeline = new Timeline(new KeyFrame(Duration.millis(1000.0 / fps), event -> advance()));
        timeline.setCycleCount(loop ? Animation.INDEFINITE : frames.size() - 1);
        if (!loop) {
            timeline.setOnFinished(event -> notifyFinished());
        }
        timeline.play();
    }

    public void stop() {
        if (timeline != null) {
            timeline.stop();
            timeline = null;
        }
        target = null;
    }

    private void advance() {
        if (target == null) {
            return;
        }
        index = (index + 1) % frames.size();
        applyFrame(index);
    }

    private void applyFrame(int frameIndex) {
        if (target != null && frameIndex < frames.size()) {
            target.setImage(frames.get(frameIndex));
        }
        Runnable callback = frameCallbacks.get(frameIndex);
        if (callback != null) {
            callback.run();
        }
    }

    private void notifyFinished() {
        timeline = null;
        Runnable callback = finishedCallback;
        if (callback != null) {
            callback.run();
        }
    }
}
