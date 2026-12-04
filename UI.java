import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.awt.event.*;

public class UI {

    public static JLabel makeLabel(String text) {
        JLabel l = new JLabel(text);
        l.setFont(Theme.F_LABEL);
        l.setForeground(Theme.TXT_GRAY);
        l.setBorder(new EmptyBorder(0, 2, 4, 0));
        return l;
    }

    public static JTextField makeField(String placeholder) {
        JTextField tf = new JTextField();
        tf.setFont(Theme.F_TEXT);
        tf.setForeground(Theme.TXT_GRAY);
        tf.setBackground(Theme.BG_INPUT);
        tf.setCaretColor(Theme.GREEN);
        tf.setText(placeholder);
        tf.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(Theme.BORDER, 1),
            new EmptyBorder(7, 10, 7, 10)
        ));
        tf.setPreferredSize(new Dimension(100, 36));

        tf.addFocusListener(new FocusAdapter() {
            @Override public void focusGained(FocusEvent e) {
                if (tf.getText().equals(placeholder)) {
                    tf.setText("");
                    tf.setForeground(Theme.TXT_DARK);
                }
                tf.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(Theme.BORDER_GR, 2),
                    new EmptyBorder(6, 9, 6, 9)
                ));
            }
            @Override public void focusLost(FocusEvent e) {
                if (tf.getText().isEmpty()) {
                    tf.setText(placeholder);
                    tf.setForeground(Theme.TXT_GRAY);
                }
                tf.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(Theme.BORDER, 1),
                    new EmptyBorder(7, 10, 7, 10)
                ));
            }
        });
        return tf;
    }

    public static JButton makeBtn(String text, Color bg, Color fg) {
        JButton btn = new JButton(text) {
            @Override protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                                    RenderingHints.VALUE_ANTIALIAS_ON);
                Color c = getModel().isPressed()  ? bg.darker()
                        : getModel().isRollover() ? bg.brighter() : bg;
                g2.setColor(c);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 8, 8);
                g2.dispose();
                super.paintComponent(g);
            }
        };
        btn.setFont(Theme.F_BTN);
        btn.setForeground(fg);
        btn.setOpaque(false);
        btn.setContentAreaFilled(false);
        btn.setBorderPainted(false);
        btn.setFocusPainted(false);
        btn.setBorder(new EmptyBorder(8, 18, 8, 18));
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        return btn;
    }

    public static void styleCombo(JComboBox<String> cb) {
        cb.setFont(Theme.F_TEXT);
        cb.setForeground(Theme.TXT_DARK);
        cb.setBackground(Theme.BG_INPUT);
        cb.setBorder(BorderFactory.createLineBorder(Theme.BORDER, 1));
        cb.setPreferredSize(new Dimension(100, 36));
        cb.setRenderer(new DefaultListCellRenderer() {
            @Override public Component getListCellRendererComponent(
                    JList<?> l, Object v, int i, boolean sel, boolean foc) {
                JLabel lbl = (JLabel) super.getListCellRendererComponent(l, v, i, sel, foc);
                lbl.setFont(Theme.F_TEXT);
                lbl.setBorder(new EmptyBorder(6, 10, 6, 10));
                lbl.setBackground(sel ? Theme.ROW_SEL   : Color.WHITE);
                lbl.setForeground(sel ? Theme.GREEN_DARK : Theme.TXT_DARK);
                return lbl;
            }
        });
    }
}
