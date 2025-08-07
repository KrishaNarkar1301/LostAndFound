import javax.swing.*;
import java.awt.*;

public class HomePage extends JFrame {

    public HomePage(String username) {
        Font f1 = new Font("Futura", Font.BOLD, 40);
        Font f2 = new Font("Futura", Font.PLAIN, 22);

        // Frame setup
        setTitle("Home Page");
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(null);

        Container c = getContentPane();
        c.setBackground(new Color(122, 201, 221));
        c.setLayout(null);

        // Title
        JLabel title = new JLabel("Welcome "+username, JLabel.CENTER);
        title.setFont(f1);
        title.setBounds(530, 60, 500, 50);
        c.add(title);

        // Buttons
        JButton b1 = new JButton("Report Lost Item");
        JButton b2 = new JButton("Report Found Item");
        JButton b3 = new JButton("Found Items");
        JButton b4 = new JButton("Lost Items");
        JButton b5 = new JButton("My Reports");
        JButton b6 = new JButton("Profile Settings");
        JButton b7 = new JButton("Logout");

        b1.setBounds(630, 150, 300, 50);
        b2.setBounds(630, 210, 300, 50);
        b3.setBounds(630, 270, 300, 50);
        b4.setBounds(630, 330, 300, 50);
        b5.setBounds(630, 390, 300, 50);
        b6.setBounds(630, 450, 300, 50);
        b7.setBounds(630, 510, 300, 50);

        b1.addActionListener(
                a->
                {
                    new ReportLost(username);
                    dispose();
                }
        );

        b2.addActionListener(
                a->
                {
                    new ReportFound(username);
                    dispose();
                }
        );

        b6.addActionListener(
                a->
                {
                    new ProfileSettings(username);
                    dispose();
                }
        );

        b7.addActionListener(
                a->
                {
                    JOptionPane.showMessageDialog(null,"Logout Successfull!");
                    new Login();
                    dispose();
                }
        );

//        b3.addActionListener(
//                a->
//                {
//                    new SeeFoundItems();
//                }
//        );
//
//        b4.addActionListener(
//                a->
//                {
//                    new SeeLostItems();
//                }
//        );
//
//        b5.addActionListener(
//                a->
//                {
//                   new MyReports(username);
//                }
//        );


        b1.setFont(f2);
        b2.setFont(f2);
        b3.setFont(f2);
        b4.setFont(f2);
        b5.setFont(f2);
        b6.setFont(f2);
        b7.setFont(f2);

        styleButton(b1);
        styleButton(b2);
        styleButton(b3);
        styleButton(b4);
        styleButton(b5);
        styleButton(b6);
        styleButton(b7);

        c.add(b1);
        c.add(b2);
        c.add(b3);
        c.add(b4);
        c.add(b5);
        c.add(b6);
        c.add(b7);

        setVisible(true);
    }

    private void styleButton(JButton b) {
        b.setBackground(new Color(41, 112, 131));
        b.setForeground(Color.white);
        b.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        b.setBorder(BorderFactory.createLineBorder(new Color(20, 85, 100)));
    }

    public static void main(String[] args) {
        new HomePage("Username");
    }
}
