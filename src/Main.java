import javax.swing.JFrame;
import javax.swing.JPanel;
import java.awt.Color;

public class Main {
    public static void main(String[] args){
    JFrame frame = new JFrame();
    frame.setTitle("EtchaSketch");
    frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    frame.setResizable(false);
    frame.setSize(1000,750);
    DrawPanel panel = new DrawPanel();
    frame.add(panel);
    frame.setVisible(true);
    panel.requestFocusInWindow();
    }

    static class DrawPanel extends JPanel {
        int x = 500;
        int y = 375;

        DrawPanel() {
            setBackground(Color.BLACK);
            setFocusable(true);
        }
    }
}
