package com.Dimple.UI;

import java.awt.*;
import java.io.File;
import javax.sound.sampled.*;
import javax.swing.*;

public class PlaylistView extends JPanel {

    private JList<String> songList;
    private DefaultListModel<String> model;
    private Clip clip;

    public PlaylistView(String playlistName) {
        setLayout(new BorderLayout());
        setBackground(getBgColor());

        JLabel title = new JLabel(playlistName, SwingConstants.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 22));
        title.setForeground(Color.WHITE);
        add(title, BorderLayout.NORTH);

        model = new DefaultListModel<>();

        if (playlistName.equalsIgnoreCase("Old")) {
            model.addElement("Lag Ja Gale");
            model.addElement("Ajeeb Dastan");
            model.addElement("Mere Mehboob");
            model.addElement("Chaudhvin Ka Chand");
        } else {
            model.addElement("Golden Hour");
            // model.addElement("Let Me Down Slowly");
            model.addElement("Attention");
            // model.addElement("Shape of You");
        }

        songList = new JList<>(model);
        songList.setBackground(getBgColor());
        songList.setForeground(Color.WHITE);
        songList.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        songList.setSelectionBackground(new Color(70, 90, 140));
        songList.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));

        songList.addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                playSong(songList.getSelectedValue());
            }
        });

        JScrollPane scroll = new JScrollPane(songList);
        scroll.setBorder(BorderFactory.createEmptyBorder());
        scroll.getViewport().setBackground(getBgColor());

        add(scroll, BorderLayout.CENTER);

        JPanel controlPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10));
        controlPanel.setBackground(getBgColor());

        JButton playBtn = new JButton("▶ Play");
        JButton pauseBtn = new JButton("⏸ Pause");

        styleButton(playBtn);
        styleButton(pauseBtn);

        playBtn.addActionListener(e -> {
            if (clip != null) clip.start();
        });

        pauseBtn.addActionListener(e -> {
            if (clip != null) clip.stop();
        });

        controlPanel.add(playBtn);
        controlPanel.add(pauseBtn);

        add(controlPanel, BorderLayout.SOUTH);
    }

    private void playSong(String songName) {
    try {
        if (clip != null && clip.isOpen()) {
            clip.stop();
            clip.close();
        }

        String fileName = "";
        String basePath = "";

        // OLD SONGS
        if (songName.equals("Lag Ja Gale")) {
            fileName = "LagJaGale.wav";
            basePath = "C:/Users/dhaul/Desktop/Music_System/Songs/Old songs/";
        }
        else if (songName.equals("Ajeeb Dastan")) {
            fileName = "AjibDastanHaiYeh.wav";
            basePath = "C:/Users/dhaul/Desktop/Music_System/Songs/Old songs/";
        }
        else if (songName.equals("Mere Mehboob")) {
            fileName = "MereMehboobQayamatHogi.wav";
            basePath = "C:/Users/dhaul/Desktop/Music_System/Songs/Old songs/";
        }
        else if (songName.equals("Chaudhvin Ka Chand")) {
            fileName = "ChaudhvinKaChandHo.wav";
            basePath = "C:/Users/dhaul/Desktop/Music_System/Songs/Old songs/";
        }

        // ENGLISH SONGS
        else if (songName.equals("Attention")) {
            fileName = "Attention.wav";
            basePath = "C:/Users/dhaul/Desktop/Music_System/Songs/English songs/";
        }
        else if (songName.equals("Golden Hour")) {
            fileName = "GoldenHour.wav";
            basePath = "C:/Users/dhaul/Desktop/Music_System/Songs/English songs/";
        }

        String path = basePath + fileName;

        AudioInputStream audio = AudioSystem.getAudioInputStream(new File(path));
        clip = AudioSystem.getClip();
        clip.open(audio);
        clip.start();

    } catch (Exception e) {
        e.printStackTrace();
    }
}


    private void styleButton(JButton btn) {
        btn.setForeground(Color.WHITE);
        btn.setBackground(new Color(30, 40, 70));
        btn.setFocusPainted(false);
    }

    private Color getBgColor() {
        return new Color(18, 22, 36);
    }
}
