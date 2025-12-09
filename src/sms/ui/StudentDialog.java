package sms.ui;

import sms.model.*;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Dialog window for adding or editing one Student.
 * It collects: type, id, name, major, year, subjects.
 */
public class StudentDialog extends JDialog {
    // returns student
    private Student resultStudent;

    // basic info fields
    private JRadioButton undergradRadio;
    private JRadioButton gradRadio;
    private JTextField idField;
    private JTextField nameField;
    private JTextField majorField;
    private JSpinner yearSpinner;

    // subjects UI
    private JTextField subjNameField;
    private JSpinner creditsSpinner;
    private JComboBox<Character> gradeCombo;
    private DefaultListModel<String> subjectListModel;
    private JList<String> subjectList;

    // storing the real Subject objects
    private List<Subject> subjects = new ArrayList<>();

    public StudentDialog(Frame owner, Student toEdit) {
        super(owner, true); // true = modal dialog
        setTitle(toEdit == null ? "Add Student" : "Edit Student");

        // build all UI components
        initComponents();

        if (toEdit != null) {
            fillFromExistingStudent(toEdit);
        }

        pack();
        setLocationRelativeTo(owner);
    }

    /**
     * Build the form.
     */
    private void initComponents() {
        setLayout(new BorderLayout(10, 10));

        // ---------- TOP PANEL: basic student info ----------
        JPanel infoPanel = new JPanel(new GridLayout(5, 2, 5, 5));

        undergradRadio = new JRadioButton("Undergraduate");
        gradRadio      = new JRadioButton("Graduate");
        ButtonGroup group = new ButtonGroup();
        group.add(undergradRadio);
        group.add(gradRadio);
        undergradRadio.setSelected(true); // default selection

        idField    = new JTextField();
        nameField  = new JTextField();
        majorField = new JTextField();
        yearSpinner = new JSpinner(new SpinnerNumberModel(1, 1, 7, 1)); // 1..7

        infoPanel.add(new JLabel("Type:"));
        JPanel typePanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        typePanel.add(undergradRadio);
        typePanel.add(gradRadio);
        infoPanel.add(typePanel);

        infoPanel.add(new JLabel("ID:"));
        infoPanel.add(idField);

        infoPanel.add(new JLabel("Name:"));
        infoPanel.add(nameField);

        infoPanel.add(new JLabel("Major:"));
        infoPanel.add(majorField);

        infoPanel.add(new JLabel("Year:"));
        infoPanel.add(yearSpinner);

        add(infoPanel, BorderLayout.NORTH);

        // ---------- CENTER: subject controls + list ----------
        JPanel centerPanel = new JPanel(new BorderLayout(5, 5));

        // top of center: controls to add one subject
        JPanel subjectInputPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        subjNameField   = new JTextField(10);
        creditsSpinner  = new JSpinner(new SpinnerNumberModel(3, 1, 30, 1));
        gradeCombo      = new JComboBox<>(new Character[] {'A','B','C','D','F'});
        JButton addSubjectButton = new JButton("Add Subject");

        addSubjectButton.addActionListener(e -> onAddSubject());

        subjectInputPanel.add(new JLabel("Subject:"));
        subjectInputPanel.add(subjNameField);
        subjectInputPanel.add(new JLabel("Credits:"));
        subjectInputPanel.add(creditsSpinner);
        subjectInputPanel.add(new JLabel("Grade:"));
        subjectInputPanel.add(gradeCombo);
        subjectInputPanel.add(addSubjectButton);

        centerPanel.add(subjectInputPanel, BorderLayout.NORTH);

        // middle: list of added subjects (text only)
        subjectListModel = new DefaultListModel<>();
        subjectList = new JList<>(subjectListModel);
        centerPanel.add(new JScrollPane(subjectList), BorderLayout.CENTER);


        add(centerPanel, BorderLayout.CENTER);

        // ---------- BOTTOM: OK / Cancel buttons ----------
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton okButton = new JButton("OK");
        JButton cancelButton = new JButton("Cancel");

        okButton.addActionListener(e -> onOk());
        cancelButton.addActionListener(e -> onCancel());

        buttonPanel.add(okButton);
        buttonPanel.add(cancelButton);

        add(buttonPanel, BorderLayout.SOUTH);
    }

    /**
     * When editing: pre-fill fields and subjects from existing student.
     */
    private void fillFromExistingStudent(Student s) {
        if (s instanceof UndergraduateStudent) {
            undergradRadio.setSelected(true);
        } else {
            gradRadio.setSelected(true);
        }

        idField.setText(s.getId());
        nameField.setText(s.getName());
        majorField.setText(s.getMajor());
        yearSpinner.setValue(s.getYear());

        // copy subjects
        subjects.clear();
        subjects.addAll(s.getSubjects());
        subjectListModel.clear();
        for (Subject subj : subjects) {
            subjectListModel.addElement(formatSubject(subj));
        }
    }

    /**
     * User clicked "Add Subject".
     */
    private void onAddSubject() {
        String name = subjNameField.getText().trim();
        int credits = (int) creditsSpinner.getValue();
        char grade  = (char) gradeCombo.getSelectedItem();

        if (name.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Subject name cannot be empty.");
            return;
        }

        Subject subj = new Subject(name, credits, grade);
        subjects.add(subj);
        subjectListModel.addElement(formatSubject(subj));

        // clear name field for next subject
        subjNameField.setText("");
    }

    /**
     * Create Student object when user presses OK.
     */
    private void onOk() {
        String id    = idField.getText().trim();
        String name  = nameField.getText().trim();
        String major = majorField.getText().trim();
        int year     = (int) yearSpinner.getValue();

        if (id.isEmpty() || name.isEmpty() || major.isEmpty()) {
            JOptionPane.showMessageDialog(this, "ID, Name and Major are required.");
            return;
        }

        if (subjects.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please add at least one subject.");
            return;
        }

        // build the correct Student subclass
        if (undergradRadio.isSelected()) {
            UndergraduateStudent u = new UndergraduateStudent(id, name, major, year);
            for (Subject subj : subjects) {
                u.addSubject(subj);
            }
            resultStudent = u;
        } else {
            GraduatedStudent g = new GraduatedStudent(id, name, major, year);
            for (Subject subj : subjects) {
                g.addSubject(subj);
            }
            resultStudent = g;
        }

        // close dialog
        setVisible(false);
    }

    /**
     * User cancelled → result is null.
     */
    private void onCancel() {
        resultStudent = null;
        setVisible(false);
    }

    /**
     * Helper: nice text for subject list.
     */
    private String formatSubject(Subject s) {
        return s.getName() + " (" + s.getCredits() + " cr, grade " + s.getGrade() + ")";
    }

    /**
     * Caller uses this to get the created/edited Student.
     */
    public Student getResultStudent() {
        return resultStudent;
    }
}
