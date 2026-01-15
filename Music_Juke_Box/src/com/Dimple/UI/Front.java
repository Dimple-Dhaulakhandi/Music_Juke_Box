package com.Dimple.UI;
import java.awt.*;
import javax.swing.*;

public class Front extends JWindow{
    JProgressBar ProgressBar;
    Front(){
        setSize(900,700);
        // setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        getContentPane().setBackground(Color.BLACK);
        

        //bgimage
        ImageIcon gif = new ImageIcon(getClass().getResource("/Images/Music_icon.gif"));
        JLabel lb = new JLabel(gif);
        getContentPane().add(lb, BorderLayout.CENTER);

        //progress bar
        ProgressBar = new JProgressBar(1, 100);
        ProgressBar.setStringPainted(true);
        this.getContentPane().add(ProgressBar, BorderLayout.SOUTH);
        LoadProgress();
    }

    //load progress
    Timer timer;
    void LoadProgress(){
        timer = new Timer(10, e->{
            int val = ProgressBar.getValue();
            if(val<100){
                ProgressBar.setValue(val+1);
            }
            else{
                timer.stop();
                dispose();
                Dashboard lg = new Dashboard();
                 lg.setVisible(true);
            }
        });
        timer.start();
    }



    public static void main(String[] args) {
        Front splash = new Front();
        splash.setVisible(true);
    }
}