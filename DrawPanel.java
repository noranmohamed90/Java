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
import java.awt.event.*;
import java.util.ArrayList;


import java.util.*;

import java.awt.image.BufferedImage;
import javax.imageio.ImageIO;
import java.io.File;


public class DrawPanel extends JPanel {

    ArrayList<ShapeItem> shapes = new ArrayList<>();
    Stack<ShapeItem> undoStack = new Stack<>();

    BufferedImage loadedImage = null;

    int x1, y1, x2, y2;

    Color currentColor = Color.BLACK;
    String currentShape = "LINE";

    boolean filled = false;
    boolean dotted = false;
    boolean freeHand = false;
    boolean eraser = false;

    public DrawPanel() {
        setBackground(Color.WHITE);

        MouseAdapter ma = new MouseAdapter() {

            public void mousePressed(MouseEvent e) {
                x1 = e.getX();
                y1 = e.getY();
            }

            public void mouseDragged(MouseEvent e) {
                x2 = e.getX();
                y2 = e.getY();

                if (freeHand || eraser) {
                    Color c = eraser ? Color.WHITE : currentColor;

                    shapes.add(new ShapeItem(x1, y1, x2, y2, c, "LINE", false, false));
                    x1 = x2;
                    y1 = y2;
                }

                repaint();
            }

            public void mouseReleased(MouseEvent e) {
                if (!freeHand && !eraser) {
                    shapes.add(new ShapeItem(x1, y1, e.getX(), e.getY(),
                            currentColor, currentShape, filled, dotted));
                }
                repaint();
            }
        };

        addMouseListener(ma);
        addMouseMotionListener(ma);
    }

    public void undo() {
        if (!shapes.isEmpty()) {
            undoStack.push(shapes.remove(shapes.size() - 1));
            repaint();
        }
    }

    public void clearAll() {
        shapes.clear();
        loadedImage = null;
        repaint();
    }

    public void saveImage(File file) {
        BufferedImage image = new BufferedImage(getWidth(), getHeight(), BufferedImage.TYPE_INT_RGB);
        Graphics2D g2 = image.createGraphics();

        paint(g2);
        g2.dispose();

        try {
            ImageIO.write(image, "png", new File(file.getAbsolutePath() + ".png"));
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    public void loadImage(File file) {
        try {
            loadedImage = ImageIO.read(file);
            repaint();
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        if (loadedImage != null) {
            g.drawImage(loadedImage, 0, 0, this);
        }

        for (ShapeItem s : shapes) {
            s.draw((Graphics2D) g);
        }
    }
}