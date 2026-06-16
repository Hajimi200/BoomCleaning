package com.minesweeper.view;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class MainFrame extends JFrame {
    private static MainFrame instance;
    private CardLayout cardLayout = new CardLayout();
    public JPanel mainPanel = new JPanel(cardLayout);
    private int dragX, dragY;
    public static final int PANE_WIDTH = 900;
    public static final int PANE_HEIGHT = 600;
    public static final int TITLE_HEIGHT = 28;

    public static MainFrame getInstance() {
        if (instance == null) instance = new MainFrame();
        return instance;
    }

    private MainFrame() {
        setSize(PANE_WIDTH, PANE_HEIGHT + TITLE_HEIGHT);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setResizable(false);
        setUndecorated(true);

        JPanel titleBar = new JPanel(new BorderLayout());
        titleBar.setPreferredSize(new Dimension(PANE_WIDTH, TITLE_HEIGHT));
        titleBar.setBackground(new Color(235, 235, 235));
        JLabel titleText = new JLabel("扫雷游戏", SwingConstants.CENTER);
        JButton closeBtn = new JButton("×");
        closeBtn.setBorderPainted(false);
        closeBtn.setFocusPainted(false);
        closeBtn.addActionListener(e -> System.exit(0));
        titleBar.add(titleText, BorderLayout.CENTER);
        titleBar.add(closeBtn, BorderLayout.EAST);

        titleBar.addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                dragX = e.getX();
                dragY = e.getY();
            }
        });
        titleBar.addMouseMotionListener(new MouseAdapter() {
            @Override
            public void mouseDragged(MouseEvent e) {
                setLocation(e.getXOnScreen() - dragX, e.getYOnScreen() - dragY);
            }
        });

        getContentPane().setLayout(new BorderLayout());
        getContentPane().add(titleBar, BorderLayout.NORTH);
        getContentPane().add(mainPanel, BorderLayout.CENTER);
    }

    public void addPage(JPanel panel, String pageName) {
        mainPanel.add(panel, pageName);
        // 给面板绑定名称，方便后续查找
        panel.setName(pageName);
    }

    public void switchPage(String pageName) {
        cardLayout.show(mainPanel, pageName);
    }

    // 新增：根据页面名称获取对应面板，不再依赖下标
    public JPanel getPageByName(String name) {
        for (Component comp : mainPanel.getComponents()) {
            if (comp.getName() != null && comp.getName().equals(name)) {
                return (JPanel) comp;
            }
        }
        return null;
    }
}