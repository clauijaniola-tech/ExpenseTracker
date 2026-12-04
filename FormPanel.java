import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class FormPanel extends JPanel {

    private JTextField        amtField;
    private JComboBox<String> catCombo;
    private JTextField        descField;
    private JTextField        dateField;
    private JButton           addBtn;
    private JButton           clearBtn;

    public static final String[] CATS = {
        "Food & Dining",  "Transportation", "Housing & Rent",
        "Healthcare",     "Entertainment",  "Education",
        "Shopping",       "Utilities",      "Travel",    "Other"
    };

    public FormPanel() {
        setBackground(Color.WHITE);
        setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(Theme.BORDER, 1),
            new EmptyBorder(14, 18, 14, 18)
        ));
        setLayout(new BorderLayout(0, 10));

        JLabel title = new JLabel("ADD NEW EXPENSE");
        title.setFont(new Font("Segoe UI", Font.BOLD, 12));
        title.setForeground(Theme.GREEN);
        title.setBorder(new EmptyBorder(0, 0, 4, 0));
        add(title, BorderLayout.NORTH);
        add(buildRow(), BorderLayout.CENTER);
    }

    private JPanel buildRow() {
        JPanel row = new JPanel(new GridBagLayout());
        row.setBackground(Color.WHITE);
        GridBagConstraints gc = new GridBagConstraints();
        gc.fill   = GridBagConstraints.HORIZONTAL;
        gc.anchor = GridBagConstraints.WEST;
        gc.insets = new Insets(0, 0, 0, 12);

        // Amount
        gc.gridx = 0; gc.gridy = 0; gc.weightx = 0;
        row.add(UI.makeLabel("AMOUNT (PHP)"), gc);
        gc.gridy = 1; gc.weightx = 0.15;
        amtField = UI.makeField("0.00");
        row.add(amtField, gc);

        // Category
        gc.gridx = 1; gc.gridy = 0; gc.weightx = 0;
        row.add(UI.makeLabel("CATEGORY"), gc);
        gc.gridy = 1; gc.weightx = 0.25;
        catCombo = new JComboBox<>(CATS);
        UI.styleCombo(catCombo);
        row.add(catCombo, gc);

        // Description
        gc.gridx = 2; gc.gridy = 0; gc.weightx = 0;
        row.add(UI.makeLabel("DESCRIPTION"), gc);
        gc.gridy = 1; gc.weightx = 0.35;
        descField = UI.makeField("e.g. Lunch, Fare, Groceries...");
        row.add(descField, gc);

        // Date
        gc.gridx = 3; gc.gridy = 0; gc.weightx = 0;
        row.add(UI.makeLabel("DATE"), gc);
        gc.gridy = 1; gc.weightx = 0.15;
        String today = LocalDate.now().format(DateTimeFormatter.ofPattern("MM/dd/yyyy"));
        dateField = UI.makeField(today);
        dateField.setForeground(Theme.TXT_DARK);
        row.add(dateField, gc);

        // Buttons
        gc.gridx = 4; gc.gridy = 0; gc.weightx = 0;
        row.add(UI.makeLabel("ACTION"), gc);
        gc.gridy = 1; gc.weightx = 0.1;
        gc.insets = new Insets(0, 0, 0, 0);
        JPanel btns = new JPanel(new FlowLayout(FlowLayout.LEFT, 6, 0));
        btns.setBackground(Color.WHITE);
        addBtn   = UI.makeBtn("Add",   Theme.GREEN,    Color.WHITE);
        clearBtn = UI.makeBtn("Clear", Theme.BTN_GRAY, Color.WHITE);
        btns.add(addBtn);
        btns.add(clearBtn);
        row.add(btns, gc);

        return row;
    }

    public String     getAmt()       { return amtField.getText().trim(); }
    public String     getCat()       { return (String) catCombo.getSelectedItem(); }
    public String     getDesc()      { return descField.getText().trim(); }
    public String     getDate()      { return dateField.getText().trim(); }
    public JButton    getAddBtn()    { return addBtn; }
    public JButton    getClearBtn()  { return clearBtn; }
    public JTextField getAmtField()  { return amtField; }

    public void reset() {
        amtField.setText("");  amtField.setForeground(Theme.TXT_DARK);
        catCombo.setSelectedIndex(0);
        descField.setText(""); descField.setForeground(Theme.TXT_DARK);
        String today = LocalDate.now().format(DateTimeFormatter.ofPattern("MM/dd/yyyy"));
        dateField.setText(today); dateField.setForeground(Theme.TXT_DARK);
        amtField.requestFocus();
    }
}
