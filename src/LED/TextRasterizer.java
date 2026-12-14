import java.awt.Color;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;

// Turns a string into an on/off dot grid: dots[column][row]
public final class TextRasterizer
{
    private static final int PADDING = 3;

    private TextRasterizer()
    {
    }

    public static boolean[][] rasterize(String text, int rows)
    {
        if (text == null || text.isEmpty())
        {
            return new boolean[0][rows];
        }

        Font font = fitFont(rows);
        FontMetrics fm = metricsFor(font);

        int width = Math.max(1, fm.stringWidth(text)) + PADDING;
        int baseline = (rows - fm.getHeight()) / 2 + fm.getAscent();

        BufferedImage image = new BufferedImage(width, rows, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g = image.createGraphics();
        g.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_OFF);
        g.setFont(font);
        g.setColor(Color.WHITE);
        g.drawString(text, 0, baseline);
        g.dispose();

        boolean[][] dots = new boolean[width][rows];

        for (int x = 0; x < width; x++)
        {
            for (int y = 0; y < rows; y++)
            {
                dots[x][y] = (image.getRGB(x, y) >>> 24) > 127;
            }
        }

        return dots;
    }

    private static Font fitFont(int rows)
    {
        for (int size = rows; size > 4; size--)
        {
            Font font = new Font(Font.SANS_SERIF, Font.BOLD, size);

            if (metricsFor(font).getHeight() <= rows)
            {
                return font;
            }
        }

        return new Font(Font.SANS_SERIF, Font.BOLD, 4);
    }

    private static FontMetrics metricsFor(Font font)
    {
        BufferedImage probe = new BufferedImage(1, 1, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g = probe.createGraphics();
        FontMetrics fm = g.getFontMetrics(font);
        g.dispose();
        return fm;
    }
}
