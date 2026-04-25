import javax.swing.*;
import java.awt.*;
import java.io.File;
public class RecursiveFileLister extends JFrame {
    JTextArea textArea = new JTextArea(250,250);
    JScrollPane scrollPane = new JScrollPane(textArea);
    public RecursiveFileLister() {
       setTitle("File Lister");
       setSize(450,450);
       setDefaultCloseOperation(EXIT_ON_CLOSE);
       setLayout(new BorderLayout());

        // Title Panel
        JPanel titlePnl = new JPanel();
        JLabel Title = new JLabel("Recusive File Lister");
        titlePnl.add(Title);
        add(titlePnl, BorderLayout.NORTH);

        //Scroll Pane
        add(scrollPane, BorderLayout.CENTER);

        //Button Panel
        JPanel btnPnl = new JPanel();
        JButton startBtn = new JButton("Start");
        JButton quitBtn = new JButton("Quit");
        btnPnl.add(startBtn);
        btnPnl.add(quitBtn);
        add(btnPnl, BorderLayout.SOUTH);

        startBtn.addActionListener(e -> chooser());
        quitBtn.addActionListener(e -> System.exit(0));
    }

    private void chooser(){
        JFileChooser chooser = new JFileChooser();
        chooser.setFileSelectionMode(JFileChooser.DIRECTORIES_ONLY);
        int result = chooser.showOpenDialog(this);
        if (result == JFileChooser.APPROVE_OPTION){
            textArea.setText("");
            recursive(chooser.getSelectedFile(), "");
        }
    }

    private void recursive(File dir, String indent){
        File[] files = dir.listFiles();
        if (files == null) return;
        for (File file : files){
            if (file.isDirectory()){
                textArea.append(indent + "[DIR] " + file.getName() + "\n");
                recursive(file, indent + "    ");
            }else{
                textArea.append(indent + "[FILE] " + file.getName() + "\n");
            }
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            RecursiveFileLister frame = new RecursiveFileLister();
            frame.setVisible(true);
        });
    }
}
