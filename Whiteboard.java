import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import javax.swing.*;

public class Whiteboard extends JFrame {

    ArrayList<DrawPoint> points = new ArrayList<>();

    Color currentColor = Color.BLACK;
    int brushSize = 5;

    JButton clearButton = new JButton("Clear");
    JButton redButton = new JButton("Red");
    JButton blueButton = new JButton("Blue");
    JButton greenButton = new JButton("Green");
    JButton eraserButton = new JButton("Eraser");

    public Whiteboard() {

        setTitle("Java Whiteboard Tool");
        setSize(900, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        DrawingPanel panel = new DrawingPanel();

        JPanel buttonPanel = new JPanel();

        buttonPanel.add(clearButton);
        buttonPanel.add(redButton);
        buttonPanel.add(blueButton);
        buttonPanel.add(greenButton);
        buttonPanel.add(eraserButton);

        panel.addMouseMotionListener(new MouseMotionAdapter() {

            @Override
            public void mouseDragged(MouseEvent e) {

                points.add(
                        new DrawPoint(
                                e.getX(),
                                e.getY(),
                                currentColor,
                                brushSize
                        )
                );

                repaint();
            }
        });

        clearButton.addActionListener(e -> {
            points.clear();
            repaint();
        });

        redButton.addActionListener(e -> currentColor = Color.RED);

        blueButton.addActionListener(e -> currentColor = Color.BLUE);

        greenButton.addActionListener(e -> currentColor = Color.GREEN);

        eraserButton.addActionListener(e -> currentColor = Color.WHITE);

        add(panel, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);

        setVisible(true);
    }

    class DrawingPanel extends JPanel {

        @Override
        protected void paintComponent(Graphics g) {

            super.paintComponent(g);

            for (DrawPoint point : points) {

                g.setColor(point.color);

                g.fillOval(
                        point.x,
                        point.y,
                        point.size,
                        point.size
                );
            }
        }
    }

    class DrawPoint {

        int x;
        int y;
        int size;
        Color color;

        DrawPoint(int x, int y, Color color, int size) {

            this.x = x;
            this.y = y;
            this.color = color;
            this.size = size;
        }
    }

    public static void main(String[] args) {

        new Whiteboard();
    }
}