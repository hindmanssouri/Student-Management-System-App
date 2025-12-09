package sms.ui;

import sms.model.*;
import sms.persistence.PersistenceManager;
import sms.persistence.CsvManager;

import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.JTableHeader;
import java.awt.*;
import java.io.File;

/**
 * Main application window for the Student Management System.
 * Shows the JTable, menu bar, and handles adding/editing/deleting students.
 */
public class MainFrame extends JFrame {

    private StudentRepository repository = new StudentRepository();

    private StudentTableModel tableModel;
    private JTable table;

    public MainFrame() {
        super("");

        // === COLORS ===
        Color BABY_PINK   = new Color(255, 182, 193);
        Color HEADER_PINK = new Color(255, 160, 180);
        Color TEXT_BLACK  = Color.BLACK;

        // === GLOBAL MENU FONT (set before creating menu bar) ===
        Font menuFont = new Font("Segoe UI", Font.BOLD, 14);
        UIManager.put("Menu.font", menuFont);
        UIManager.put("MenuItem.font", menuFont);
        UIManager.put("MenuItem.foreground", TEXT_BLACK);
        UIManager.put("Menu.foreground", TEXT_BLACK);

        // === TABLE MODEL + TABLE + SCROLLPANEL ===
        tableModel = new StudentTableModel(repository.getStudents());
        table = new JTable(tableModel);
        table.setAutoCreateRowSorter(true);

        JScrollPane scrollPane = new JScrollPane(table);
        add(scrollPane, BorderLayout.CENTER);

        // === TITLE BAR INSIDE WINDOW ===
        JLabel title = new JLabel("Student Management System", SwingConstants.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 18));
        title.setForeground(TEXT_BLACK);
        title.setOpaque(true);
        title.setBackground(BABY_PINK);
        add(title, BorderLayout.NORTH);

        // === MENU BAR ===
        setJMenuBar(createMenuBar());

        JMenuBar menuBar = getJMenuBar();
        if (menuBar != null) {
            menuBar.setBackground(BABY_PINK);
        }

        // === BACKGROUND ===
        getContentPane().setBackground(BABY_PINK);
        scrollPane.getViewport().setBackground(BABY_PINK);
        scrollPane.setBackground(BABY_PINK);

        // === TABLE STYLE ===
        table.setFillsViewportHeight(true);
        table.setRowHeight(24);
        table.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        table.setForeground(TEXT_BLACK);

        // Header style
        JTableHeader header = table.getTableHeader();
        ((DefaultTableCellRenderer) header.getDefaultRenderer())
                .setHorizontalAlignment(SwingConstants.CENTER);

        header.setBackground(HEADER_PINK);
        header.setForeground(TEXT_BLACK);
        header.setFont(new Font("Segoe UI", Font.BOLD, 13));

        DefaultTableCellRenderer stripedRenderer = new DefaultTableCellRenderer() {

            {
                // This is an initializer block — runs once.
                setHorizontalAlignment(SwingConstants.CENTER);  // <--- CENTER TEXT
            }

            @Override
            public Component getTableCellRendererComponent(
                    JTable table, Object value, boolean isSelected,
                    boolean hasFocus, int row, int column) {

                Component c = super.getTableCellRendererComponent(
                        table, value, isSelected, hasFocus, row, column);

                if (!isSelected) {
                    Color even = new Color(255, 220, 230);
                    Color odd  = new Color(255, 240, 245);
                    c.setBackground(row % 2 == 0 ? even : odd);
                    c.setForeground(TEXT_BLACK);
                }

                return c;
            }
        };

        table.setDefaultRenderer(Object.class, stripedRenderer);

