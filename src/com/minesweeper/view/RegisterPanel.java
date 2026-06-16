package com.minesweeper.view;

import com.minesweeper.model.User;

import javax.swing.*;
import java.awt.*;

public class RegisterPanel extends JPanel {
    private JTextField usernameField;
    private JPasswordField pwdField;
    private JPasswordField rePwdField;

    public RegisterPanel() {
        setPreferredSize(new Dimension(900, 600));
        setLayout(null);
        setBackground(Color.WHITE);

        // 左上角返回按钮
        JButton backBtn = new JButton("返回");
        backBtn.setBounds(30, 30, 70, 30);
        backBtn.setBorder(BorderFactory.createLineBorder(Color.BLUE));
        backBtn.setBackground(Color.WHITE);
        add(backBtn);

        // 注册面板容器
        JPanel regBox = new JPanel(null);
        regBox.setBounds(300, 120, 300, 300);
        regBox.setBackground(new Color(235, 235, 235));
        add(regBox);

        // 账号
        JLabel userLab = new JLabel("账号");
        userLab.setBounds(80, 30, 40, 25);
        usernameField = new JTextField();
        usernameField.setBounds(80, 55, 140, 28);
        regBox.add(userLab);
        regBox.add(usernameField);

        // 密码
        JLabel pwdLab = new JLabel("密码");
        pwdLab.setBounds(80, 90, 40, 25);
        pwdField = new JPasswordField();
        pwdField.setBounds(80, 115, 140, 28);
        regBox.add(pwdLab);
        regBox.add(pwdField);

        // 重复密码
        JLabel rePwdLab = new JLabel("再次输入密码");
        rePwdLab.setBounds(60, 150, 90, 25);
        rePwdField = new JPasswordField();
        rePwdField.setBounds(80, 175, 140, 28);
        regBox.add(rePwdLab);
        regBox.add(rePwdField);

        // 注册并登录按钮
        JButton regLoginBtn = new JButton("注册并登录");
        regLoginBtn.setBounds(90, 220, 100, 32);
        regLoginBtn.setBorder(BorderFactory.createLineBorder(Color.BLUE));
        regLoginBtn.setBackground(Color.WHITE);
        regBox.add(regLoginBtn);

        MainFrame frame = MainFrame.getInstance();
        // 返回按钮切回登录页
        backBtn.addActionListener(e -> frame.switchPage("login"));

        // 注册逻辑
        regLoginBtn.addActionListener(e -> {
            String user = usernameField.getText().trim();
            String pwd = new String(pwdField.getPassword()).trim();
            String rePwd = new String(rePwdField.getPassword()).trim();

            if (user.isEmpty() || pwd.isEmpty() || rePwd.isEmpty()) {
                JOptionPane.showMessageDialog(this, "所有输入框不能为空");
                return;
            }
            if (!pwd.equals(rePwd)) {
                JOptionPane.showMessageDialog(this, "两次输入密码不一致");
                return;
            }
            User newUser = new User(user, pwd, user);
            JOptionPane.showMessageDialog(this, "注册成功");
            HomePanel homePage = (HomePanel) frame.getPageByName("home");
            homePage.setLoginUser(newUser);
            frame.switchPage("home");
        });
    }
}