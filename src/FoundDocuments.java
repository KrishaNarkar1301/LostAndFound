import javax.swing.*;
import java.awt.*;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

class FoundDocuments extends JFrame {
    FoundDocuments(String username) {
        Font f1 = new Font("Futura", Font.BOLD, 40);
        Font f2 = new Font("Futura", Font.PLAIN, 22);
        Font f3 = new Font("Futura", Font.PLAIN, 18);

        setTitle("Report A Found Document");
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(null);

        Container c = getContentPane();
        c.setBackground(new Color(122, 201, 221));
        c.setLayout(null);

        JLabel title = new JLabel("Report Found Accessories", JLabel.CENTER);
        title.setFont(f1);
        title.setBounds(500, 80, 510, 50);
        c.add(title);

        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(new Color(76, 192, 228, 200));
        panel.setBounds(450, 160, 600, 520); // increased height
        panel.setBorder(BorderFactory.createLineBorder(Color.BLACK));
        c.add(panel);

        JLabel l1 = new JLabel("Your Name:");
        JLabel l2 = new JLabel("Document Name:");
        JLabel l3 = new JLabel("First Name On Document:");
        JLabel l4 = new JLabel("Last Name On Document:");
        JLabel l5 = new JLabel("Found Location:");
        JLabel l6 = new JLabel("Description:");
        JLabel l7 = new JLabel("Upload Photo:");

        JTextField t1 = new JTextField();
        JTextField t2 = new JTextField();
        JTextField t3 = new JTextField();
        JTextField t4 = new JTextField();
        JTextField t5 = new JTextField();
        JTextField t6 = new JTextField();

        JLabel imageLabel = new JLabel("No Image Selected");
        JButton uploadBtn = new JButton("Upload Photo");
        final String[] imagePath = {null};

        // Set bounds
        l1.setBounds(50, 40, 150, 30);
        l2.setBounds(50, 90, 150, 30);
        l3.setBounds(50, 140, 150, 30);
        l4.setBounds(50, 190, 150, 30);
        l5.setBounds(50, 240, 150, 30);
        l6.setBounds(50, 290, 150, 30);
        l7.setBounds(50, 340, 150, 30);

        t1.setBounds(220, 40, 300, 30);
        t2.setBounds(220, 90, 300, 30);
        t3.setBounds(220, 140, 300, 30);
        t4.setBounds(220, 190, 300, 30);
        t5.setBounds(220, 240, 300, 30);
        t6.setBounds(220, 290, 300, 30);

        imageLabel.setBounds(220, 340, 300, 30);
        uploadBtn.setBounds(220, 370, 150, 35);

        // Fonts
        l1.setFont(f3);
        l2.setFont(f3);
        l3.setFont(f3);
        l4.setFont(f3);
        l5.setFont(f3);
        l6.setFont(f3);
        l7.setFont(f3);
        t1.setFont(f3);
        t2.setFont(f3);
        t3.setFont(f3);
        t4.setFont(f3);
        t5.setFont(f3);
        t6.setFont(f3);
        imageLabel.setFont(new Font("Futura", Font.PLAIN, 16));
        uploadBtn.setFont(new Font("Futura", Font.PLAIN, 18));

        // Add components
        panel.add(l1); panel.add(t1);
        panel.add(l2); panel.add(t2);
        panel.add(l3); panel.add(t3);
        panel.add(l4); panel.add(t4);
        panel.add(l5); panel.add(t5);
        panel.add(l6); panel.add(t6);
        panel.add(l7); panel.add(imageLabel); panel.add(uploadBtn);

        // File chooser
        uploadBtn.addActionListener(e -> {
            JFileChooser fileChooser = new JFileChooser();
            fileChooser.setDialogTitle("Choose Image");
            fileChooser.setAcceptAllFileFilterUsed(false);
            fileChooser.setFileFilter(new javax.swing.filechooser.FileNameExtensionFilter("Image files", "jpg", "jpeg", "png", "bmp"));

            int returnVal = fileChooser.showOpenDialog(null);
            if (returnVal == JFileChooser.APPROVE_OPTION) {
                imagePath[0] = fileChooser.getSelectedFile().getAbsolutePath();
                imageLabel.setText("Selected: " + fileChooser.getSelectedFile().getName());
            }
        });

        // Buttons
        JButton reportBtn = new JButton("Report");
        JButton backBtn = new JButton("Back");

        reportBtn.setFont(f2);
        backBtn.setFont(f2);
        reportBtn.setBounds(100, 420, 180, 50);
        backBtn.setBounds(330, 420, 180, 50);

        styleButton(reportBtn);
        styleButton(backBtn);

        panel.add(reportBtn);
        panel.add(backBtn);

        reportBtn.addActionListener(a -> {
            if (t1.getText().isEmpty() || t2.getText().isEmpty() || t3.getText().isEmpty() ||
                    t4.getText().isEmpty() || t5.getText().isEmpty() || t6.getText().isEmpty()) {
                JOptionPane.showMessageDialog(null, "Please Enter All Details");
                return;
            }

            String url = "jdbc:mysql://localhost:3306/LostAndFound";
            try (Connection con = DriverManager.getConnection(url, "root", "Krisha@1301")) {
                String sql = "INSERT INTO reports(reporters_name, username, role, item_type, item_name, first_name, last_name, location, description, image_path) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
                try (PreparedStatement pst = con.prepareStatement(sql)) {
                    pst.setString(1, t1.getText());
                    pst.setString(2, username);
                    pst.setString(3, "found");
                    pst.setString(4, "Document");
                    pst.setString(5, t2.getText()); // document type
                    pst.setString(6, t3.getText()); // first name
                    pst.setString(7,t4.getText()); // last name
                    pst.setString(8, l5.getText()); // location
                    pst.setString(9, l6.getText()); // description
                    pst.setString(10, imagePath[0]);           // image path
                    pst.executeUpdate();

                    JOptionPane.showMessageDialog(null, "Report Submitted Successfully!");
                    dispose();
                }
            } catch (Exception e) {
                JOptionPane.showMessageDialog(null, e.getMessage());
            }
        });


        backBtn.addActionListener(a -> {
            new ReportFound(username);
        });

        setVisible(true);
    }

    private void styleButton(JButton b) {
        b.setBackground(new Color(41, 112, 131));
        b.setForeground(Color.white);
        b.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        b.setBorder(BorderFactory.createLineBorder(new Color(20, 85, 100)));
    }

    public static void main(String[] args) {
        new FoundDocuments("Krisha");
    }
}
