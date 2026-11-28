import javax.swing.JButton;
import javax.swing.JColorChooser;
import javax.swing.JFrame;
import javax.swing.JPanel;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.Graphics;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.image.BufferedImage;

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
        BufferedImage canvas = new BufferedImage(1000, 750, BufferedImage.TYPE_INT_ARGB);
        Color penColor = Color.WHITE;

        DrawPanel() {
            setBackground(Color.BLACK);
            setFocusable(true);

            setLayout(new FlowLayout(FlowLayout.LEFT));
            JButton button1 = new JButton("Pen Color");
            JButton button2 = new JButton("Background Color");
            button1.setFocusable(false);
            button2.setFocusable(false);
            add(button1);
            add(button2);

            button1.addActionListener(e -> {
                Color chosen = JColorChooser.showDialog(this, "Pick a pen color", penColor);
                if (chosen != null) {
                    penColor = chosen;
                    repaint();
                }
            });

            button2.addActionListener(e -> {
                Color chosen = JColorChooser.showDialog(this, "Pick a background color", getBackground());
                if (chosen != null) {
                    setBackground(chosen);
                }
            });

            addKeyListener(new KeyAdapter() {
                @Override
                public void keyPressed(KeyEvent e) {
                    int oldX = x;
                    int oldY = y;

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
                    Graphics g = canvas.getGraphics();
                    g.setColor(penColor);
                    g.drawLine(oldX, oldY, x, y);
                    g.dispose();

                    System.out.println(x + ", " + y);
                    repaint();
                }
            });
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            g.drawImage(canvas, 0, 0, null);
            g.setColor(penColor);
            g.fillOval(x - 3, y - 3, 6, 6);
        }
    }
}
