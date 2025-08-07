import javax.swing.*;
import java.awt.*;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

class ProfileSettings extends JFrame {

    ProfileSettings(String username) {
        Font f = new Font("Futura", Font.BOLD, 40);
        Font f2 = new Font("Calibri", Font.PLAIN, 22);
        JLabel title = new JLabel("Profile Settings", JLabel.CENTER);
        title.setFont(f);
        JLabel l1 = new JLabel("Select Field to Update:");
        JComboBox<String> box = new JComboBox(new String[]{"Username", "Password", "Phone", "Email"});
        JLabel l2 = new JLabel("Enter New Value:");
        JTextField t1 = new JTextField(15);
        JButton b1 = new JButton("Update");
        JButton b2 = new JButton("Back");

        b1.addActionListener(
                a->
                {
                    if(t1.getText().isEmpty())
                    {
                        JOptionPane.showMessageDialog(null,"Please Enter New Value");
                    }
                    String s1=t1.getText();
                    String s2=box.getSelectedItem().toString().toLowerCase();
                    String url="jdbc:mysql://localhost:3306/LostAndFound";
                    try(Connection con= DriverManager.getConnection(url,"root","Krisha@1301"))
                    {
                        String sql="Update users set "+s2+"=? where username=?";
                        try(PreparedStatement pst=con.prepareStatement(sql))
                        {
                            pst.setString(1,s1);
                            pst.setString(2,username);

                            pst.executeUpdate();
                            JOptionPane.showMessageDialog(null,"Updated Successfully!");
                            if(s2.equals("username"))
                            {
                               new HomePage(s1);
                            }
                            else
                            {
                                new HomePage(username);
                            }
                            dispose();
                        }
                    } catch (Exception e) {
                        JOptionPane.showMessageDialog(null,e.getMessage());
                    }
                }
        );

        b2.addActionListener(
                a->
                {
//                    new HomePage();
                }
        );
        l1.setFont(f2);
        box.setFont(f2);
        l2.setFont(f2);
        t1.setFont(f2);
        b1.setFont(f2);
        b2.setFont(f2);

        b1.setBackground(new Color(41, 112, 131));
        b1.setForeground(Color.white);
        b1.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        b2.setBackground(new Color(41, 112, 131));
        b2.setForeground(Color.white);
        b2.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        Container c = this.getContentPane();

        b1.setBorder(BorderFactory.createLineBorder(new Color(20, 85, 100))); b2.setBorder(BorderFactory.createLineBorder(new Color(20, 85, 100)));

        c.setLayout((LayoutManager)null);
        title.setBounds(500, 80, 500, 50);
        l1.setBounds(500, 160, 240, 30);
        box.setBounds(800, 160, 200, 30);
        l2.setBounds(500, 220, 200, 30);
        t1.setBounds(800, 220, 200, 30);
        b1.setBounds(550, 280, 180, 50);
        b2.setBounds(750, 280, 180, 50);
        c.add(title);
        c.add(l1);
        c.add(box);
        c.add(l2);
        c.add(t1);
        c.add(b1);
        c.add(b2);
c.setBackground(new Color(106, 185, 205));

        setVisible(true);
    setExtendedState( JFrame.MAXIMIZED_BOTH);
     setLocationRelativeTo((Component)null);
      setDefaultCloseOperation(EXIT_ON_CLOSE);
   setTitle("Profile Settings");
    }


    public static void main(String[] args) {
        new ProfileSettings("username");
    }
}