public enum AnimationMode
{
    SCROLL_LEFT("Scroll Left")
            {
                @Override
                public int offset(int textCols, int matrixCols, double t, double speed)
                {
                    double cycle = textCols + matrixCols;
                    double p = (t * speed) % cycle;
                    return (int) Math.floor(matrixCols - p);
                }
            },

    SCROLL_RIGHT("Scroll Right")
            {
                @Override
                public int offset(int textCols, int matrixCols, double t, double speed)
                {
                    double cycle = textCols + matrixCols;
                    double p = (t * speed) % cycle;
                    return (int) Math.floor(p - textCols);
                }
            },

    STATIC("Static")
            {
                @Override
                public int offset(int textCols, int matrixCols, double t, double speed)
                {
                    return (matrixCols - textCols) / 2;
                }
            },

    BLINK("Blink")
            {
                @Override
                public int offset(int textCols, int matrixCols, double t, double speed)
                {
                    return (matrixCols - textCols) / 2;
                }

                @Override
                public boolean isVisible(double t, double speed)
                {
                    return ((long) (t * speed / 10.0)) % 2 == 0;
                }
            },

    BOUNCE("Bounce")
            {
                @Override
                public int offset(int textCols, int matrixCols, double t, double speed)
                {
                    int range = Math.abs(matrixCols - textCols);
                    int pos = (int) pingPong(t * speed, range);

                    if (textCols <= matrixCols)
                    {
                        return pos;
                    }

                    return -pos;
                }
            };

    private final String label;

    AnimationMode(String label)
    {
        this.label = label;
    }

    // Left edge of the text in matrix columns
    public abstract int offset(int textCols, int matrixCols, double t, double speed);

    public boolean isVisible(double t, double speed)
    {
        return true;
    }

    private static double pingPong(double value, double range)
    {
        if (range <= 0)
        {
            return 0;
        }

        double m = value % (2 * range);

        if (m <= range)
        {
            return m;
        }

        return 2 * range - m;
    }

    @Override
    public String toString()
    {
        return label;
    }
}
