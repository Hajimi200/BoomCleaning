package com.minesweeper.view;

import com.minesweeper.model.MineCell;
import com.minesweeper.model.GameResult;
import com.minesweeper.service.GameBoard;
import com.minesweeper.util.AudioUtil;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;

public class GamePanel extends JPanel {
    private final GameBoard game = new GameBoard();
    private final JButton[][] cells = new JButton[10][10];
    private JTextField cmdInput;
    private JLabel tipLabel;
    private JLabel timeLabel;

    // 计时相关
    private int timeSec = 0;
    private Timer gameTimer;

    public GamePanel() {
        setLayout(null);
        setBackground(Color.WHITE);

        // 初始化计时器：每秒+1
        gameTimer = new Timer(1000, e -> {
            timeSec++;
            timeLabel.setText("用时：" + formatTime(timeSec));
        });

        // 左侧10*10棋盘
        JPanel boardPanel = new JPanel(new GridLayout(10, 10, 1, 1));
        boardPanel.setBounds(50, 0, 600, 600);
        boardPanel.setBackground(Color.GRAY);
        for (int i = 0; i < 10; i++) {
            for (int j = 0; j < 10; j++) {
                cells[i][j] = new JButton();
                cells[i][j].setPreferredSize(new Dimension(60, 60));
                cells[i][j].setFont(new Font("微软雅黑", Font.BOLD, 18));
                cells[i][j].setBackground(new Color(220, 220, 220));
                cells[i][j].setFocusPainted(false);
                boardPanel.add(cells[i][j]);
            }
        }
        add(boardPanel);

        // 右侧侧边栏
        JPanel rightSide = new JPanel(null);
        rightSide.setBounds(650, 0, 200, 600);
        rightSide.setBackground(new Color(180, 210, 230));
        add(rightSide);

        // 顶部三个功能按钮：音效、音乐、暂停
        JButton soundBtn = new JButton("🔊");
        JButton musicBtn = new JButton("🎵");
        JButton pauseBtn = new JButton("⏸");
        soundBtn.setBounds(20, 15, 40, 40);
        musicBtn.setBounds(80, 15, 40, 40);
        pauseBtn.setBounds(140, 15, 40, 40);
        soundBtn.setBorder(BorderFactory.createLineBorder(Color.BLACK));
        musicBtn.setBorder(BorderFactory.createLineBorder(Color.BLACK));
        pauseBtn.setBorder(BorderFactory.createLineBorder(Color.BLACK));
        soundBtn.setForeground(AudioUtil.soundOpen ? Color.BLACK : Color.GRAY);
        musicBtn.setForeground(AudioUtil.musicOpen ? Color.BLACK : Color.GRAY);
        rightSide.add(soundBtn);
        rightSide.add(musicBtn);
        rightSide.add(pauseBtn);

        // 计时显示
        timeLabel = new JLabel("用时：0分00秒");
        timeLabel.setBounds(20, 70, 160, 25);
        timeLabel.setFont(new Font("微软雅黑", Font.BOLD, 14));
        timeLabel.setHorizontalAlignment(SwingConstants.CENTER);
        rightSide.add(timeLabel);

        // 中间图片占位框
        JPanel imgBox = new JPanel();
        imgBox.setBounds(20, 105, 160, 80);
        imgBox.setBorder(BorderFactory.createLineBorder(Color.BLACK));
        rightSide.add(imgBox);

        // 输入提示
        tipLabel = new JLabel("请输入，格式：b x y / p x y | x横向，y纵向，1-9/O");
        tipLabel.setBounds(20, 210, 160, 25);
        tipLabel.setOpaque(true);
        tipLabel.setBackground(new Color(210, 230, 245));
        rightSide.add(tipLabel);

        // 命令输入框
        cmdInput = new JTextField();
        cmdInput.setBounds(20, 235, 160, 30);
        rightSide.add(cmdInput);

        // 执行按钮
        JButton execBtn = new JButton("执行");
        execBtn.setBounds(60, 275, 80, 30);
        execBtn.setBackground(Color.WHITE);
        execBtn.setBorder(BorderFactory.createLineBorder(Color.BLUE));
        rightSide.add(execBtn);

        // 共用执行逻辑 + 操作音效 + 结算检测
        Runnable runCmd = () -> {
            if (game.isGameOver()) {
                tipLabel.setText("游戏已结束，请重新开始");
                cmdInput.setText("");
                return;
            }

            String cmd = cmdInput.getText().trim();
            String res = game.executeCommand(cmd);
            tipLabel.setText(res);
            updateBoard();
            cmdInput.setText("");
            cmdInput.requestFocus();

            // 操作音效
            if (res.contains("踩到地雷")) {
                AudioUtil.playSound("res/boom.wav");
            } else if (res.contains("标记成功") || res.contains("取消标记")) {
                AudioUtil.playSound("res/mark.wav");
            } else if (res.contains("已翻开")) {
                AudioUtil.playSound("res/open.wav");
            }

            // 游戏结束：停计时、弹结算
            if (game.isGameOver()) {
                gameTimer.stop();
                AudioUtil.pauseBGM();

                // 播放胜负音效
                if (game.isGameWin()) {
                    AudioUtil.playSound("res/win.wav");
                } else {
                    AudioUtil.playSound("res/lose.wav");
                }

                // 构建结算数据，弹出弹窗
                GameResult result = game.buildResult(timeSec);
                ResultDialog dialog = new ResultDialog(MainFrame.getInstance(), result);

                dialog.onRestart = () -> {
                    game.reset();
                    updateBoard();
                    // 重置计时并重新开始
                    timeSec = 0;
                    timeLabel.setText("用时：0分00秒");
                    gameTimer.start();
                    tipLabel.setText("新游戏已开始");
                    AudioUtil.resumeBGM();
                    cmdInput.requestFocus();
                };

                dialog.onBackHome = () -> {
                    gameTimer.stop();
                    AudioUtil.stopBGM();
                    MainFrame.getInstance().switchPage("home");
                };

                dialog.setVisible(true);
            }
        };

        execBtn.addActionListener(e -> runCmd.run());
        cmdInput.addActionListener((ActionEvent e) -> runCmd.run());

        // 音效开关
        soundBtn.addActionListener(e -> {
            AudioUtil.switchSound();
            soundBtn.setForeground(AudioUtil.soundOpen ? Color.BLACK : Color.GRAY);
            tipLabel.setText(AudioUtil.soundOpen ? "音效已开启" : "音效已关闭");
        });

        // 音乐开关
        musicBtn.addActionListener(e -> {
            AudioUtil.switchMusic();
            musicBtn.setForeground(AudioUtil.musicOpen ? Color.BLACK : Color.GRAY);
            tipLabel.setText(AudioUtil.musicOpen ? "音乐已开启" : "音乐已关闭");
        });

        // 暂停按钮：音乐、计时同步暂停
        pauseBtn.addActionListener(e -> {
            gameTimer.stop();
            AudioUtil.pauseBGM();

            Object[] options = {"继续游戏", "返回主页"};
            int choice = JOptionPane.showOptionDialog(
                    GamePanel.this,
                    "游戏已暂停",
                    "暂停",
                    JOptionPane.DEFAULT_OPTION,
                    JOptionPane.PLAIN_MESSAGE,
                    null,
                    options,
                    options[0]
            );

            if (choice == 0 || choice == JOptionPane.CLOSED_OPTION) {
                gameTimer.start();
                AudioUtil.resumeBGM();
            } else if (choice == 1) {
                gameTimer.stop();
                AudioUtil.stopBGM();
                MainFrame.getInstance().switchPage("home");
            }
        });

        // 初始化棋盘，启动计时和BGM
        updateBoard();
        cmdInput.requestFocus();
        gameTimer.start();
        AudioUtil.playBGM("res/bgm.wav");
    }

    private void updateBoard() {
        for (int y = 0; y < 10; y++) {
            for (int x = 0; x < 10; x++) {
                JButton btn = cells[y][x];
                String text = game.getCellText(x, y);
                btn.setText(text);
                MineCell cell = game.getBoard()[y][x];
                if (cell.isOpen()) {
                    btn.setBackground(Color.WHITE);
                } else {
                    btn.setBackground(new Color(220, 220, 220));
                }
            }
        }
    }

    // 秒数格式化
    private String formatTime(int seconds) {
        int min = seconds / 60;
        int sec = seconds % 60;
        return String.format("%d分%02d秒", min, sec);
    }
}