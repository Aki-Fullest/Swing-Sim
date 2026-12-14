import javax.swing.JPanel;
import javax.swing.Timer;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.geom.Ellipse2D;

public class LedPanel extends JPanel
{
    private static final int COLS = 96;
    private static final int ROWS = 16;
    private static final Color BACKGROUND = new Color(8, 8, 10);
    private static final Color OFF_COLOR = new Color(28, 28, 32);

    private final SignSettings settings;
    private final long startNanos = System.nanoTime();

    private String cachedText = null;
    private boolean[][] dots = new boolean[0][ROWS];

    public LedPanel(SignSettings settings)
    {
        this.settings = settings;
        setBackground(BACKGROUND);

        Timer timer = new Timer(16, e -> repaint());
        timer.start();
    }

    @Override
    protected void paintComponent(Graphics g)
    {
        super.paintComponent(g);

        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        refreshDots();

        double t = (System.nanoTime() - startNanos) / 1_000_000_000.0;
        double cell = Math.min((double) getWidth() / COLS, (double) getHeight() / ROWS);
        double originX = (getWidth() - cell * COLS) / 2.0;
        double originY = (getHeight() - cell * ROWS) / 2.0;
        double diameter = cell * 0.74;
        double pad = (cell - diameter) / 2.0;

        AnimationMode mode = settings.getAnimation();
        ColorEffect effect = settings.getColorEffect();
        double speed = settings.getSpeed();
        double brightness = settings.getBrightness();

        boolean visible = mode.isVisible(t, speed);
        int offset = mode.offset(dots.length, COLS, t, speed);

        for (int col = 0; col < COLS; col++)
        {
            for (int row = 0; row < ROWS; row++)
            {
                double x = originX + col * cell + pad;
                double y = originY + row * cell + pad;

                int textCol = col - offset;
                boolean lit = visible && textCol >= 0 && textCol < dots.length && dots[textCol][row];

                if (!lit)
                {
                    g2.setColor(OFF_COLOR);
                    g2.fill(new Ellipse2D.Double(x, y, diameter, diameter));
                    continue;
                }

                Color base = effect.colorAt(col, row, COLS, ROWS, t, settings.getBaseColor());
                Color color = ColorEffect.scale(base, brightness);

                double glow = diameter * 0.3;
                g2.setColor(new Color(color.getRed(), color.getGreen(), color.getBlue(), 55));
                g2.fill(new Ellipse2D.Double(x - glow / 2, y - glow / 2, diameter + glow, diameter + glow));

                g2.setColor(color);
                g2.fill(new Ellipse2D.Double(x, y, diameter, diameter));

                g2.setColor(new Color(255, 255, 255, 70));
                g2.fill(new Ellipse2D.Double(x + diameter * 0.2, y + diameter * 0.15, diameter * 0.3, diameter * 0.25));
            }
        }

        g2.dispose();
    }

    private void refreshDots()
    {
        String text = settings.getText();

        if (!text.equals(cachedText))
        {
            cachedText = text;
            dots = TextRasterizer.rasterize(text, ROWS);
        }
    }
}
