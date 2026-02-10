import javax.swing.*;
import java.awt.*;
import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.List;

/**
 * ShortLister: lets the user pick a text file and displays all short words (length < 5)
 * using the ShortWordFilter implementation.
 */
public class ShortLister {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                new ShortLister().showFileChooserAndListShortWords();
            } catch (Exception e) {
                e.printStackTrace();
                JOptionPane.showMessageDialog(null, "Unexpected error: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        });
    }

    private void showFileChooserAndListShortWords() {
        JFileChooser chooser = new JFileChooser();
        chooser.setDialogTitle("Choose file to list short words");
        int res = chooser.showOpenDialog(null);
        if (res != JFileChooser.APPROVE_OPTION) return;

        File file = chooser.getSelectedFile();
        if (file == null || !file.exists()) {
            JOptionPane.showMessageDialog(null, "No file selected or file does not exist.", "No file", JOptionPane.WARNING_MESSAGE);
            return;
        }

        List<String> shortWords;
        try {
            shortWords = extractShortWords(file, new ShortWordFilter());
        } catch (IOException e) {
            JOptionPane.showMessageDialog(null, "Failed to read file: " + e.getMessage(), "I/O Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        showWords(file.getName(), shortWords);
    }

    private List<String> extractShortWords(File file, ShortWordFilter filter) throws IOException {
        List<String> result = new ArrayList<>();
        // Read lines
        try (BufferedReader br = Files.newBufferedReader(file.toPath(), StandardCharsets.UTF_8)) {
            String line;
            while ((line = br.readLine()) != null) {
                // Split non-word character
                String[] tokens = line.split("\\W+");
                for (String t : tokens) {
                    if (t == null || t.isEmpty()) continue;
                    if (filter.accept(t)) {
                        result.add(t);
                    }
                }
            }
        }
        return result;
    }

    private void showWords(String title, List<String> words) {
        JFrame frame = new JFrame("Short words in: " + title);
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        JTextArea ta = new JTextArea();
        ta.setEditable(false);
        if (words.isEmpty()) {
            ta.setText("No short words (length < 5) found in the file.");
        } else {
            StringBuilder sb = new StringBuilder();
            int i = 1;
            for (String w : words) {
                sb.append(i++).append(". ").append(w).append('\n');
            }
            ta.setText(sb.toString());
        }
        JScrollPane sp = new JScrollPane(ta);
        sp.setPreferredSize(new Dimension(600, 400));
        frame.getContentPane().add(sp, BorderLayout.CENTER);
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}
