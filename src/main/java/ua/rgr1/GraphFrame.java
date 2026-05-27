package ua.rgr1;

import javax.swing.JFrame;

/**
 * Вікно для відображення графіка функції.
 */
public class GraphFrame extends JFrame {

    public GraphFrame(Function function) {
        setTitle("Графік функції: " + function.getFormula());
        setSize(900, 650);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        add(new GraphPanel(function));
        setVisible(true);
    }
}
