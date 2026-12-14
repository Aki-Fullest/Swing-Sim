import java.awt.Color;

// Shared state between the controls and the LED panel (EDT only)
public class SignSettings
{
    private String text = "HELLO WORLD";
    private AnimationMode animation = AnimationMode.SCROLL_LEFT;
    private ColorEffect colorEffect = ColorEffect.RAINBOW;
    private Color baseColor = new Color(255, 40, 40);
    private double speed = 20;
    private double brightness = 1.0;

    public String getText()
    {
        return text;
    }

    public void setText(String text)
    {
        this.text = text;
    }

    public AnimationMode getAnimation()
    {
        return animation;
    }

    public void setAnimation(AnimationMode animation)
    {
        this.animation = animation;
    }

    public ColorEffect getColorEffect()
    {
        return colorEffect;
    }

    public void setColorEffect(ColorEffect colorEffect)
    {
        this.colorEffect = colorEffect;
    }

    public Color getBaseColor()
    {
        return baseColor;
    }

    public void setBaseColor(Color baseColor)
    {
        this.baseColor = baseColor;
    }

    // Columns per second
    public double getSpeed()
    {
        return speed;
    }

    public void setSpeed(double speed)
    {
        this.speed = speed;
    }

    // 0.1 to 1.0
    public double getBrightness()
    {
        return brightness;
    }

    public void setBrightness(double brightness)
    {
        this.brightness = brightness;
    }
}
