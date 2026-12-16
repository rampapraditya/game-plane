package pramedia;

import java.awt.BorderLayout;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.awt.event.WindowListener;
import javax.swing.JFrame;
import pramedia.component.PanelGame;

/**
 *
 * @author RAMPA
 */
public class Main extends JFrame {

    public Main() {
        init();
    }

    public void init() {
        setTitle("Java 2D Game");
        setSize(1280, 720);
        setLocationRelativeTo(null);
        setResizable(false);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        
        PanelGame pg = new PanelGame();
        add(pg);
        
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowOpened(WindowEvent e) {
                pg.start();
            }
            
        });
    }

    public static void main(String[] args) {
        Main main = new Main();
        main.setVisible(true);
    }

}
