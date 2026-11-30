import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class BoardPanel extends JPanel {
    private static final int CELL_SIZE = 12;
    private final Board board;
    private boolean drawing;
    private Point previous;

    public BoardPanel(Board board) {
        this.board = board;
        setPreferredSize(new Dimension(board.getColumns() * CELL_SIZE, board.getRows() * CELL_SIZE));
        MouseAdapter mouse = new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                drawing = !SwingUtilities.isRightMouseButton(e);
                previous = e.getPoint();
                paintCell(previous);
                repaint();
            }

            @Override
            public void mouseDragged(MouseEvent e) {
                Point current = e.getPoint();
                int steps = Math.max(1, (int) previous.distance(current) / (CELL_SIZE / 2));
                for (int i = 1; i <= steps; i++) {
                    paintCell(new Point(previous.x + (current.x - previous.x) * i / steps,
                            previous.y + (current.y - previous.y) * i / steps));
                }
                previous = current;
                repaint();
            }
        };
        addMouseListener(mouse);
        addMouseMotionListener(mouse);
    }

    private void paintCell(Point p) {
        if (p.x < 0 || p.y < 0) return;
        int r = p.y / CELL_SIZE, c = p.x / CELL_SIZE;
        if (r < board.getRows() && c < board.getColumns()) {
            board.setCell(r, c, drawing);
        }}

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        for (int r = 0; r < board.getRows(); r++) {
            for (int c = 0; c < board.getColumns(); c++) {
                g.setColor(board.isAlive(r, c) ? Color.BLACK : Color.WHITE);
                g.fillRect(c * CELL_SIZE, r * CELL_SIZE, CELL_SIZE - 1, CELL_SIZE - 1);
            }
        }
    }
}