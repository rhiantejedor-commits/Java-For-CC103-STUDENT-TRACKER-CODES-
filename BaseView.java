import javax.swing.*;
import java.awt.*;

public class BaseView extends JFrame {
    protected Main controller;
    protected Font titleFont = new Font("Arial", Font.BOLD, 18);
    protected Font labelFont = new Font("Arial", Font.PLAIN, 14);

    public BaseView(Main controller, String title, int width, int height) {
        this.controller = controller;
        setTitle(title);
        setSize(width, height);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
    }
}