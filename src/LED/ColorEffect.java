import java.awt.Color;

public enum ColorEffect
{
    SOLID("Solid")
            {
                @Override
                public Color colorAt(int col, int row, int cols, int rows, double t, Color base)
                {
                    return base;
                }
            },

    RAINBOW("Rainbow")
            {
                @Override
                public Color colorAt(int col, int row, int cols, int rows, double t, Color base)
                {
                    float hue = (float) (((double) col / cols + t * 0.15) % 1.0);
                    return Color.getHSBColor(hue, 1f, 1f);
                }
            },

    WAVE("Color Wave")
            {
                @Override
                public Color colorAt(int col, int row, int cols, int rows, double t, Color base)
                {
                    float[] hsb = Color.RGBtoHSB(base.getRed(), base.getGreen(), base.getBlue(), null);
                    float shift = (float) (0.5 + 0.5 * Math.sin(col * 0.12 - t * 2.0));
                    float hue = (hsb[0] + shift * 0.25f) % 1f;
                    return Color.getHSBColor(hue, hsb[1], hsb[2]);
                }
            },

    PULSE("Pulse")
            {
                @Override
                public Color colorAt(int col, int row, int cols, int rows, double t, Color base)
                {
                    double factor = 0.55 + 0.45 * Math.sin(t * 4.0);
                    return scale(base, factor);
                }
            },

    FIRE("Fire")
            {
                @Override
                public Color colorAt(int col, int row, int cols, int rows, double t, Color base)
                {
                    float depth = row / (float) Math.max(1, rows - 1);
                    float flicker = (float) (0.02 * Math.sin(col * 1.7 + t * 9.0));
                    float hue = 0.01f + 0.13f * depth + flicker;
                    float bright = (float) (0.8 + 0.2 * Math.sin(col * 0.9 - t * 12.0 + row));
                    return Color.getHSBColor(hue, 1f, bright);
                }
            };

    private final String label;

    ColorEffect(String label)
    {
        this.label = label;
    }

    public abstract Color colorAt(int col, int row, int cols, int rows, double t, Color base);

    static Color scale(Color c, double factor)
    {
        factor = Math.max(0, Math.min(1, factor));

        return new Color((int) (c.getRed() * factor), (int) (c.getGreen() * factor), (int) (c.getBlue() * factor));
    }

    @Override
    public String toString()
    {
        return label;
    }
}
