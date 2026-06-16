package com.minesweeper.util;

import javax.sound.sampled.*;
import java.io.File;

public class AudioUtil {
    private static Clip bgmClip;
    // 全局独立开关
    public static boolean musicOpen = true;
    public static boolean soundOpen = true;

    // ========== 背景音乐 ==========
    // 加载并循环播放BGM
    public static void playBGM(String path) {
        try {
            // 避免重复加载
            if (bgmClip != null && bgmClip.isOpen()) {
                bgmClip.close();
            }
            File audioFile = new File(path);
            AudioInputStream ais = AudioSystem.getAudioInputStream(audioFile);
            AudioFormat format = ais.getFormat();
            DataLine.Info info = new DataLine.Info(Clip.class, format);
            bgmClip = (Clip) AudioSystem.getLine(info);
            bgmClip.open(ais);
            bgmClip.loop(Clip.LOOP_CONTINUOUSLY);
            if (musicOpen) bgmClip.start();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // 暂停BGM（保留播放位置，后续可恢复）
    public static void pauseBGM() {
        if (bgmClip != null && bgmClip.isRunning()) {
            bgmClip.stop();
        }
    }

    // 从暂停位置恢复播放BGM
    public static void resumeBGM() {
        if (bgmClip != null && musicOpen && !bgmClip.isRunning()) {
            bgmClip.start();
        }
    }

    // 切换音乐开关
    public static void switchMusic() {
        musicOpen = !musicOpen;
        if (bgmClip == null) return;
        if (musicOpen) bgmClip.start();
        else bgmClip.stop();
    }

    // 完全停止BGM（下次播放需重新加载）
    public static void stopBGM() {
        if (bgmClip != null) {
            bgmClip.stop();
            bgmClip.close();
            bgmClip = null;
        }
    }

    // ========== 短音效 ==========
    public static void playSound(String path) {
        if (!soundOpen) return;
        try {
            File audioFile = new File(path);
            AudioInputStream ais = AudioSystem.getAudioInputStream(audioFile);
            AudioFormat format = ais.getFormat();
            DataLine.Info info = new DataLine.Info(Clip.class, format);
            Clip soundClip = (Clip) AudioSystem.getLine(info);
            soundClip.open(ais);
            soundClip.start();
            // 播放结束自动释放资源
            soundClip.addLineListener(e -> {
                if (e.getType() == LineEvent.Type.STOP) {
                    soundClip.close();
                }
            });
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // 切换音效开关
    public static void switchSound() {
        soundOpen = !soundOpen;
    }
}