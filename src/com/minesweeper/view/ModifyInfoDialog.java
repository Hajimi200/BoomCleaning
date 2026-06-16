package com.minesweeper.view;

import com.minesweeper.model.User;

import javax.swing.*;
import java.awt.*;

public class ModifyInfoDialog extends JDialog {
    private JTextField nickField;
    private User user;
    private Runnable updateCallback;

    public ModifyInfoDialog(JFrame parent, User loginUser) {
        super(parent, "修改个人信息", true);
        this.user = loginUser;
        setSize(320, 200);
        setLocationRelativeTo(parent);
        setLayout(null);
        setResizable(false);
        getContentPane().setBackground(new Color(238, 238, 245));

        // 昵称标签
        JLabel nickLabel = new JLabel("玩家昵称：");
        nickLabel.setBounds(40, 40, 80, 25);
        nickLabel.setFont(new Font("微软雅黑", Font.PLAIN, 15));
        add(nickLabel);

        // 昵称输入框，填充当前昵称
        nickField = new JTextField();
        nickField.setBounds(130, 40, 150, 28);
        nickField.setText(user == null ? "游客" : user.getNickname());
        add(nickField);

        // 保存按钮
        JButton saveBtn = new JButton("保存修改");
        saveBtn.setBounds(50, 110, 100, 35);
        saveBtn.setBorder(BorderFactory.createLineBorder(Color.BLUE));
        saveBtn.setBackground(Color.WHITE);
        add(saveBtn);

        // 取消按钮
        JButton cancelBtn = new JButton("取消");
        cancelBtn.setBounds(170, 110, 100, 35);
        cancelBtn.setBorder(BorderFactory.createLineBorder(Color.GRAY));
        saveBtn.setBackground(Color.WHITE);
        add(cancelBtn);

        // 保存逻辑
        saveBtn.addActionListener(e -> {
            String newNick = nickField.getText().trim();
            if (newNick.isEmpty()) {
                JOptionPane.showMessageDialog(this, "昵称不能为空！");
                return;
            }
            if (user != null) {
                user.setNickname(newNick);
            }
            // 回调刷新首页昵称
            if (updateCallback != null) {
                updateCallback.run();
            }
            JOptionPane.showMessageDialog(this, "修改成功！");
            this.dispose();
        });

        // 取消直接关闭弹窗
        cancelBtn.addActionListener(e -> this.dispose());
    }

    // 设置修改完成后的刷新回调
    public void setUpdateCallback(Runnable callback) {
        this.updateCallback = callback;
    }
}