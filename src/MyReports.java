import javax.swing.*;
import java.awt.*;
import java.sql.*;

public class MyReports extends JFrame {
    private final Color TEXT_COLOR = new Color(94, 82, 66);
    private final Color ACCENT_COLOR_1 = new Color(41, 112, 131); // Button color
    private final Color ACCENT_COLOR_2 = new Color(200, 240, 200); // Secondary button
    private final Color CARD_BACKGROUND = new Color(76, 192, 228, 200); // Panel color
    private final Color BORDER_COLOR = new Color(180, 140, 100);
    private final Color BACKGROUND_COLOR = new Color(122, 201, 221); // Background color

    public MyReports(String username) {
        setTitle("My Reports");
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel backgroundPanel = new JPanel(new BorderLayout());
        backgroundPanel.setBackground(BACKGROUND_COLOR);

        JLabel heading = new JLabel("My Reports", JLabel.CENTER);
        heading.setFont(new Font("Futura", Font.BOLD, 36));
        heading.setOpaque(true);
        heading.setBackground(ACCENT_COLOR_1);
        heading.setForeground(Color.WHITE);
        heading.setBorder(BorderFactory.createEmptyBorder(20, 0, 20, 0));

        JButton backButton = new JButton("← Back");
        styleButton(backButton, ACCENT_COLOR_2, TEXT_COLOR);
        backButton.setFont(new Font("Calibri", Font.BOLD, 14));
        backButton.setBorder(BorderFactory.createEmptyBorder(8, 12, 8, 12));
        backButton.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        backButton.addActionListener(e -> {
            new HomePage(username);
            dispose();
        });

        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setOpaque(false);
        topPanel.add(heading, BorderLayout.CENTER);
        topPanel.add(backButton, BorderLayout.WEST);
        backgroundPanel.add(topPanel, BorderLayout.NORTH);

        // Use FlowLayout to avoid vertical stretching and allow wrapping
        JPanel bookPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 20, 20));
        bookPanel.setOpaque(false);
        bookPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        String url = "jdbc:mysql://localhost:3306/LostAndFound";
        try (Connection con = DriverManager.getConnection(url, "root", "Krisha@1301")) {
            String sql = "SELECT * FROM reports";
            try (PreparedStatement pst = con.prepareStatement(sql)) {
                ResultSet rs = pst.executeQuery();
                while (rs.next()) {
                    String type = rs.getString("item_type");
                    String item = rs.getString("item_name");
                    String location = rs.getString("location");
                    if (location == null || location.trim().isEmpty()) {
                        location = "Found Location Not Provided";
                    }

                    String ImgPath = rs.getString("image_path");
                    int id = rs.getInt("id");

                    bookPanel.add(GetReports("Reported " + type, "-" + item, location, ImgPath, id));
                }
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error: " + e.getMessage());
        }

        JScrollPane scrollPane = new JScrollPane(bookPanel);
        scrollPane.setOpaque(false);
        scrollPane.getViewport().setOpaque(false);
        scrollPane.setBorder(null);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
        scrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);

        backgroundPanel.add(scrollPane, BorderLayout.CENTER);
        setContentPane(backgroundPanel);

        SwingUtilities.invokeLater(() -> {
            backgroundPanel.revalidate();
            backgroundPanel.repaint();
        });

        setVisible(true);
    }

    public JPanel GetReports(String title, String subtitle, String location, String imgPath, int id) {
        JPanel card = new JPanel();
        card.setPreferredSize(new Dimension(250, 280));
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBorder(BorderFactory.createLineBorder(Color.GRAY, 1));
        card.setBackground(new Color(100, 220, 255));

        if (imgPath != null && !imgPath.isEmpty()) {
            ImageIcon icon = new ImageIcon(imgPath);
            Image scaledImage = icon.getImage().getScaledInstance(150, 100, Image.SCALE_SMOOTH);
            JLabel imgLabel = new JLabel(new ImageIcon(scaledImage));
            imgLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
            card.add(Box.createVerticalStrut(10));
            card.add(imgLabel);
        }

        JLabel titleLabel = new JLabel(title);
        titleLabel.setFont(new Font("Futura", Font.BOLD, 16));
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        card.add(Box.createVerticalStrut(10));
        card.add(titleLabel);

        JLabel subtitleLabel = new JLabel(subtitle);
        subtitleLabel.setFont(new Font("Futura", Font.PLAIN, 16));
        subtitleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        card.add(subtitleLabel);

        if (location != null && !location.trim().isEmpty()) {
            JLabel locationLabel = new JLabel("Found Location: " + location);
            locationLabel.setFont(new Font("Arial", Font.PLAIN, 16));
            locationLabel.setForeground(Color.DARK_GRAY);
            locationLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
            card.add(Box.createVerticalStrut(10));
            card.add(locationLabel);
        }

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 5));
        buttonPanel.setOpaque(false);

        JButton deleteBtn = new JButton("Delete");
        deleteBtn.setFont(new Font("Calibri", Font.BOLD, 16));
        deleteBtn.setBackground(new Color(25, 111, 128));
        deleteBtn.setForeground(Color.WHITE);
        deleteBtn.setFocusPainted(false);

        JButton detailsBtn = new JButton("See Details");
        detailsBtn.setFont(new Font("Calibri", Font.BOLD, 16));
        detailsBtn.setBackground(new Color(192, 255, 200));
        detailsBtn.setFocusPainted(false);

        buttonPanel.add(deleteBtn);
        buttonPanel.add(detailsBtn);

        card.add(Box.createVerticalStrut(10));
        card.add(buttonPanel);

        return card;
    }


    private void styleButton(JButton button, Color bgColor, Color textColor) {
        button.setBackground(bgColor);
        button.setForeground(textColor);
        button.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(bgColor.darker(), 1),
                BorderFactory.createEmptyBorder(5, 10, 5, 10)
        ));
        button.setFocusPainted(false);
        button.setFont(new Font("Calibri", Font.BOLD, 16));
        button.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
    }

    public static void main(String[] args) {
        new MyReports("Krisha");
    }
}
