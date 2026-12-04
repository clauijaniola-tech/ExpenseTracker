import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.text.DecimalFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Main extends JFrame {

    private Tracker   tracker;
    private FormPanel form;
    private ListPanel list;
    private JLabel    totalLbl;
    private JLabel    countLbl;
    private JLabel    statusLbl;

    private static final DecimalFormat FMT = new DecimalFormat("#,##0.00");

    public Main() {
        tracker = new Tracker();

        setTitle("Expense Tracker");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(980, 650);
        setMinimumSize(new Dimension(860, 540));
        setLocationRelativeTo(null);

        JPanel root = new JPanel(new BorderLayout());
        root.setBackground(Theme.BG_MAIN);
        setContentPane(root);

        root.add(buildHeader(), BorderLayout.NORTH);
        root.add(buildCenter(), BorderLayout.CENTER);
        root.add(buildStatus(), BorderLayout.SOUTH);

        hookButtons();
        refresh();
        setVisible(true);
    }

    // ── Header ────────────────────────────────────────────────────────────────
    private JPanel buildHeader() {
        JPanel hdr = new JPanel(new BorderLayout());
        hdr.setBackground(Theme.BG_HEADER);
        hdr.setBorder(new EmptyBorder(18, 28, 18, 28));

        // Left — title
        JPanel left = new JPanel();
        left.setLayout(new BoxLayout(left, BoxLayout.Y_AXIS));
        left.setBackground(Theme.BG_HEADER);
        JLabel title = new JLabel("Expense Tracker");
        title.setFont(Theme.F_TITLE);
        title.setForeground(Color.WHITE);
        JLabel sub = new JLabel("Track your daily spending");
        sub.setFont(Theme.F_SMALL);
        sub.setForeground(new Color(200, 240, 200));
        left.add(title);
        left.add(Box.createVerticalStrut(4));
        left.add(sub);

        // Right — total box
        JPanel box = new JPanel();
        box.setLayout(new BoxLayout(box, BoxLayout.Y_AXIS));
        box.setBackground(Theme.GREEN_DARK);
        box.setBorder(new EmptyBorder(12, 28, 12, 28));
        JLabel cap = new JLabel("TOTAL SPENT");
        cap.setFont(new Font("Segoe UI", Font.BOLD, 10));
        cap.setForeground(new Color(200, 240, 200));
        cap.setAlignmentX(CENTER_ALIGNMENT);
        totalLbl = new JLabel("PHP 0.00");
        totalLbl.setFont(Theme.F_TOTAL);
        totalLbl.setForeground(Color.WHITE);
        totalLbl.setAlignmentX(CENTER_ALIGNMENT);
        countLbl = new JLabel("0 entries");
        countLbl.setFont(Theme.F_SMALL);
        countLbl.setForeground(new Color(200, 240, 200));
        countLbl.setAlignmentX(CENTER_ALIGNMENT);
        box.add(cap);
        box.add(Box.createVerticalStrut(4));
        box.add(totalLbl);
        box.add(countLbl);

        hdr.add(left, BorderLayout.WEST);
        hdr.add(box,  BorderLayout.EAST);
        return hdr;
    }

    // ── Center ────────────────────────────────────────────────────────────────
    private JPanel buildCenter() {
        form = new FormPanel();
        list = new ListPanel();
        JPanel c = new JPanel(new BorderLayout(0, 12));
        c.setBackground(Theme.BG_MAIN);
        c.setBorder(new EmptyBorder(16, 24, 16, 24));
        c.add(form, BorderLayout.NORTH);
        c.add(list, BorderLayout.CENTER);
        return c;
    }

    // ── Status Bar ────────────────────────────────────────────────────────────
    private JPanel buildStatus() {
        JPanel bar = new JPanel(new BorderLayout());
        bar.setBackground(new Color(240, 240, 240));
        bar.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createMatteBorder(1, 0, 0, 0, Theme.BORDER),
            new EmptyBorder(6, 20, 6, 20)
        ));
        statusLbl = new JLabel("Ready  —  fill in the form and click Add.");
        statusLbl.setFont(Theme.F_SMALL);
        statusLbl.setForeground(Theme.TXT_GRAY);
        JLabel ver = new JLabel("Java Swing  |  OOP");
        ver.setFont(Theme.F_SMALL);
        ver.setForeground(Theme.TXT_GRAY);
        bar.add(statusLbl, BorderLayout.WEST);
        bar.add(ver,       BorderLayout.EAST);
        return bar;
    }

    // ── Hook Buttons ──────────────────────────────────────────────────────────
    private void hookButtons() {
        form.getAddBtn().addActionListener(e -> addItem());
        form.getClearBtn().addActionListener(e -> form.reset());
        form.getAmtField().addActionListener(e -> addItem());
        list.getDelBtn().addActionListener(e -> deleteItems());
        list.getClearBtn().addActionListener(e -> clearAll());
    }

    // ── Add ───────────────────────────────────────────────────────────────────
    private void addItem() {
        String amtTxt = form.getAmt();

        if (amtTxt.isEmpty() || amtTxt.equals("0.00")) {
            showErr("Please enter an amount.");
            return;
        }

        double amt;
        try {
            amt = Double.parseDouble(amtTxt.replaceAll("[^\\d.]", ""));
            if (amt <= 0) throw new NumberFormatException();
        } catch (NumberFormatException ex) {
            showErr("Amount must be a positive number. Example: 150.00");
            form.getAmtField().selectAll();
            form.getAmtField().requestFocus();
            return;
        }

        String cat  = form.getCat();
        String desc = form.getDesc();
        String date = form.getDate();

        if (desc.isEmpty() || desc.equals("e.g. Lunch, Fare, Groceries...")) desc = "—";
        if (date.isEmpty()) date = LocalDate.now()
                .format(DateTimeFormatter.ofPattern("MM/dd/yyyy"));

        Item item = new Item(amt, cat, desc, date);
        tracker.add(item);

        list.addRow(new Object[]{
            tracker.count(),
            item.getDate(),
            item.getCategory(),
            item.getDescription(),
            FMT.format(item.getAmount())
        });

        refresh();
        form.reset();
        list.scrollToLast();
        status("Added:  " + cat + "  —  PHP " + FMT.format(amt));
    }

    // ── Delete ────────────────────────────────────────────────────────────────
    private void deleteItems() {
        int[] rows = list.selected();
        if (rows.length == 0) { showErr("Select a row first."); return; }

        int ok = JOptionPane.showConfirmDialog(this,
            "Delete " + rows.length + " record(s)?",
            "Confirm", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);
        if (ok != JOptionPane.YES_OPTION) return;

        for (int i = rows.length - 1; i >= 0; i--) {
            tracker.remove(rows[i]);
            list.removeRow(rows[i]);
        }
        list.renumber();
        refresh();
        status("Deleted " + rows.length + " record(s).");
    }

    // ── Clear All ─────────────────────────────────────────────────────────────
    private void clearAll() {
        if (tracker.count() == 0) return;
        int ok = JOptionPane.showConfirmDialog(this,
            "Clear ALL " + tracker.count() + " records?",
            "Clear All", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);
        if (ok != JOptionPane.YES_OPTION) return;
        tracker.clear();
        list.clearRows();
        refresh();
        status("All records cleared.");
    }

    // ── Refresh totals ────────────────────────────────────────────────────────
    private void refresh() {
        totalLbl.setText("PHP " + FMT.format(tracker.total()));
        int n = tracker.count();
        countLbl.setText(n + (n == 1 ? " entry" : " entries"));
    }

    private void showErr(String msg) {
        status("Error: " + msg);
        JOptionPane.showMessageDialog(this, msg, "Error", JOptionPane.ERROR_MESSAGE);
    }

    private void status(String msg) { statusLbl.setText(msg); }

    // ── Main — run this file ──────────────────────────────────────────────────
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Main());
    }
}
