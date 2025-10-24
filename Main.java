import javax.swing.*;
import java.awt.*;

public class Main {
    public static void main(String[] args) {

        JFrame frame = new JFrame("Logowanie Użytkownika");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout(10, 10));

        JPanel topPnl = new JPanel(new FlowLayout(FlowLayout.CENTER));
        topPnl.setBackground(Color.BLUE);
        JLabel header = new JLabel("Panel Logowania");
        topPnl.add(header);

        frame.add(topPnl, BorderLayout.NORTH);

        JTextArea textArea = new JTextArea(10, 30);
        textArea.setBorder(BorderFactory.createLineBorder(Color.BLACK));
        frame.add(textArea, BorderLayout.CENTER);


        JPanel bottomPnl = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton loginBtn = new JButton("Zaloguj");
        JButton cancelBtn = new JButton("Anuluj");
        bottomPnl.add(loginBtn);
        bottomPnl.add(cancelBtn);


        frame.add(bottomPnl, BorderLayout.SOUTH);


        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}
