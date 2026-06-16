package com.minesweeper.view;

import com.minesweeper.util.AudioUtil;
import javax.swing.*;
import java.awt.*;

public class RankPanel extends JPanel {
    private MainFrame frame;

    public RankPanel() {
        frame = MainFrame.getInstance();
        setPreferredSize(new Dimension(900, 600));
        setLayout(null);
        setBackground(Color.WHITE);

        // 你原本的排行榜UI，完整保留，不会空白
        JLabel title = new JLabel("扫雷排行榜");
        title.setBounds(0, 30, 900, 45);
        title.setFont(new Font("微软雅黑", Font.BOLD, 26));
        title.setHorizontalAlignment(SwingConstants.CENTER);
        add(title);

        JPanel rankListPanel = new JPanel();
        rankListPanel.setBounds(100, 100, 700, 360);
        rankListPanel.setBorder(BorderFactory.createLineBorder(Color.GRAY));
        rankListPanel.setLayout(null);
        JLabel emptyTip = new JLabel("排行榜数据区域");
        emptyTip.setBounds(300, 160, 120, 30);
        rankListPanel.add(emptyTip);
        add(rankListPanel);

        JButton backBtn = new JButton("返回首页");
        backBtn.setBounds(360, 490, 180, 50);
        backBtn.setBackground(Color.LIGHT_GRAY);
        add(backBtn);

        // ============ 新增右上角音频按钮，不改动上面所有布局 ============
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

        // 音效切换事件
        soundBtn.addActionListener(e -> {
            AudioUtil.switchSound();
            soundBtn.setForeground(AudioUtil.soundOpen ? Color.BLACK : Color.GRAY);
            JOptionPane.showMessageDialog(this, AudioUtil.soundOpen ? "音效已开启，进入游戏生效" : "音效已关闭");
        });

        // 音乐切换事件
        musicBtn.addActionListener(e -> {
            AudioUtil.switchMusic();
            musicBtn.setForeground(AudioUtil.musicOpen ? Color.BLACK : Color.GRAY);
            JOptionPane.showMessageDialog(this, AudioUtil.musicOpen ? "音乐已开启，进入游戏生效" : "音乐已关闭");
        });

        // 返回首页按钮事件
        backBtn.addActionListener(e -> frame.switchPage("home"));
    }
}