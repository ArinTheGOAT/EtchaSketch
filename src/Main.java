import javax.swing.JFrame;
import javax.swing.JPanel;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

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

            addKeyListener(new KeyAdapter() {
                @Override
                public void keyPressed(KeyEvent e) {
                    if (e.getKeyCode() == KeyEvent.VK_UP) {
                        y -= 5;
                    }
                    if (e.getKeyCode() == KeyEvent.VK_DOWN) {
                        y += 5;
                    }
                    if (e.getKeyCode() == KeyEvent.VK_LEFT) {
                        x -= 5;
                    }
                    if (e.getKeyCode() == KeyEvent.VK_RIGHT) {
                        x += 5;
                    }
                    System.out.println(x + ", " + y);
                    repaint();
                }
            });
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            g.setColor(Color.WHITE);
            g.fillOval(x - 3, y - 3, 6, 6);
        }
    }
}
