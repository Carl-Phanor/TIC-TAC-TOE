/**
 * @author Carl Phanor
 * @version 2-18-24
 */


import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class TTTPanel extends JPanel implements MouseListener {
    private final int row;
    private final int col;
    private final TTTWindow win;

    public TTTPanel(int row, int col, TTTWindow win) {
        this.row = row;
        this.col = col;
        this.win = win;
        setBackground(Color.WHITE);
        setPreferredSize(new Dimension(200, 200));
        addMouseListener(this);
    }

    @Override
    public void addNotify() {
        super.addNotify();
        getParent().validate();
        getParent().repaint();
    }

    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        drawLines(g);
        drawMark(g);
    }

    private void drawLines(Graphics g) {
        Graphics2D g2d = (Graphics2D) g;
        g2d.setColor(Color.BLACK);
        int width = getWidth();
        int height = getHeight();
        
        if (col < 2) {
            g2d.fillRect(width - 2, 0, 4, height);
        }
        if (row < 2) {
            g2d.fillRect(0, height - 2, width, 4);
        }
    }

    private void drawMark(Graphics g) {
        char mark = win.getMark(row, col);
        if (mark == 'X') {
            drawX(g);
        } else if (mark == 'O') {
            drawO(g);
        }
    }

    private void drawX(Graphics g) {
        Graphics2D g2d = (Graphics2D) g;
        g2d.setColor(Color.BLACK);
        int width = getWidth();
        int height = getHeight();
        g2d.drawLine(20, 20, width - 20, height - 20);
        g2d.drawLine(width - 20, 20, 20, height - 20);
    }

    private void drawO(Graphics g) {
        Graphics2D g2d = (Graphics2D) g;
        g2d.setColor(Color.BLACK);
        int width = getWidth();
        int margin = 40;
        int size = width - (2 * margin);
        g2d.drawOval(margin, margin, size, size);
    }

    @Override
    public void mouseEntered(MouseEvent e) {
        setBackground(Color.CYAN);
        repaint();
    }

    @Override
    public void mouseExited(MouseEvent e) {
        setBackground(Color.WHITE);
        repaint();
    }

    @Override
    public void mouseClicked(MouseEvent e) {
        char mark = win.getMark(row, col);
        if (mark == 'X' || mark == 'O') {
            return;
        }
        if (win.getWon()) {
            return;
        }
        win.setMark(row, col);
        repaint();
    }

    @Override
    public void mousePressed(MouseEvent e) {
    }       

    @Override
    public void mouseReleased(MouseEvent e) {
    }
}
