import javax.swing.*;
import javax.swing.border.*;
import javax.swing.table.*;
import java.awt.*;

public class ListPanel extends JPanel {

    private DefaultTableModel model;
    private JTable            table;
    private JButton           delBtn;
    private JButton           clearBtn;

    public ListPanel() {
        setBackground(Color.WHITE);
        setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(Theme.BORDER, 1),
            new EmptyBorder(14, 18, 14, 18)
        ));
        setLayout(new BorderLayout(0, 10));
        add(buildTop(),   BorderLayout.NORTH);
        add(buildTable(), BorderLayout.CENTER);
    }

    private JPanel buildTop() {
        JPanel top = new JPanel(new BorderLayout());
        top.setBackground(Color.WHITE);

        JLabel title = new JLabel("EXPENSE RECORDS");
        title.setFont(new Font("Segoe UI", Font.BOLD, 12));
        title.setForeground(Theme.GREEN);

        JPanel btns = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 0));
        btns.setBackground(Color.WHITE);
        delBtn   = UI.makeBtn("Delete Selected", Theme.BTN_RED,  Color.WHITE);
        clearBtn = UI.makeBtn("Clear All",       Theme.BTN_GRAY, Color.WHITE);
        btns.add(clearBtn);
        btns.add(delBtn);

        top.add(title, BorderLayout.WEST);
        top.add(btns,  BorderLayout.EAST);
        return top;
    }

    private JScrollPane buildTable() {
        String[] cols = {"#", "Date", "Category", "Description", "Amount (PHP)"};
        model = new DefaultTableModel(cols, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };

        table = new JTable(model);

        // General style
        table.setFont(Theme.F_TEXT);
        table.setForeground(Theme.TXT_DARK);
        table.setBackground(Color.WHITE);
        table.setGridColor(Theme.DIVIDER);
        table.setRowHeight(36);
        table.setShowGrid(true);
        table.setIntercellSpacing(new Dimension(0, 1));
        table.setSelectionBackground(Theme.ROW_SEL);
        table.setSelectionForeground(Theme.GREEN_DARK);
        table.setFillsViewportHeight(true);

        // Header
        JTableHeader hdr = table.getTableHeader();
        hdr.setFont(new Font("Segoe UI", Font.BOLD, 12));
        hdr.setBackground(Theme.GREEN);
        hdr.setForeground(Color.WHITE);
        hdr.setPreferredSize(new Dimension(0, 38));
        hdr.setReorderingAllowed(false);

        // Column widths
        int[] w = {40, 110, 175, 280, 130};
        for (int i = 0; i < w.length; i++)
            table.getColumnModel().getColumn(i).setPreferredWidth(w[i]);

        // Amount column — green, bold, right aligned
        table.getColumnModel().getColumn(4).setCellRenderer(
            new DefaultTableCellRenderer() {
                @Override public Component getTableCellRendererComponent(
                        JTable t, Object v, boolean sel, boolean foc, int row, int col) {
                    super.getTableCellRendererComponent(t, v, sel, foc, row, col);
                    setHorizontalAlignment(SwingConstants.RIGHT);
                    setBorder(new EmptyBorder(0, 0, 0, 14));
                    setBackground(sel ? Theme.ROW_SEL : row%2==0 ? Theme.ROW_A : Theme.ROW_B);
                    setForeground(Theme.GREEN_DARK);
                    setFont(new Font("Segoe UI", Font.BOLD, 13));
                    return this;
                }
            }
        );

        // Other columns
        DefaultTableCellRenderer r = new DefaultTableCellRenderer() {
            @Override public Component getTableCellRendererComponent(
                    JTable t, Object v, boolean sel, boolean foc, int row, int col) {
                super.getTableCellRendererComponent(t, v, sel, foc, row, col);
                setBorder(new EmptyBorder(0, col==0 ? 12 : 10, 0, 8));
                setBackground(sel ? Theme.ROW_SEL : row%2==0 ? Theme.ROW_A : Theme.ROW_B);
                setForeground(col==0 ? Theme.TXT_GRAY : Theme.TXT_DARK);
                setFont(Theme.F_TEXT);
                return this;
            }
        };
        for (int i = 0; i < 4; i++)
            table.getColumnModel().getColumn(i).setCellRenderer(r);

        JScrollPane scroll = new JScrollPane(table);
        scroll.setBorder(BorderFactory.createLineBorder(Theme.BORDER, 1));
        return scroll;
    }

    public void    addRow(Object[] d)  { model.addRow(d); }
    public void    removeRow(int i)    { model.removeRow(i); }
    public void    clearRows()         { model.setRowCount(0); }
    public int[]   selected()          { return table.getSelectedRows(); }
    public JButton getDelBtn()         { return delBtn; }
    public JButton getClearBtn()       { return clearBtn; }

    public void renumber() {
        for (int i = 0; i < model.getRowCount(); i++)
            model.setValueAt(i + 1, i, 0);
    }

    public void scrollToLast() {
        int last = table.getRowCount() - 1;
        if (last >= 0)
            table.scrollRectToVisible(table.getCellRect(last, 0, true));
    }
}
