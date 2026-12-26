import javax.swing.*;
import java.awt.*;
import java.util.List;

/** Swing interface for adding, finding and listing employees stored in a binary search tree. */
public class PersonnelApp extends JFrame {

    private final PersonnelTree tree = new PersonnelTree();
    private final JTextField idField = new JTextField();
    private final JTextField nameField = new JTextField();
    private final JTextField salaryField = new JTextField();
    private final JTextArea output = new JTextArea();
    private final JLabel status = new JLabel("Ready.");

    public PersonnelApp() {
        super("Personnel Records (Binary Search Tree)");
        setSize(800, 550);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JButton add = new JButton("Add employee");
        JButton find = new JButton("Find by number");
        JPanel form = new JPanel(new GridLayout(4, 2, 5, 5));
        form.setBorder(BorderFactory.createTitledBorder("Employee"));
        form.add(new JLabel("Number:"));
        form.add(idField);
        form.add(new JLabel("Name:"));
        form.add(nameField);
        form.add(new JLabel("Salary:"));
        form.add(salaryField);
        form.add(add);
        form.add(find);

        output.setEditable(false);
        output.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 14));

        JPanel traversals = new JPanel();
        addTraversal(traversals, "In-order", () -> tree.inOrder());
        addTraversal(traversals, "Pre-order", () -> tree.preOrder());
        addTraversal(traversals, "Post-order", () -> tree.postOrder());
        addTraversal(traversals, "Level-order", () -> tree.levelOrder());
        JPanel bottom = new JPanel(new BorderLayout());
        bottom.add(traversals, BorderLayout.CENTER);
        bottom.add(status, BorderLayout.SOUTH);

        add(form, BorderLayout.NORTH);
        add(new JScrollPane(output), BorderLayout.CENTER);
        add(bottom, BorderLayout.SOUTH);

        add.addActionListener(e -> addEmployee());
        find.addActionListener(e -> findEmployee());
    }

    private void addTraversal(JPanel panel, String name,
                              java.util.function.Supplier<List<PersonnelTree.Employee>> traversal) {
        JButton button = new JButton(name);
        button.addActionListener(e -> {
            StringBuilder sb = new StringBuilder(name + "\n");
            for (PersonnelTree.Employee employee : traversal.get()) sb.append(employee).append('\n');
            output.setText(sb.toString());
        });
        panel.add(button);
    }

    private void addEmployee() {
        try {
            int id = Integer.parseInt(idField.getText().trim());
            int salary = Integer.parseInt(salaryField.getText().trim());
            String name = nameField.getText().trim();
            if (tree.add(id, name, salary)) {
                status.setText("Added " + name);
                idField.setText("");
                nameField.setText("");
                salaryField.setText("");
            } else {
                status.setText("Number " + id + " is already used.");
            }
        } catch (NumberFormatException ex) {
            status.setText("Number and salary must be whole numbers.");
        }
    }

    private void findEmployee() {
        try {
            PersonnelTree.Employee found = tree.find(Integer.parseInt(idField.getText().trim()));
            output.setText(found == null ? "No employee with that number." : found.toString());
        } catch (NumberFormatException ex) {
            status.setText("Enter a number to search for.");
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new PersonnelApp().setVisible(true));
    }
}
