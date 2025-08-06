package Lec36;
import javax.swing.*;
import java.awt.*;
import java.util.Random;

public class CyberHygieneTracker extends JFrame {
    private JCheckBox[] hygieneTasks;
    private JLabel tipLabel, scoreLabel;
    private int score = 0;

    public CyberHygieneTracker() {
        setTitle("Cyber Hygiene Tracker");
        setSize(500, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Top panel with tip
        tipLabel = new JLabel("💡 Tip: " + getRandomTip(), JLabel.CENTER);
        tipLabel.setFont(new Font("Serif", Font.ITALIC, 14));

        // Hygiene checklist
        String[] tasks = {
            "Changed main email password",
            "Checked antivirus updates",
            "Avoided clicking unknown links",
            "Backed up important files",
            "Used 2FA for important accounts",
            "Logged out from public systems",
            "Checked privacy settings on social media"
        };

        hygieneTasks = new JCheckBox[tasks.length];
        JPanel taskPanel = new JPanel(new GridLayout(tasks.length, 1));
        for (int i = 0; i < tasks.length; i++) {
            hygieneTasks[i] = new JCheckBox(tasks[i]);
            hygieneTasks[i].addItemListener(e -> updateScore());
            taskPanel.add(hygieneTasks[i]);
        }

        // Score label
        scoreLabel = new JLabel("Your Cyber Hygiene Score: 0", JLabel.CENTER);
        scoreLabel.setFont(new Font("SansSerif", Font.BOLD, 16));

        // Layout
        setLayout(new BorderLayout());
        add(tipLabel, BorderLayout.NORTH);
        add(new JScrollPane(taskPanel), BorderLayout.CENTER);
        add(scoreLabel, BorderLayout.SOUTH);
    }

    private void updateScore() {
        score = 0;
        for (JCheckBox box : hygieneTasks) {
            if (box.isSelected()) score += 10;
        }
        scoreLabel.setText("Your Cyber Hygiene Score: " + score);
    }

    private String getRandomTip() {
        String[] tips = {
            "Use strong, unique passwords for every account.",
            "Enable two-factor authentication whenever possible.",
            "Don’t reuse passwords across multiple sites.",
            "Think before you click suspicious links or emails.",
            "Keep your software and OS up to date.",
            "Back up important data regularly.",
            "Avoid using public Wi-Fi without a VPN."
        };
        return tips[new Random().nextInt(tips.length)];
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new CyberHygieneTracker().setVisible(true);
        });
    }
}
