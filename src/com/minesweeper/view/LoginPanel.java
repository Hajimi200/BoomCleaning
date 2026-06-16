package com.minesweeper.view;

import com.minesweeper.model.User;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class LoginPanel extends JPanel {
    private JTextField usernameField;
    private JPasswordField passwordField;

    public LoginPanel() {
        setPreferredSize(new Dimension(900, 600));
        setLayout(null);
        setBackground(Color.WHITE);

        // 居中登录面板容器
        JPanel loginBox = new JPanel(null);
        loginBox.setBounds(300, 180, 300, 260);
        loginBox.setBackground(new Color(235, 235, 235));
        add(loginBox);

        // 账号输入框
        JLabel userLabel = new JLabel("账号");
        userLabel.setBounds(80, 40, 50, 25);
        usernameField = new JTextField();
        usernameField.setBounds(80, 65, 140, 28);
        loginBox.add(userLabel);
        loginBox.add(usernameField);

        // 密码输入框
        JLabel pwdLabel = new JLabel("密码");
        pwdLabel.setBounds(80, 100, 50, 25);
        passwordField = new JPasswordField();
        passwordField.setBounds(80, 125, 140, 28);
        loginBox.add(pwdLabel);
        loginBox.add(passwordField);

        // 按钮行
        JButton loginBtn = new JButton("登录");
        loginBtn.setBounds(70, 170, 80, 32);
        loginBtn.setBorder(BorderFactory.createLineBorder(Color.BLUE));
        loginBtn.setBackground(Color.WHITE);

        JButton registerBtn = new JButton("注册");
        registerBtn.setBounds(160, 170, 80, 32);
        registerBtn.setBorder(BorderFactory.createLineBorder(Color.BLUE));
        registerBtn.setBackground(Color.WHITE);

        JLabel guestLabel = new JLabel("游客登录");
        guestLabel.setBounds(250, 175, 60, 25);
        guestLabel.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        loginBox.add(loginBtn);
        loginBox.add(registerBtn);
        loginBox.add(guestLabel);

        MainFrame frame = MainFrame.getInstance();

        // 1.注册按钮跳转注册页
        registerBtn.addActionListener(e -> frame.switchPage("register"));

        // 游客登录
        guestLabel.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                User guestUser = new User("guest", "0000", "游客");
                HomePanel homePage = (HomePanel) frame.getPageByName("home");
                homePage.setLoginUser(guestUser);
                frame.switchPage("home");
            }
        });

        // 登录按钮
        loginBtn.addActionListener(e -> {
            String user = usernameField.getText().trim();
            String pwd = new String(passwordField.getPassword()).trim();
            if (user.isEmpty() || pwd.isEmpty()) {
                JOptionPane.showMessageDialog(this, "账号密码不能为空！");
                return;
            }
            User loginUser = new User(user, pwd, user);
            HomePanel homePage = (HomePanel) frame.getPageByName("home");
            homePage.setLoginUser(loginUser);
            frame.switchPage("home");
        });
    }
}