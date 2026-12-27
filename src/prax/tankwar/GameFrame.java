package prax.tankwar;

import javax.swing.*;

public class GameFrame extends JFrame {
    public GameFrame() {
        super("坦克大战 · Tank War");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
        Panel panel = new Panel();
        setContentPane(panel);
        setUndecorated(true);
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        pack();
        setLocationRelativeTo(null);
        setVisible(true);
        panel.start();
    }
}
