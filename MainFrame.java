/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.javapoject;

/**
 *
 * @author DELL
 */
import javax.swing.*;
import java.awt.*;

import java.io.File;

public class MainFrame extends JFrame {

    DrawPanel drawPanel = new DrawPanel();

    public MainFrame() {
        setTitle("Paint Brush");
        setSize(900, 600);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JPanel top = new JPanel();

        // Colors
        JButton red = new JButton("Red");
        JButton green = new JButton("Green");
        JButton blue = new JButton("Blue");
        

        red.addActionListener(e -> drawPanel.currentColor = Color.RED);
        green.addActionListener(e -> drawPanel.currentColor = Color.GREEN);
        blue.addActionListener(e -> drawPanel.currentColor = Color.BLUE);

        // Shapes
        JButton rect = new JButton("Rectangle");
        JButton oval = new JButton("Oval");
        JButton line = new JButton("Line");

        rect.addActionListener(e -> {
            drawPanel.currentShape = "RECT";
            drawPanel.freeHand = false;
            drawPanel.eraser = false;
        });

        oval.addActionListener(e -> {
            drawPanel.currentShape = "OVAL";
            drawPanel.freeHand = false;
            drawPanel.eraser = false;
        });

        line.addActionListener(e -> {
            drawPanel.currentShape = "LINE";
            drawPanel.freeHand = false;
            drawPanel.eraser = false;
        });

        JButton free = new JButton("Free Hand");
        free.addActionListener(e -> {
            drawPanel.freeHand = true;
            drawPanel.eraser = false;
        });

        JButton eraser = new JButton("Eraser");
        eraser.addActionListener(e -> {
            drawPanel.eraser = true;
            drawPanel.freeHand = false;
        });

       
        JButton clear = new JButton("Clear All");
        clear.addActionListener(e -> drawPanel.clearAll());

        JButton undo = new JButton("Undo");
        undo.addActionListener(e -> drawPanel.undo());

        JButton save = new JButton("Save");
        save.addActionListener(e -> {
            JFileChooser fileChooser = new JFileChooser();
            if (fileChooser.showSaveDialog(null) == JFileChooser.APPROVE_OPTION) {
                File file = fileChooser.getSelectedFile();
                drawPanel.saveImage(file);
            }
        });

        // Open
        JButton open = new JButton("Open");
        open.addActionListener(e -> {
            JFileChooser fileChooser = new JFileChooser();
            if (fileChooser.showOpenDialog(null) == JFileChooser.APPROVE_OPTION) {
                File file = fileChooser.getSelectedFile();
                drawPanel.loadImage(file);
            }
        });

        // Checkboxes
        JCheckBox dotted = new JCheckBox("Dotted");
        JCheckBox filled = new JCheckBox("Filled");

        dotted.addActionListener(e -> drawPanel.dotted = dotted.isSelected());
        filled.addActionListener(e -> drawPanel.filled = filled.isSelected());

        // Add to panel
        top.add(red);
        top.add(green);
        top.add(blue);
        top.add(rect);
        top.add(oval);
        top.add(line);
        top.add(free);
        top.add(eraser);
        top.add(clear);
        top.add(undo);
        top.add(save);
        top.add(open);
        top.add(dotted);
        top.add(filled);

        add(top, BorderLayout.NORTH);
        add(drawPanel, BorderLayout.CENTER);

        setVisible(true);
    }

   
}