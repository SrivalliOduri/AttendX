package ui;

import javax.swing.*;
import java.awt.*;

public class RoundedPanel extends JPanel {

    private Color backgroundColor;

    private int cornerRadius = 30;

    public RoundedPanel(Color bgColor) {

        this.backgroundColor = bgColor;

        setOpaque(false);
    }

    @Override
    protected void paintComponent(Graphics g) {

        super.paintComponent(g);

        Graphics2D g2 =
                (Graphics2D) g.create();

        g2.setRenderingHint(
                RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON
        );

        // SHADOW
        g2.setColor(
                new Color(0, 0, 0, 45)
        );

        g2.fillRoundRect(
                6,
                6,
                getWidth() - 12,
                getHeight() - 12,
                cornerRadius,
                cornerRadius
        );

        // MAIN PANEL
        g2.setColor(backgroundColor);

        g2.fillRoundRect(
                0,
                0,
                getWidth() - 6,
                getHeight() - 6,
                cornerRadius,
                cornerRadius
        );

        // BORDER
        g2.setColor(
                new Color(255, 255, 255, 18)
        );

        g2.setStroke(
                new BasicStroke(1.5f)
        );

        g2.drawRoundRect(
                0,
                0,
                getWidth() - 7,
                getHeight() - 7,
                cornerRadius,
                cornerRadius
        );

        g2.dispose();
    }
}