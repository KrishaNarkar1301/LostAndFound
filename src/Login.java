import javax.swing.*;
import javax.swing.border.TitledBorder;
import java.awt.*;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

class Login extends JFrame {
    Login() {
        setTitle("Login");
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
        left.setBackground(new Color(106, 185, 205));
        left.setBounds(0, 0, halfWidth, screenHeight);
        left.setLayout(null);

        JLabel l1 = new JLabel("Welcome Back To Name", JLabel.CENTER);
        JLabel l2 = new JLabel("<html><center>Don't Have An Account?<br>Please SignUp</br></center></html>", JLabel.CENTER);
        JButton b1 = new JButton("SignUp");

        l1.setFont(f2);
        l2.setFont(f3);
        b1.setFont(f2);

        l1.setBounds(130, 320, 450, 40);
        l2.setBounds(200, 380, 300, 60);
        b1.setBounds(270, 470, 180, 50);
        b1.setBackground(new Color(41, 112, 131));
        b1.setForeground(Color.white);
        b1.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        left.add(l1);
        left.add(l2);
        left.add(b1);


        b1.addActionListener(
                a->
                {
                    new Signup();
                    dispose();
                }
        );

        // RIGHT PANEL
        JPanel right = new JPanel();
        right.setBackground(Color.WHITE);
        right.setBounds(halfWidth, 0, halfWidth, screenHeight);
        right.setLayout(null);

        JLabel l3 = new JLabel("Login", JLabel.CENTER);
        JTextField t1 = new JTextField();
        JPasswordField p1 = new JPasswordField();
        JButton b2 = new JButton("Login");

        l3.setBounds(150, 230, 450, 60);
        t1.setBounds(230, 310, 300, 50);
        p1.setBounds(230, 380, 300, 50);
        b2.setBounds(300, 470, 180, 50);


        t1.setBorder(BorderFactory.createTitledBorder("Username"));
        p1.setBorder((BorderFactory.createTitledBorder("Password")));

        l3.setFont(f1);
        t1.setFont(f3);
        p1.setFont(f3);
        b2.setFont(f2);

        b2.setBackground(new Color(41, 112, 131));
        b2.setForeground(Color.white);
        b2.setFocusPainted(false);


        b2.setFocusPainted(false);
        b2.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        right.add(l3);
        right.add(t1);
        right.add(p1);
        right.add(b2);

        b2.addActionListener(
                a->
                {
                    if(t1.getText().isEmpty()  || new String(p1.getPassword()).isEmpty() )
                    {
                        JOptionPane.showMessageDialog(null,"Please Enter All Details");
                        return;
                    }


                        String url="jdbc:mysql://localhost:3306/LostAndFound";
                        try(Connection con= DriverManager.getConnection(url,"root","Krisha@1301"))
                        {
                            String sql="Select * From users where username=? and password=?";
                            try(PreparedStatement pst=con.prepareStatement(sql))
                            {
                                pst.setString(1,t1.getText());
                                pst.setString(2,new String(p1.getPassword()));
                                ResultSet rs=pst.executeQuery();
                                if(rs.next())
                                {
                                    JOptionPane.showMessageDialog(null,"Login Successfull!");
                                    new HomePage(t1.getText());
                                    dispose();
                                }
                                else
                                {
                                    JOptionPane.showMessageDialog(null,"User Not Found");
                                    t1.setText("");
                                    p1.setText("");
                                }



                            }
                        } catch (Exception e) {
                            JOptionPane.showMessageDialog(null,e.getMessage());
                        }



                }
        );
        // Add panels to frame
        Container c = getContentPane();
        c.add(left);
        c.add(right);

        setVisible(true);
    }

    public static void main(String[] args) {
        new Login();
    }
}
