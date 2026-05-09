package ui;

import javax.swing.*;
import java.awt.*;

public class RoundedButton extends JButton {

    public RoundedButton(String text) {

        super(text);

        setFocusPainted(false);

        setContentAreaFilled(false);

        setBorderPainted(false);

        setForeground(Color.WHITE);

        setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        16
                )
        );

        setCursor(
                new Cursor(
                        Cursor.HAND_CURSOR
                )
        );

        setOpaque(false);
    }

    @Override
    protected void paintComponent(Graphics g) {

        Graphics2D g2 =
                (Graphics2D) g.create();

        g2.setRenderingHint(
                RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON
        );

        // SHADOW
        g2.setColor(
                new Color(0, 0, 0, 50)
        );

        g2.fillRoundRect(
                4,
                4,
                getWidth() - 8,
                getHeight() - 8,
                25,
                25
        );

        // HOVER EFFECT
        if(getModel().isRollover()) {

            g2.setColor(
                    new Color(37, 99, 235)
            );

        }

        else {

            g2.setColor(
                    new Color(59, 130, 246)
            );
        }

        // BUTTON
        g2.fillRoundRect(
                0,
                0,
                getWidth() - 4,
                getHeight() - 4,
                25,
                25
        );

        // TEXT
        FontMetrics fm =
                g2.getFontMetrics();

        Rectangle stringBounds =
                fm.getStringBounds(
                        getText(),
                        g2
                ).getBounds();

        int textX =
                (getWidth()
                        - stringBounds.width) / 2;

        int textY =
                (getHeight()
                        - stringBounds.height) / 2
                        + fm.getAscent();

        g2.setColor(Color.WHITE);

        g2.setFont(getFont());

        g2.drawString(
                getText(),
                textX,
                textY - 2
        );

        g2.dispose();
    }

    @Override
    protected void paintBorder(Graphics g) {

        // NO BORDER
    }
}