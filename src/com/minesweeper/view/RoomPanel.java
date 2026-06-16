package com.minesweeper.view;

import com.minesweeper.util.AudioUtil;

import javax.swing.*;
import java.awt.*;

public class RoomPanel extends JPanel {
    public RoomPanel() {
        // 固定面板尺寸
        setPreferredSize(new Dimension(900, 600));
        setLayout(null);
        // 背景浅蓝色匹配原型
        setBackground(new Color(180, 210, 230));

        // 获取主窗口实例
        MainFrame frame = MainFrame.getInstance();

        // 左上角返回按钮
        JButton backBtn = new JButton("返回");
        backBtn.setBounds(30, 30, 70, 30);
        backBtn.setBorder(BorderFactory.createLineBorder(Color.BLUE));
        backBtn.setBackground(Color.WHITE);
        add(backBtn);

        // 左侧玩家1
        JPanel avatar1 = new JPanel();
        avatar1.setBounds(220, 220, 80, 80);
        avatar1.setBorder(BorderFactory.createLineBorder(Color.BLACK));
        add(avatar1);
        JLabel nick1 = new JLabel("玩家1");
        nick1.setBounds(235, 185, 60, 25);
        add(nick1);

        // 中间VS占位框
        JPanel vsBox = new JPanel();
        vsBox.setBounds(410, 220, 80, 80);
        vsBox.setBorder(BorderFactory.createLineBorder(Color.BLACK));
        add(vsBox);

        // 右侧玩家2
        JPanel avatar2 = new JPanel();
        avatar2.setBounds(600, 220, 80, 80);
        avatar2.setBorder(BorderFactory.createLineBorder(Color.BLACK));
        add(avatar2);
        JLabel nick2 = new JLabel("玩家2");
        nick2.setBounds(615, 185, 60, 25);
        add(nick2);

        // 底部开始游戏按钮
        JButton startBtn = new JButton("开始游戏");
        startBtn.setBounds(380, 380, 140, 50);
        startBtn.setBackground(new Color(160, 130, 220));
        startBtn.setForeground(Color.WHITE);
        startBtn.setBorderPainted(false);
        add(startBtn);

        // 页面跳转监听
        backBtn.addActionListener(e -> frame.switchPage("home"));
        startBtn.addActionListener(e -> frame.switchPage("game"));
        // ========== 新增右上角音频开关（不改动原有布局） ==========
        JButton soundBtn = new JButton("🔊");
        soundBtn.setBounds(760, 30, 30, 30);
        soundBtn.setBorder(BorderFactory.createLineBorder(Color.BLACK));
        soundBtn.setBackground(Color.WHITE);
        soundBtn.setForeground(AudioUtil.soundOpen ? Color.BLACK : Color.GRAY);
        add(soundBtn);

        JButton musicBtn = new JButton("🎵");
        musicBtn.setBounds(810, 30, 30, 30);
        musicBtn.setBorder(BorderFactory.createLineBorder(Color.BLACK));
        musicBtn.setBackground(Color.WHITE);
        musicBtn.setForeground(AudioUtil.musicOpen ? Color.BLACK : Color.GRAY);
        add(musicBtn);

        soundBtn.addActionListener(e -> {
            AudioUtil.switchSound();
            soundBtn.setForeground(AudioUtil.soundOpen ? Color.BLACK : Color.GRAY);
            JOptionPane.showMessageDialog(this, AudioUtil.soundOpen ? "音效已开启，进入游戏生效" : "音效已关闭");
        });

        musicBtn.addActionListener(e -> {
            AudioUtil.switchMusic();
            musicBtn.setForeground(AudioUtil.musicOpen ? Color.BLACK : Color.GRAY);
            JOptionPane.showMessageDialog(this, AudioUtil.musicOpen ? "音乐已开启，进入游戏生效" : "音乐已关闭");
        });
    }
}