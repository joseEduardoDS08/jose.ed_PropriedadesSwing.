import javax.swing.JFrame;
import javax.swing.JPanel;
import java.awt.Color;
import javax.swing.border.Border;
import javax.swing.BorderFactory;
import javax.swing.JButton;

public class ex1 {
    public static void main(String[] args) {
        JFrame frame = new JFrame("painel de controle");
        frame.setSize(800, 600);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
        
        JPanel panel = new JPanel();
        frame.add(panel);
        panel.setBackground(Color.GREEN);
        Border border = BorderFactory.createTitledBorder("Painel de controle");
        panel.setBorder(border);

        JButton botao = new JButton("clique aqui");
        panel.add(botao);
        frame.setSize(400, 300);
        botao.setBackground(Color.YELLOW);
    }
}
