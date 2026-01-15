package com.Dimple.UI;
import java.awt.*;
import javax.swing.*;


public class Dashboard extends JFrame {

      private JPanel centerPanel;
    public Dashboard() {
        setTitle("Music Juke Box");
        setSize(900, 700);
        setResizable(false);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        //  TOP PANEL (Home + Search)
        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10));
        getContentPane().setBackground(getBgColor());
        topPanel.setBackground(getBgColor());

        //home button with icon
        ImageIcon homeIcon = new ImageIcon(getClass().getResource("/Images/home.jpg"));
        Image scaledImg = homeIcon.getImage().getScaledInstance(42, 35, Image.SCALE_SMOOTH);//home icon resized
        ImageIcon homeIconScaled = new ImageIcon(scaledImg);
       
        //home button
        JButton homeBtn = new JButton(homeIconScaled);
        homeBtn.setToolTipText("Home");
        homeBtn.setBorderPainted(false);
        homeBtn.setContentAreaFilled(false);
        homeBtn.addActionListener(e -> Home());

        
        // JTextField searchField = new JTextField(20);//search bar
        // JButton searchBtn = new JButton("Search");// seArch buTton

        // //foreground color
        // searchField.setForeground(Color.WHITE);
        // searchField.setBackground(getBgColor());
        // searchField.setCaretColor(Color.WHITE);
        
        // //serach butteon
        // searchBtn.setForeground(Color.WHITE);
        // searchBtn.setBackground(getBgColor());

        topPanel.add(homeBtn);
        // topPanel.add(searchField);
        // topPanel.add(searchBtn);

        add(topPanel, BorderLayout.NORTH);

        // LEFT PANEL (Playlist) 
        JPanel leftPanel = new JPanel();
        leftPanel.setBackground(getBgColor());//bg color
        leftPanel.setLayout(new BoxLayout(leftPanel, BoxLayout.Y_AXIS)); //border layout direction
        leftPanel.setPreferredSize(new Dimension(200, 0)); //border szie
        
        leftPanel.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(Color.WHITE),
            "Playlists",
            0, 0,
            new Font("Arial", Font.BOLD, 14),
            Color.WHITE
        )); //border title
        
         
    //playlist dropdowns
                                                                                
        JButton oldSongsBtn = createPlaylistButton("Old Songs");//old
        JButton englishSongsBtn = createPlaylistButton("English Songs");//english
       
        //action listener
        oldSongsBtn.addActionListener(e -> loadPlaylist("Old"));
        englishSongsBtn.addActionListener(e -> loadPlaylist("English"));

        

        leftPanel.add(oldSongsBtn);
        leftPanel.add(Box.createVerticalStrut(10));
        leftPanel.add(englishSongsBtn);

        add(leftPanel, BorderLayout.WEST);

        // margin
            leftPanel.add(Box.createVerticalStrut(12)); // space from top
            leftPanel.add(oldSongsBtn);
            leftPanel.add(Box.createVerticalStrut(19)); // space between buttons
            leftPanel.add(englishSongsBtn);

        //  CENter panel logo
        centerPanel = new JPanel(new BorderLayout());
        centerPanel.setBackground( new Color(18, 22, 36));

        ImageIcon gif = new ImageIcon(getClass().getResource("/Images/Music.gif"));
        JLabel musicLabel = new JLabel(gif);
        musicLabel.setHorizontalAlignment(JLabel.CENTER);

        centerPanel.add(musicLabel, BorderLayout.CENTER);
        add(centerPanel, BorderLayout.CENTER);


    
      
    }
    //playlist action
    private void loadPlaylist(String name) {
    centerPanel.removeAll();              // clear animation
    centerPanel.add(new PlaylistView(name), BorderLayout.CENTER);
    centerPanel.revalidate();
    centerPanel.repaint();
}

    //playlist button stricturw
    private JButton createPlaylistButton(String text) {
        JButton btn = new JButton(text);

        btn.setForeground(Color.WHITE);
        btn.setBackground(getBgColor());
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setContentAreaFilled(false);
        btn.setOpaque(true);
        btn.setFont(new Font("Serif", Font.BOLD, 15));
        btn.setAlignmentX(Component.CENTER_ALIGNMENT);
        btn.setMaximumSize(new Dimension(180, 40));

        return btn;
    }

    //background clour
    private Color getBgColor() {
    return new Color(18, 22, 36); 
}

    //home action listner
    private void Home() {
    centerPanel.removeAll();

    JLabel musicLabel = new JLabel(new ImageIcon(getClass().getResource("/Images/Music.gif")));
    musicLabel.setHorizontalAlignment(JLabel.CENTER);

    centerPanel.add(musicLabel, BorderLayout.CENTER);
    centerPanel.revalidate();
    centerPanel.repaint();
}



    public static void main(String[] args) {
        new Dashboard().setVisible(true);
    }
}

