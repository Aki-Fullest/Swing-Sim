import javax.swing.JFrame;
import java.awt.BorderLayout;
import java.awt.Dimension;

public class MainFrame extends JFrame
{
    public MainFrame()
    {
        SignSettings settings = new SignSettings();
        LedPanel ledPanel = new LedPanel(settings);
        ControlPanel controlPanel = new ControlPanel(settings);

        setTitle("LED Sign Simulation");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        ledPanel.setPreferredSize(new Dimension(960, 220));
        add(ledPanel, BorderLayout.CENTER);
        add(controlPanel, BorderLayout.SOUTH);

        pack();
        setMinimumSize(new Dimension(640, 360));
        setLocationRelativeTo(null);
    }
}
