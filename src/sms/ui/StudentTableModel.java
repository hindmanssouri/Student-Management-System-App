package sms.ui;

import sms.model.Student;
import javax.swing.table.AbstractTableModel;
import java.util.List;

/**
 * Table model that tells JTable how to display Student objects.
 */
public class StudentTableModel extends AbstractTableModel {

    // Column names shown in the table header
    private final String[] columns = { "ID", "Name", "Type", "Major", "Year", "GPA" };

    // The list of students to show in the table
    private List<Student> data;

    public StudentTableModel(List<Student> data) {
        this.data = data;
    }

    /**
     * Replace the current data with a new list (e.g. after load / filter).
     */
    public void setData(List<Student> data) {
        this.data = data;
        // Tells JTable that data changed
        fireTableDataChanged();
    }

    @Override
    public int getRowCount() {
        // Number of students = number of rows
        return (data == null) ? 0 : data.size();
    }

    @Override
    public int getColumnCount() {
        // Fixed number of columns
        return columns.length;
    }

    @Override
    public String getColumnName(int column) {
        // Header text for each column
        return columns[column];
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        // Return what should be displayed in a given cell
        Student s = data.get(rowIndex);

        switch (columnIndex) {
            case 0: return s.getId();
            case 1: return s.getName();
            case 2: return s.getType();           // "Undergraduate" / "Graduate"
            case 3: return s.getMajor();
            case 4: return s.getYear();
            case 5: return String.format("%.2f", s.getGpa());
            default: return "";
        }
    }

    /**
     * Helper method: returns the Student object for a given row.
     */
    public Student getStudentAt(int rowIndex) {
        return data.get(rowIndex);
    }
}
