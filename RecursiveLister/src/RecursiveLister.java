import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.io.File;

public class RecursiveLister extends JFrame {
    private JTextArea area;

    public RecursiveLister() {
        setTitle("Recursive File Lister");
        setSize(600, 500);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        JLabel title = new JLabel("Recursive File Lister", SwingConstants.CENTER);
        add(title, BorderLayout.NORTH);

        area = new JTextArea();
        JScrollPane scroll = new JScrollPane(area);
        add(scroll, BorderLayout.CENTER);

        JPanel buttons = new JPanel();
        JButton start = new JButton("Start");
        JButton quit = new JButton("Quit");
        buttons.add(start);
        buttons.add(quit);
        add(buttons, BorderLayout.SOUTH);

        start.addActionListener(this::chooseFolder);
        quit.addActionListener(e -> System.exit(0));

        setVisible(true);
    }

    private void chooseFolder(ActionEvent e) {
        JFileChooser chooser = new JFileChooser();
        chooser.setFileSelectionMode(JFileChooser.DIRECTORIES_ONLY);
        int result = chooser.showOpenDialog(this);
        if (result == JFileChooser.APPROVE_OPTION) {
            area.setText("");
            File dir = chooser.getSelectedFile();
            listFiles(dir, "");
        }
    }

    private void listFiles(File file, String indent) {
        area.append(indent + file.getName() + "\n");
        if (file.isDirectory()) {
            File[] list = file.listFiles();
            if (list != null) {
                for (File f : list) {
                    listFiles(f, indent + "   ");
                }
            }
        }
    }

    public static void main(String[] args) {
        new RecursiveLister();
    }
}
