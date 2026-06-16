import com.minesweeper.view.*;

public class App {
    public static void main(String[] args) {
        javax.swing.SwingUtilities.invokeLater(() -> {
            MainFrame frame = MainFrame.getInstance();
            frame.addPage(new LoginPanel(), "login");
            frame.addPage(new RegisterPanel(), "register");
            frame.addPage(new HomePanel(), "home");
            frame.addPage(new GamePanel(), "game");
            frame.addPage(new RoomPanel(), "room");
            frame.addPage(new RankPanel(), "rank");
            frame.switchPage("login");
            frame.setVisible(true);
        });
    }
}