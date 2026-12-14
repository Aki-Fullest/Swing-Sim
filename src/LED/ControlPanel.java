import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JColorChooser;
import javax.swing.JComboBox;
import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JSlider;
import javax.swing.JTextField;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import java.awt.Color;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;

public class ControlPanel extends JPanel
{
    private final SignSettings settings;
    private int row = 0;

    public ControlPanel(SignSettings settings)
    {
        this.settings = settings;

        setLayout(new GridBagLayout());
        setBorder(BorderFactory.createEmptyBorder(10, 12, 10, 12));

        buildControls();
    }

    private void buildControls()
    {
        JTextField textField = new JTextField(settings.getText(), 24);
        onChange(textField, () -> settings.setText(textField.getText()));
        addRow("Text", textField);

        JComboBox<AnimationMode> animationBox = new JComboBox<>(AnimationMode.values());
        animationBox.setSelectedItem(settings.getAnimation());
        animationBox.addActionListener(e -> settings.setAnimation((AnimationMode) animationBox.getSelectedItem()));
        addRow("Animation", animationBox);

        JComboBox<ColorEffect> effectBox = new JComboBox<>(ColorEffect.values());
        effectBox.setSelectedItem(settings.getColorEffect());
        effectBox.addActionListener(e -> settings.setColorEffect((ColorEffect) effectBox.getSelectedItem()));
        addRow("Color Effect", effectBox);

        JButton colorButton = new JButton("Pick Color");
        colorButton.setOpaque(true);
        colorButton.setBackground(settings.getBaseColor());
        colorButton.addActionListener(e -> pickColor(colorButton));
        addRow("Base Color", colorButton);

        JSlider speedSlider = new JSlider(2, 80, (int) settings.getSpeed());
        speedSlider.addChangeListener(e -> settings.setSpeed(speedSlider.getValue()));
        addRow("Speed", speedSlider);

        JSlider brightnessSlider = new JSlider(10, 100, (int) (settings.getBrightness() * 100));
        brightnessSlider.addChangeListener(e -> settings.setBrightness(brightnessSlider.getValue() / 100.0));
        addRow("Brightness", brightnessSlider);
    }

    private void pickColor(JButton button)
    {
        Color chosen = JColorChooser.showDialog(this, "Base Color", settings.getBaseColor());

        if (chosen != null)
        {
            settings.setBaseColor(chosen);
            button.setBackground(chosen);
        }
    }

    private void addRow(String label, JComponent component)
    {
        GridBagConstraints c = new GridBagConstraints();
        c.gridy = row++;
        c.insets = new Insets(3, 3, 3, 3);
        c.anchor = GridBagConstraints.WEST;

        c.gridx = 0;
        add(new JLabel(label), c);

        c.gridx = 1;
        c.weightx = 1;
        c.fill = GridBagConstraints.HORIZONTAL;
        add(component, c);
    }

    private static void onChange(JTextField field, Runnable action)
    {
        field.getDocument().addDocumentListener(new DocumentListener()
        {
            @Override
            public void insertUpdate(DocumentEvent e)
            {
                action.run();
            }

            @Override
            public void removeUpdate(DocumentEvent e)
            {
                action.run();
            }

            @Override
            public void changedUpdate(DocumentEvent e)
            {
                action.run();
            }
        });
    }
}
