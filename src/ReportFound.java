import javax.swing.*;
import java.awt.*;

class ReportFound extends JFrame
{
    ReportFound(String username)
    {
        Font f1 = new Font("Futura", Font.BOLD, 40);
        Font f2 = new Font("Futura", Font.PLAIN, 22);
        Font f3 = new Font("Futura", Font.PLAIN, 18);

        // Set frame properties
        setTitle("Report A Found Item");
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(null);


        // Components
        JLabel l1 = new JLabel("Report Found Items", JLabel.CENTER);
        JLabel l2 = new JLabel("Select A Category");
        JButton b1 = new JButton("Electronics");
        JButton b2 = new JButton("Accessories");
        JButton b3 = new JButton("Documents");
        JButton b4 = new JButton("Back");


        b1.addActionListener(
                a->
                {
                    new FoundElectronics(username);
                }
        );

        b2.addActionListener(
                a->
                {
                    new FoundAccessories(username);
                }
        );

        b3.addActionListener(
                a->
                {
                    new FoundDocuments(username);
                }
        );

        b4.addActionListener(
                a->
                {
                    new HomePage(username);
                    dispose();
                }
        );
        // Fonts
        l1.setFont(f1);
        l2.setFont(f2);
        b1.setFont(f2);
        b2.setFont(f2);
        b3.setFont(f2);
        b4.setFont(f2);


        b1.setBackground(new Color(41, 112, 131));
        b1.setForeground(Color.white);
        b1.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        b1.setBorder(BorderFactory.createLineBorder(new Color(20, 85, 100)));

        b2.setBackground(new Color(41, 112, 131));
        b2.setForeground(Color.white);
        b2.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        b2.setBorder(BorderFactory.createLineBorder(new Color(20, 85, 100)));

        b3.setBackground(new Color(41, 112, 131));
        b3.setForeground(Color.white);
        b3.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        b3.setBorder(BorderFactory.createLineBorder(new Color(20, 85, 100)));

        b4.setBackground(new Color(41, 112, 131));
        b4.setForeground(Color.white);
        b4.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        b4.setBorder(BorderFactory.createLineBorder(new Color(20, 85, 100)));
        // Bounds
        l1.setBounds(580, 200, 400, 50);
        l2.setBounds(680, 270, 400, 50);
        b1.setBounds(300, 350, 180, 50);
        b2.setBounds(550, 350, 180, 50);
        b3.setBounds(800, 350, 180, 50);
        b4.setBounds(1050, 350, 180, 50);

        // Add components


      Container c=getContentPane();
        c.add(l1);
        c.add(l2);
        c.add(b1);
        c.add(b2);
        c.add(b3);
        c.add(b4);
        c.setBackground(new Color(122, 201, 221));

        setVisible(true);
    }

    public static void main(String[] args) {
       new ReportFound("username"); // Best practice for GUI
    }
}
