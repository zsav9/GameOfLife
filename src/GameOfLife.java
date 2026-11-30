
import javax.swing.*;
import java.awt.BorderLayout;
import java.io.IOException;
import java.nio.file.Path;

public class GameOfLife {
    private final Board board = new Board(50, 70);
    private final BoardPanel panel = new BoardPanel(board);
    private final JLabel counter = new JLabel("Generation: 0");
    private final JFrame frame = new JFrame("Game of Life");
    private final Timer timer = new Timer(100, e -> {
        board.nextGeneration();
        refresh();
    });

    private void refresh() {
        counter.setText("Generation: " + board.getGeneration());
        panel.repaint();
    }

    private JButton createButton(String text, Runnable action) {
        JButton button = new JButton(text);
        button.addActionListener(e -> action.run());
        return button;}

    private void handleFile(boolean saving) {
        timer.stop();
        JFileChooser chooser = new JFileChooser();
        int result = saving ? chooser.showSaveDialog(frame) : chooser.showOpenDialog(frame);
        if (result != JFileChooser.APPROVE_OPTION) return;

        Path path = chooser.getSelectedFile().toPath();
        if (saving && path.toFile().exists()
                && JOptionPane.showConfirmDialog(frame, "replace the file?", "confirm",
                JOptionPane.YES_NO_OPTION) != JOptionPane.YES_OPTION) return;
        try {
            if (saving) board.save(path);
            else board.load(path);
            refresh();
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(frame, "Error: " + ex.getMessage());
        }
    }

    private void show() {
        JPanel controls = new JPanel();
        controls.add(createButton("Start / Pause", () -> {
            if (timer.isRunning()) timer.stop();
            else timer.start();
        }));
        controls.add(createButton("Clear", () -> {
            timer.stop();
            board.clear();
            refresh();
        }));
        controls.add(createButton("Save", () -> handleFile(true)));
        controls.add(createButton("Load", () -> handleFile(false)));
        controls.add(counter);

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.add(panel, BorderLayout.CENTER);
        frame.add(controls, BorderLayout.SOUTH);
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    public static void main(String[] args) {
        java.util.Locale.setDefault(java.util.Locale.ENGLISH);
        JComponent.setDefaultLocale(java.util.Locale.ENGLISH);
        SwingUtilities.invokeLater(() -> new GameOfLife().show());
    }
}