package com.minesweeper.view;

import com.minesweeper.model.GameResult;

import javax.swing.*;
import java.awt.*;

public class ResultDialog extends JDialog {
    public Runnable onRestart;
    public Runnable onBackHome;

    public ResultDialog(JFrame parent, GameResult result) {
        super(parent, "游戏结束", true);
        setSize(380, 280);
        setLocationRelativeTo(parent);
        setLayout(null);
        setResizable(false);
        getContentPane().setBackground(new Color(235, 235, 235));

        // 结果标题
        JLabel title = new JLabel(result.getIsWin() ? "🎉 恭喜胜利！" : "💥 游戏失败");
        title.setBounds(0, 30, 380, 40);
        title.setFont(new Font("微软雅黑", Font.BOLD, 22));
        title.setHorizontalAlignment(SwingConstants.CENTER);
        add(title);

        // 对局数据
        JLabel timeLabel = new JLabel("对局用时：" + formatTime(result.getUsedTime()));
        timeLabel.setBounds(0, 80, 380, 25);
        timeLabel.setFont(new Font("微软雅黑", Font.PLAIN, 16));
        timeLabel.setHorizontalAlignment(SwingConstants.CENTER);
        add(timeLabel);

        JLabel scoreLabel = new JLabel("最终得分：" + result.getScore());
        scoreLabel.setBounds(0, 110, 380, 25);
        scoreLabel.setFont(new Font("微软雅黑", Font.PLAIN, 16));
        scoreLabel.setHorizontalAlignment(SwingConstants.CENTER);
        add(scoreLabel);

        JLabel flagLabel = new JLabel(
                "正确标记：" + result.getCorrectFlag() + "  |  错误标记：" + result.getWrongFlag()
        );
        flagLabel.setBounds(0, 140, 380, 25);
        flagLabel.setFont(new Font("微软雅黑", Font.PLAIN, 14));
        flagLabel.setHorizontalAlignment(SwingConstants.CENTER);
        add(flagLabel);

        // 操作按钮
        JButton restartBtn = new JButton("再来一局");
        restartBtn.setBounds(80, 190, 100, 35);
        restartBtn.setBorder(BorderFactory.createLineBorder(Color.BLUE));
        restartBtn.setBackground(Color.WHITE);

        JButton homeBtn = new JButton("返回主页");
        homeBtn.setBounds(200, 190, 100, 35);
        homeBtn.setBorder(BorderFactory.createLineBorder(Color.BLUE));
        homeBtn.setBackground(Color.WHITE);

        add(restartBtn);
        add(homeBtn);

        // 按钮事件
        restartBtn.addActionListener(e -> {
            if (onRestart != null) onRestart.run();
            this.dispose();
        });
        homeBtn.addActionListener(e -> {
            if (onBackHome != null) onBackHome.run();
            this.dispose();
        });
    }

    // 秒数转 分:秒 格式
    private String formatTime(int seconds) {
        int min = seconds / 60;
        int sec = seconds % 60;
        return String.format("%d分%02d秒", min, sec);
    }
}