//import javax.swing.*;
//import java.awt.*;
//import java.sql.*;
//
//class SeeLostItems extends JFrame {
//    JPanel cardsPanel;
//    JScrollPane scrollPane;
//
//    SeeLostItems(String username) {
//        setTitle("Reported Lost Items");
//        setExtendedState(JFrame.MAXIMIZED_BOTH);
//        setDefaultCloseOperation(EXIT_ON_CLOSE);
//        getContentPane().setBackground(new Color(122, 201, 221));
//        setLayout(null);
//
//        JLabel title = new JLabel("Reported Lost Items", JLabel.CENTER);
//        title.setFont(new Font("Futura", Font.BOLD, 36));
//        title.setBounds(520, 30, 400, 50);
//        add(title);
//
//        // Back Button
//        JButton backButton = new JButton("Back");
//        backButton.setFont(new Font("Calibri", Font.BOLD, 18));
//        backButton.setBounds(20, 30, 100, 35);
//        backButton.setBackground(new Color(41, 112, 131));
//        backButton.setForeground(Color.WHITE);
//        backButton.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
//        backButton.setFocusPainted(false);
//        backButton.setBorder(BorderFactory.createLineBorder(new Color(20, 85, 100)));
//        backButton.addActionListener(e -> {
//            new HomePage(username);
//            dispose();
//        });
//        add(backButton);
//
//        JLabel filterLabel = new JLabel("Filter By-");
//        filterLabel.setFont(new Font("Calibri", Font.BOLD, 22));
//        filterLabel.setForeground(Color.RED);
//        filterLabel.setBounds(670, 90, 200, 30);
//        add(filterLabel);
//
//        JButton electronicsBtn = createFilterButton("Electronics", 350);
//        JButton accessoriesBtn = createFilterButton("Accessories", 530);
//        JButton documentBtn = createFilterButton("Document", 710);
//        JButton removeFiltersBtn = createFilterButton("Remove Filters", 890);
//
//        add(electronicsBtn);
//        add(accessoriesBtn);
//        add(documentBtn);
//        add(removeFiltersBtn);
//
//        cardsPanel = new JPanel();
//        cardsPanel.setLayout(new FlowLayout(FlowLayout.LEFT, 20, 20));
//        cardsPanel.setBackground(new Color(122, 201, 221));
//
//        JPanel scrollContainer = new JPanel(new BorderLayout());
//        scrollContainer.add(cardsPanel, BorderLayout.CENTER);
//
//        scrollPane = new JScrollPane(scrollContainer);
//        scrollPane.setBounds(200, 180, 1100, 480);
//        scrollPane.setBorder(null);
//        scrollPane.getVerticalScrollBar().setUnitIncrement(16);
//        scrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
//        add(scrollPane);
//
//        electronicsBtn.addActionListener(e -> loadItemsFromDatabase("Electronics"));
//        accessoriesBtn.addActionListener(e -> loadItemsFromDatabase("Accessories"));
//        documentBtn.addActionListener(e -> loadItemsFromDatabase("Document"));
//        removeFiltersBtn.addActionListener(e -> loadItemsFromDatabase(null));
//
//        loadItemsFromDatabase(null);
//
//        setVisible(true);
//    }
//
//    JButton createFilterButton(String label, int x) {
//        JButton btn = new JButton(label);
//        btn.setFont(new Font("Calibri", Font.BOLD, 18));
//        btn.setBounds(x, 130, 160, 40);
//        btn.setBackground(new Color(41, 112, 131));
//        btn.setForeground(Color.WHITE);
//        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
//        btn.setFocusPainted(false);
//        btn.setBorder(BorderFactory.createLineBorder(new Color(20, 85, 100)));
//        return btn;
//    }
//
//    void loadItemsFromDatabase(String categoryFilter) {
//        cardsPanel.removeAll();
//        String url = "jdbc:mysql://localhost:3306/LostAndFound";
//
//        try (Connection con = DriverManager.getConnection(url, "root", "Krisha@1301")) {
//            String sql = "SELECT * FROM reports WHERE role = 'lost'";
//            if (categoryFilter != null) {
//                sql += " AND item_type = ?";
//            }
//
//            PreparedStatement pst = con.prepareStatement(sql);
//            if (categoryFilter != null) {
//                pst.setString(1, categoryFilter);
//            }
//
//            ResultSet rs = pst.executeQuery();
//            while (rs.next()) {
//                String name = rs.getString("item_name");
//                String location = rs.getString("location");
//                String image = "C:\\Users\\Admin\\Pictures\\myphoto.jfif"; // Replace with actual image paths
//                int id=rs.getInt("id");
//                cardsPanel.add(createProductCard(name, image, location,id));
//            }
//
//            cardsPanel.revalidate();
//            cardsPanel.repaint();
//        } catch (Exception e) {
//            JOptionPane.showMessageDialog(null, e.getMessage());
//        }
//    }
//
//    JPanel createProductCard(String name, String imagePath, String location,int id) {
//        JPanel card = new JPanel(null);
//        card.setPreferredSize(new Dimension(250, 350));
//        card.setBackground(Color.WHITE);
//        card.setBorder(BorderFactory.createLineBorder(new Color(200, 200, 200), 1));
//
//        JLabel imgLabel;
//        try {
//            ImageIcon icon = new ImageIcon(imagePath);
//            Image img = icon.getImage().getScaledInstance(160, 160, Image.SCALE_SMOOTH);
//            imgLabel = new JLabel(new ImageIcon(img));
//        } catch (Exception e) {
//            imgLabel = new JLabel("No Image");
//        }
//        imgLabel.setBounds(45, 10, 160, 160);
//        card.add(imgLabel);
//
//        JLabel nameLabel = new JLabel("<html><center><b>" + name + "</b></center></html>");
//        nameLabel.setBounds(20, 180, 210, 30);
//        nameLabel.setHorizontalAlignment(JLabel.CENTER);
//        nameLabel.setForeground(new Color(2, 31, 40));
//        nameLabel.setFont(new Font("Calibri", Font.BOLD, 20));
//        card.add(nameLabel);
//
//        JLabel locLabel = new JLabel("<html><center>Location:- " + location + "</center></html>");
//        locLabel.setBounds(20, 210, 210, 50);
//        locLabel.setHorizontalAlignment(JLabel.CENTER);
//        locLabel.setFont(new Font("Calibri", Font.PLAIN, 18));
//        locLabel.setForeground(Color.BLACK);
//        card.add(locLabel);
//
//        JButton viewBtn = new JButton("Details");
//        viewBtn.setBounds(20, 280, 100, 40);
//        viewBtn.setBackground(new Color(41, 112, 131));
//        viewBtn.setForeground(Color.WHITE);
//        viewBtn.setFont(new Font("Calibri", Font.BOLD, 18));
//        viewBtn.setFocusPainted(false);
//        viewBtn.addActionListener(e -> {
//            JOptionPane.showMessageDialog(null, "Item: " + name + "\nLocation: " + location);
//        });
//        card.add(viewBtn);
//
//        JButton DeleteBtn = new JButton("Delete");
//        DeleteBtn.setBounds(130, 280, 100, 40);
//        DeleteBtn.setBackground(Color.red);
//        DeleteBtn.setForeground(Color.WHITE);
//        DeleteBtn.setFont(new Font("Calibri", Font.BOLD, 18));
//        DeleteBtn.setFocusPainted(false);
//        card.add(DeleteBtn);
//
//        DeleteBtn.addActionListener(
//                a->
//                {
//                    String url = "jdbc:mysql://localhost:3306/LostAndFound";
//
//                    try (Connection con = DriverManager.getConnection(url, "root", "Krisha@1301")) {
//                        String sql = "DELETE FROM reports WHERE id = ?";
//                        {
//try(PreparedStatement pst= con.prepareStatement(sql))
//{
//    pst.setInt(1, id);
//    pst.executeUpdate();
//    JOptionPane.showMessageDialog(null,"Deleted Successful");
//    dispose();
//}
//                        }
//                    } catch (Exception e) {
//                        JOptionPane.showMessageDialog(null, e.getMessage());
//                    }
//                }
//        );
//
//        return card;
//    }
//
//    public static void main(String[] args) {
//        new SeeLostItems("username");
//    }
//}
