package ua.rgr1;

import javax.swing.JPanel;
import java.awt.Color;
import java.awt.Graphics;

/**
 * Панель, яка малює координатну сітку та графік функції.
 */
public class GraphPanel extends JPanel {

    private final Function function;
    private final double scale;

    public GraphPanel(Function function) {
        this.function = function;
        this.scale = 40.0;
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        drawGrid(g);
        drawAxes(g);
        drawFunction(g);
    }

    private void drawGrid(Graphics g) {
        int width = getWidth();
        int height = getHeight();

        g.setColor(Color.LIGHT_GRAY);

        for (int x = 0; x < width; x += (int) scale) {
            g.drawLine(x, 0, x, height);
        }

        for (int y = 0; y < height; y += (int) scale) {
            g.drawLine(0, y, width, y);
        }
    }

    private void drawAxes(Graphics g) {
        int centerX = getWidth() / 2;
        int centerY = getHeight() / 2;

        g.setColor(Color.BLACK);
        g.drawLine(0, centerY, getWidth(), centerY);
        g.drawLine(centerX, 0, centerX, getHeight());
    }

    private void drawFunction(Graphics g) {
        int centerX = getWidth() / 2;
        int centerY = getHeight() / 2;

        int previousX = 0;
        int previousY = 0;
        boolean firstPoint = true;

        g.setColor(Color.RED);

        for (int pixelX = 0; pixelX < getWidth(); pixelX++) {
            double x = (pixelX - centerX) / scale;

            try {
                double y = function.evaluate(x);

                if (Double.isNaN(y) || Double.isInfinite(y)) {
                    firstPoint = true;
                    continue;
                }

                int pixelY = centerY - (int) (y * scale);

                if (!firstPoint) {
                    g.drawLine(previousX, previousY, pixelX, pixelY);
                }

                previousX = pixelX;
                previousY = pixelY;
                firstPoint = false;
            } catch (RuntimeException ex) {
                firstPoint = true;
            }
        }
    }
}
