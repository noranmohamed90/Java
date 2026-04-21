/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.javapoject;

/**
 *
 * @author DELL
 */
import java.awt.*;



public class ShapeItem {
    int x1, y1, x2, y2;
    Color color;
    String type;
    boolean filled;
    boolean dotted;

    public ShapeItem(int x1, int y1, int x2, int y2, Color color, String type, boolean filled, boolean dotted) {
        this.x1 = x1;
        this.y1 = y1;
        this.x2 = x2;
        this.y2 = y2;
        this.color = color;
        this.type = type;
        this.filled = filled;
        this.dotted = dotted;
    }

    public void draw(Graphics2D g) {
        g.setColor(color);

        if (dotted) {
            float[] dash = {10};
            g.setStroke(new BasicStroke(2, BasicStroke.CAP_BUTT,
                    BasicStroke.JOIN_BEVEL, 0, dash, 0));
        } else {
            g.setStroke(new BasicStroke(2));
        }

        int w = Math.abs(x2 - x1);
        int h = Math.abs(y2 - y1);
        int x = Math.min(x1, x2);
        int y = Math.min(y1, y2);

        switch (type) {
            case "RECT":
                if (filled)
                    g.fillRect(x, y, w, h);
                else
                    g.drawRect(x, y, w, h);
                break;

            case "OVAL":
                if (filled)
                    g.fillOval(x, y, w, h);
                else
                    g.drawOval(x, y, w, h);
                break;

            case "LINE":
                g.drawLine(x1, y1, x2, y2);
                break;
        }
    }
}