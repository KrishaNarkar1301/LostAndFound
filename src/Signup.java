import javax.swing.*;
import javax.swing.border.TitledBorder;
import java.awt.*;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

class Signup extends JFrame {
    Signup() {
        setTitle("Signup");
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(null);

        Font f1 = new Font("Futura", Font.BOLD, 40);
        Font f2 = new Font("Futura", Font.PLAIN, 22);
        Font f3 = new Font("Futura", Font.PLAIN, 18);

        // Get screen dimensions
        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
        int screenWidth = screenSize.width;
        int screenHeight = screenSize.height;

        int halfWidth = screenWidth / 2;

        // LEFT PANEL
        JPanel left = new JPanel();

        left.setBounds(0, 0, halfWidth, screenHeight);
        left.setLayout(null);
        left.setBackground(Color.WHITE);

        JLabel l3 = new JLabel("SignUp", JLabel.CENTER);

        JTextField t1 = new JTextField();
        t1.setBorder(BorderFactory.createTitledBorder("Name"));

        JTextField t2 = new JTextField();
        t2.setBorder(BorderFactory.createTitledBorder("Username"));

        JPasswordField p1 = new JPasswordField();
        p1.setBorder((BorderFactory.createTitledBorder("Password")));

        JPasswordField p2 = new JPasswordField();
        p2.setBorder((BorderFactory.createTitledBorder("Confirm Password")));

        JTextField t3 = new JTextField();
        t3.setBorder(BorderFactory.createTitledBorder("Phone"));

        JTextField t4 = new JTextField();
        t4.setBorder(BorderFactory.createTitledBorder("Email"));


        JButton b2 = new JButton("SignUp");

        l3.setBounds(150, 150, 450, 60);
        t1.setBounds(230, 230, 300, 50);
        t2.setBounds(230, 300, 300, 50);
        p1.setBounds(230, 370, 300, 50);
        p2.setBounds(230, 440, 300, 50);
        t3.setBounds(230, 510, 300, 50);
        t4.setBounds(230, 580, 300, 50);
        b2.setBounds(280, 650, 180, 50);




        l3.setFont(f1);
        t1.setFont(f3);
        t2.setFont(f3);
        t3.setFont(f3);
        t4.setFont(f3);
        p1.setFont(f3);
        p2.setFont(f3);
        b2.setFont(f2);

        b2.setBackground(new Color(41, 112, 131));
        b2.setForeground(Color.white);
        b2.setFocusPainted(false);


        b2.setFocusPainted(false);
        b2.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        left.add(l3);
        left.add(t1);
        left.add(t2);
        left.add(p1);
        left.add(p2);
        left.add(t3);
        left.add(t4);
        left.add(b2);

        b2.addActionListener(
                a->
                {
                    if(t1.getText().isEmpty()  || new String(p1.getPassword()).isEmpty() || new String(p2.getPassword()).isEmpty() || t3.getText().isEmpty() || t4.getText().isEmpty())
                    {
JOptionPane.showMessageDialog(null,"Please Enter All Details");
return;
                    }
                    if(t2.getText().isEmpty())
                    {
                        JOptionPane.showMessageDialog(null,"Username cannot be empty");
                        return;
                    }
                    if( new String(p1.getPassword()).equals(new String(p2.getPassword())))
                    {
                        String url="jdbc:mysql://localhost:3306/LostAndFound";
                        try(Connection con= DriverManager.getConnection(url,"root","Krisha@1301"))
                        {
                            String sql="Insert into users(name,username,password,phone,email) values(?,?,?,?,?)";
                            try(PreparedStatement pst=con.prepareStatement(sql))
                            {
                                pst.setString(1,t1.getText());
                                pst.setString(2,t2.getText());
                                pst.setString(3,new String(p1.getPassword()));
                                pst.setString(4,t3.getText());
                                pst.setString(5,t4.getText());
                                pst.executeUpdate();
                                JOptionPane.showMessageDialog(null,"Account Created Successfully!");
                                new HomePage(t2.getText());
                                dispose();
                            }
                        } catch (Exception e) {
                            JOptionPane.showMessageDialog(null,e.getMessage());
                        }

                    }
                    else
                    {
                        JOptionPane.showMessageDialog(null,"Both Passwords Should Match");
                    }

                }
        );
        // RIGHT PANEL
        JPanel right = new JPanel();
        right.setBackground(new Color(122, 201, 221));

        right.setBounds(halfWidth, 0, halfWidth, screenHeight);
        right.setLayout(null);

        JLabel l1 = new JLabel("Welcome To Name", JLabel.CENTER);
        JLabel l2 = new JLabel("<html><center>Already Have An Account?<br>Please Login</br></center></html>", JLabel.CENTER);
        JButton b1 = new JButton("Login");

        l1.setFont(f2);
        l2.setFont(f3);
        b1.setFont(f2);

        l1.setBounds(150, 330, 450, 40);
        l2.setBounds(220, 380, 300, 60);
        b1.setBounds(280, 470, 180, 50);
        b1.setBackground(new Color(41, 112, 131));
        b1.setForeground(Color.white);
        b1.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        right.add(l1);
        right.add(l2);
        right.add(b1);


        b1.addActionListener(
                a->
                {
                    new Login();
                    dispose();
                }
        );
        // Add panels to frame
        Container c = getContentPane();
        c.add(left);
        c.add(right);



        setVisible(true);
    }

    public static void main(String[] args) {
        new Signup();
    }
}
