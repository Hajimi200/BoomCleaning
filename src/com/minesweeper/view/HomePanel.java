package com.minesweeper.view;

import com.minesweeper.model.User;
import com.minesweeper.util.AudioUtil;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class HomePanel extends JPanel {
    private JPanel avatarBox;
    private JLabel nickLab;
    public static User loginUser;

    public HomePanel() {
        setPreferredSize(new Dimension(900, 600));
        setLayout(null);
        setBackground(Color.WHITE);
        MainFrame frame = MainFrame.getInstance();

        // 左侧头像+昵称
        avatarBox = new JPanel();
        avatarBox.setBounds(80, 220, 80, 80);
        avatarBox.setBorder(BorderFactory.createLineBorder(Color.BLACK));
        avatarBox.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        add(avatarBox);

        nickLab = new JLabel("游客");
        nickLab.setBounds(180, 250, 120, 25);
        add(nickLab);

        avatarBox.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                ModifyInfoDialog dialog = new ModifyInfoDialog(MainFrame.getInstance(), loginUser);
                // 修改后刷新首页昵称显示
                dialog.setUpdateCallback(() -> {
                    nickLab.setText(loginUser == null ? "游客" : loginUser.getNickname());
                });
                dialog.setVisible(true);
            }
        });

        // 中间功能按钮
        JButton singleBtn = new JButton("单人模式");
        singleBtn.setBounds(350, 150, 200, 60);
        singleBtn.setBackground(new Color(220, 190, 240));

        JButton doubleBtn = new JButton("双人模式");
        doubleBtn.setBounds(350, 230, 200, 60);
        doubleBtn.setBackground(new Color(230, 210, 240));

        JButton rankBtn = new JButton("排行榜");
        rankBtn.setBounds(350, 310, 200, 60);
        rankBtn.setBackground(new Color(200, 160, 220));

        JButton exitBtn = new JButton("退出");
        exitBtn.setBounds(350, 390, 200, 60);
        exitBtn.setBackground(new Color(200, 200, 200));

        add(singleBtn);
        add(doubleBtn);
        add(rankBtn);
        add(exitBtn);

        // 右上角两个开关按钮：音效、音乐
        JButton soundBtn = new JButton("🔊");
        soundBtn.setBounds(760, 30, 30, 30);
        soundBtn.setBorder(BorderFactory.createLineBorder(Color.BLACK));
        soundBtn.setBackground(Color.WHITE);
        add(soundBtn);

        JButton musicBtn = new JButton("🎵");
        musicBtn.setBounds(810, 30, 30, 30);
        musicBtn.setBorder(BorderFactory.createLineBorder(Color.BLACK));
        musicBtn.setBackground(Color.WHITE);
        add(musicBtn);

        // 初始化：根据全局开关状态设置图标明暗
        soundBtn.setForeground(AudioUtil.soundOpen ? Color.BLACK : Color.GRAY);
        musicBtn.setForeground(AudioUtil.musicOpen ? Color.BLACK : Color.GRAY);

        // 音效开关
        soundBtn.addActionListener(e -> {
            AudioUtil.switchSound();
            soundBtn.setForeground(AudioUtil.soundOpen ? Color.BLACK : Color.GRAY);
            String tip = AudioUtil.soundOpen ? "音效已开启，进入游戏生效" : "音效已关闭";
            JOptionPane.showMessageDialog(this, tip);
        });

        // 音乐开关
        musicBtn.addActionListener(e -> {
            AudioUtil.switchMusic();
            musicBtn.setForeground(AudioUtil.musicOpen ? Color.BLACK : Color.GRAY);
            String tip = AudioUtil.musicOpen ? "音乐已开启，进入游戏生效" : "音乐已关闭";
            JOptionPane.showMessageDialog(this, tip);
        });

        // 页面跳转
        singleBtn.addActionListener(e -> frame.switchPage("game"));
        exitBtn.addActionListener(e -> System.exit(0));
        rankBtn.addActionListener(e -> frame.switchPage("rank"));
        doubleBtn.addActionListener(e -> frame.switchPage("room"));
    }

    public void setLoginUser(User user){
        loginUser = user;
        nickLab.setText(user.getNickname());
    }
}