        // === WINDOW SETTINGS ===
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        pack();  // auto-size the layout properly
        setMinimumSize(new Dimension(800, 100));
        setLocationRelativeTo(null);
        addSampleData();
        refreshTable();
    }

    private Icon loadIcon(String fileName) {
        return new ImageIcon(getClass().getResource("icons/" + fileName));
    }


    private void addSampleData() {

        // Clear any old data
        repository = new StudentRepository();

        // ---------- Undergraduate students ----------
        UndergraduateStudent u1 =
                new UndergraduateStudent("U1", "Alice", "Computer Science", 2);
        u1.addSubject(new Subject("Programming 1", 6, 'A'));
        u1.addSubject(new Subject("Discrete Math", 5, 'B'));

        UndergraduateStudent u2 =
                new UndergraduateStudent("U2", "David", "Mathematics", 1);
        u2.addSubject(new Subject("Calculus I", 5, 'B'));
        u2.addSubject(new Subject("Linear Algebra", 5, 'A'));

        UndergraduateStudent u3 =
                new UndergraduateStudent("U3", "Emma", "Engineering", 3);
        u3.addSubject(new Subject("Mechanics", 4, 'C'));
        u3.addSubject(new Subject("Electronics", 5, 'B'));

        // ---------- Graduate students ----------
        GraduatedStudent g1 =
                new GraduatedStudent("G1", "Bob", "Physics", 1);
        g1.addSubject(new Subject("Quantum Physics", 5, 'A'));
        g1.addSubject(new Subject("Research Methods", 3, 'B'));

        GraduatedStudent g2 =
                new GraduatedStudent("G2", "Clara", "Business", 2);
        g2.addSubject(new Subject("Finance", 4, 'B'));
        g2.addSubject(new Subject("Project Management", 3, 'A'));

        // Add them to the repository
        repository.addStudent(u1);
        repository.addStudent(u2);
        repository.addStudent(u3);
        repository.addStudent(g1);
        repository.addStudent(g2);
    }



    // ------------------------------------------------------------
    // MENU BAR
    // ------------------------------------------------------------
    private JMenuBar createMenuBar() {
        JMenuBar bar = new JMenuBar();

        // ===== FILE MENU =====
        JMenu fileMenu = new JMenu("File");

        JMenuItem newItem       = new JMenuItem("New",       loadIcon("new.png"));
        JMenuItem openItem      = new JMenuItem("Open...",   loadIcon("open.png"));
        JMenuItem saveItem      = new JMenuItem("Save...",   loadIcon("save.png"));
        JMenuItem importCsvItem = new JMenuItem("Import CSV...", loadIcon("import.png"));
        JMenuItem exportCsvItem = new JMenuItem("Export CSV...", loadIcon("export.png"));
        JMenuItem exitItem      = new JMenuItem("Exit", loadIcon("delete.png"));

        // connect actions
        newItem.addActionListener(e -> onNewFile());
        openItem.addActionListener(e -> onOpenFile());
        saveItem.addActionListener(e -> onSaveFile());
        importCsvItem.addActionListener(e -> onImportCsv());
        exportCsvItem.addActionListener(e -> onExportCsv());
        exitItem.addActionListener(e -> System.exit(0));

        fileMenu.add(newItem);
        fileMenu.add(openItem);
        fileMenu.add(saveItem);
        fileMenu.addSeparator();
        fileMenu.add(importCsvItem);
        fileMenu.add(exportCsvItem);
        fileMenu.addSeparator();
        fileMenu.add(exitItem);

        // ===== EDIT MENU =====
        JMenu editMenu = new JMenu("Edit");

        JMenuItem addStudentItem    = new JMenuItem("Add Student...", loadIcon("add.png"));
        JMenuItem editStudentItem   = new JMenuItem("Edit Selected...", loadIcon("edit.png"));
        JMenuItem deleteStudentItem = new JMenuItem("Delete Selected", loadIcon("delete.png"));


        addStudentItem.addActionListener(e -> onAddStudent());
        editStudentItem.addActionListener(e -> onEditStudent());
        deleteStudentItem.addActionListener(e -> onDeleteStudent());

        editMenu.add(addStudentItem);
        editMenu.add(editStudentItem);
        editMenu.add(deleteStudentItem);

        bar.add(fileMenu);
        bar.add(editMenu);

        return bar;
    }

    // ------------------------------------------------------------
    // FILE MENU ACTIONS
    // ------------------------------------------------------------
    private void onNewFile() {
        int confirm = JOptionPane.showConfirmDialog(
                this,
                "Create a new empty project? All unsaved data will be lost.",
                "New Project",
                JOptionPane.YES_NO_OPTION
        );

        if (confirm != JOptionPane.YES_OPTION) {
            return;
        }

        repository = new StudentRepository();
        refreshTable();
        table.clearSelection();

        JOptionPane.showMessageDialog(
                this,
                "New project created.",
                "Success",
                JOptionPane.INFORMATION_MESSAGE
        );
    }

    private void onOpenFile() {
        JFileChooser chooser = new JFileChooser();
        int result = chooser.showOpenDialog(this);

        if (result == JFileChooser.APPROVE_OPTION) {
            File file = chooser.getSelectedFile();
            try {
                repository = PersistenceManager.load(file);
                refreshTable();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(
                        this,
                        "Error loading file:\n" + ex.getMessage(),
                        "Load Error",
                        JOptionPane.ERROR_MESSAGE
                );
            }
        }
    }

    private void onSaveFile() {
        JFileChooser chooser = new JFileChooser(".");
        int result = chooser.showSaveDialog(this);

        if (result == JFileChooser.APPROVE_OPTION) {
            File file = chooser.getSelectedFile();
            String path = file.getAbsolutePath();

            if (!path.toLowerCase().endsWith(".dat")) {
                path = path + ".dat";
                file = new File(path);
            }

            try {
                PersistenceManager.save(repository, file);
                JOptionPane.showMessageDialog(
                        this,
                        "Project saved to:\n" + file.getAbsolutePath(),
                        "Save Successful",
                        JOptionPane.INFORMATION_MESSAGE
                );
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(
                        this,
                        "Error saving file:\n" + ex.getMessage(),
                        "Save Error",
                        JOptionPane.ERROR_MESSAGE
                );
            }
        }
    }

    // ------------------------------------------------------------
    // EDIT MENU ACTIONS
    // ------------------------------------------------------------
    private void onAddStudent() {
        StudentDialog dialog = new StudentDialog(this, null);
        dialog.setVisible(true);

        Student newStudent = dialog.getResultStudent();
        if (newStudent != null) {
            repository.addStudent(newStudent);
            refreshTable();
        }
    }

    private void onEditStudent() {
        int row = table.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(this, "Please select a student to edit.");
            return;
        }

        Student selected = tableModel.getStudentAt(row);

        StudentDialog dialog = new StudentDialog(this, selected);
        dialog.setVisible(true);

        Student edited = dialog.getResultStudent();
        if (edited != null) {
            repository.removeStudent(selected);
            repository.addStudent(edited);
            refreshTable();
        }
    }

    private void onDeleteStudent() {
        int row = table.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(this, "Please select a student to delete.");
            return;
        }

        Student selected = tableModel.getStudentAt(row);

        int confirm = JOptionPane.showConfirmDialog(
                this,
                "Delete student " + selected.getName() + "?",
                "Confirm delete",
                JOptionPane.YES_NO_OPTION
        );

        if (confirm == JOptionPane.YES_OPTION) {
            repository.removeStudent(selected);
            refreshTable();
        }
    }

    private void onExportCsv() {
        JFileChooser chooser = new JFileChooser(".");
        int result = chooser.showSaveDialog(this);

        if (result == JFileChooser.APPROVE_OPTION) {
            File file = chooser.getSelectedFile();
            String path = file.getAbsolutePath();

            if (!path.toLowerCase().endsWith(".csv")) {
                path = path + ".csv";
                file = new File(path);
            }

            try {
                CsvManager.exportToCsv(repository, file.getAbsolutePath());
                JOptionPane.showMessageDialog(
                        this,
                        "CSV exported to:\n" + file.getAbsolutePath(),
                        "Export Successful",
                        JOptionPane.INFORMATION_MESSAGE
                );
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(
                        this,
                        "Error exporting CSV:\n" + ex.getMessage(),
                        "CSV Export Error",
                        JOptionPane.ERROR_MESSAGE
                );
            }
        }
    }

    private void onImportCsv() {
        JFileChooser chooser = new JFileChooser();
        int result = chooser.showOpenDialog(this);

        if (result == JFileChooser.APPROVE_OPTION) {
            File file = chooser.getSelectedFile();
            try {
                repository = CsvManager.importFromCsv(file.getAbsolutePath());
                refreshTable();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(
                        this,
                        "Error importing CSV:\n" + ex.getMessage(),
                        "CSV Import Error",
                        JOptionPane.ERROR_MESSAGE
                );
            }
        }
    }

    // ------------------------------------------------------------
    // TABLE REFRESH
    // ------------------------------------------------------------
    private void refreshTable() {
        tableModel.setData(repository.getStudents());
    }
}

