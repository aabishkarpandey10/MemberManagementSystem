
package mms;

import javax.swing.*;
import javax.swing.table.*;
import java.awt.*;
import java.awt.event.*;
import java.util.List;

public class MMSGUI extends JFrame {
    private MemberManager manager;
    private JTable table;
    private MemberTableModel tableModel;
    private JLabel statusBar;

    public MMSGUI() {
        manager = new MemberManager();
        setTitle("Member Management System (GUI)");
        setSize(900, 500);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // Sidebar
        JPanel sidebar = new JPanel();
        sidebar.setLayout(new GridLayout(7, 1, 10, 10));
        sidebar.setBackground(new Color(44, 62, 80));
        JButton addBtn = createSidebarButton("Add", "➕");
        JButton editBtn = createSidebarButton("Edit", "✏️");
        JButton delBtn = createSidebarButton("Delete", "🗑️");
        JButton searchBtn = createSidebarButton("Search", "🔍");
        JButton sortNameBtn = createSidebarButton("Sort by Name", "🔤");
        JButton sortIdBtn = createSidebarButton("Sort by ID", "#️⃣");
        JButton sortFeeBtn = createSidebarButton("Sort by Fee", "💲");
        sidebar.add(addBtn);
        sidebar.add(editBtn);
        sidebar.add(delBtn);
        sidebar.add(searchBtn);
        sidebar.add(sortNameBtn);
        sidebar.add(sortIdBtn);
        sidebar.add(sortFeeBtn);
        add(sidebar, BorderLayout.WEST);

        // Table
        tableModel = new MemberTableModel(manager.getMembers());
        table = new JTable(tableModel);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        table.setAutoCreateRowSorter(true);
        table.setFillsViewportHeight(true);
        table.setRowHeight(28);
        table.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 14));
        table.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        JScrollPane scrollPane = new JScrollPane(table);
        add(scrollPane, BorderLayout.CENTER);

        // Status bar
        statusBar = new JLabel("Welcome to Member Management System");
        statusBar.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));
        add(statusBar, BorderLayout.SOUTH);

        // Button actions
        addBtn.addActionListener(e -> addOrEditMember(null));
        editBtn.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row != -1) {
                int modelRow = table.convertRowIndexToModel(row);
                Member m = tableModel.getMemberAt(modelRow);
                addOrEditMember(m);
            } else {
                showStatus("Select a member to edit.");
            }
        });
        delBtn.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row != -1) {
                int modelRow = table.convertRowIndexToModel(row);
                Member m = tableModel.getMemberAt(modelRow);
                int confirm = JOptionPane.showConfirmDialog(this, "Delete member " + m.getName() + "?", "Confirm", JOptionPane.YES_NO_OPTION);
                if (confirm == JOptionPane.YES_OPTION) {
                    manager.deleteMember(m.getId());
                    tableModel.refresh(manager.getMembers());
                    showStatus("Member deleted.");
                }
            } else {
                showStatus("Select a member to delete.");
            }
        });
        searchBtn.addActionListener(e -> {
            String name = JOptionPane.showInputDialog(this, "Enter name to search:");
            if (name != null && !name.isEmpty()) {
                List<Member> found = manager.searchByName(name);
                if (found.isEmpty()) {
                    showStatus("No members found.");
                } else {
                    tableModel.refresh(found);
                    showStatus(found.size() + " member(s) found.");
                }
            }
        });
        sortNameBtn.addActionListener(e -> {
            manager.sortByName();
            tableModel.refresh(manager.getMembers());
            showStatus("Sorted by name.");
        });
        sortIdBtn.addActionListener(e -> {
            manager.sortById();
            tableModel.refresh(manager.getMembers());
            showStatus("Sorted by ID.");
        });
        sortFeeBtn.addActionListener(e -> {
            manager.sortByFee();
            tableModel.refresh(manager.getMembers());
            showStatus("Sorted by fee.");
        });

        // Double-click to edit
        table.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                if (e.getClickCount() == 2) {
                    int row = table.getSelectedRow();
                    if (row != -1) {
                        int modelRow = table.convertRowIndexToModel(row);
                        Member m = tableModel.getMemberAt(modelRow);
                        addOrEditMember(m);
                    }
                }
            }
        });

        // Right-click to reset search
        table.addMouseListener(new MouseAdapter() {
            public void mousePressed(MouseEvent e) {
                if (SwingUtilities.isRightMouseButton(e)) {
                    tableModel.refresh(manager.getMembers());
                    showStatus("Showing all members.");
                }
            }
        });
    }

    private JButton createSidebarButton(String text, String icon) {
        JButton btn = new JButton(icon + "  " + text);
        btn.setFocusPainted(false);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 15));
        btn.setBackground(new Color(52, 73, 94));
        btn.setForeground(Color.WHITE);
        btn.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.setToolTipText(text);
        return btn;
    }

    private void addOrEditMember(Member member) {
        JTextField id = new JTextField(member == null ? "" : member.getId());
        JTextField name = new JTextField(member == null ? "" : member.getName());
        JTextField email = new JTextField(member == null ? "" : member.getEmail());
        JTextField phone = new JTextField(member == null ? "" : member.getPhone());
        JTextField goal = new JTextField(member == null ? "" : member.getFitnessGoal());
        JCheckBox achieved = new JCheckBox("Achieved", member != null && member.isAchievedGoal());
        JTextField fee = new JTextField(member == null ? "" : String.valueOf(member.getMonthlyFee()));
        if (member != null) id.setEditable(false);
        Object[] fields = { "ID:", id, "Name:", name, "Email:", email, "Phone:", phone, "Goal:", goal, achieved, "Fee:", fee };
        int res = JOptionPane.showConfirmDialog(this, fields, member == null ? "Add Member" : "Edit Member", JOptionPane.OK_CANCEL_OPTION);
        if (res == JOptionPane.OK_OPTION) {
            try {
                if (member == null) {
                    manager.addMember(new Member(
                            id.getText(), name.getText(), email.getText(), phone.getText(),
                            goal.getText(), achieved.isSelected(), Double.parseDouble(fee.getText())));
                    showStatus("Member added.");
                } else {
                    member.setName(name.getText());
                    member.setEmail(email.getText());
                    member.setPhone(phone.getText());
                    member.setFitnessGoal(goal.getText());
                    member.setAchievedGoal(achieved.isSelected());
                    member.setMonthlyFee(Double.parseDouble(fee.getText()));
                    manager.saveMembers();
                    showStatus("Member updated.");
                }
                tableModel.refresh(manager.getMembers());
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Invalid input.");
            }
        }
    }

    private void showStatus(String msg) {
        statusBar.setText(msg);
    }
}

// Table model for Member
class MemberTableModel extends AbstractTableModel {
    private String[] columns = {"ID", "Name", "Email", "Phone", "Goal", "Achieved", "Fee"};
    private List<Member> members;

    public MemberTableModel(List<Member> members) {
        this.members = members;
    }

    public void refresh(List<Member> newMembers) {
        this.members = newMembers;
        fireTableDataChanged();
    }

    public Member getMemberAt(int row) {
        return members.get(row);
    }

    @Override
    public int getRowCount() {
        return members.size();
    }

    @Override
    public int getColumnCount() {
        return columns.length;
    }

    @Override
    public String getColumnName(int col) {
        return columns[col];
    }

    @Override
    public Object getValueAt(int row, int col) {
        Member m = members.get(row);
        switch (col) {
            case 0: return m.getId();
            case 1: return m.getName();
            case 2: return m.getEmail();
            case 3: return m.getPhone();
            case 4: return m.getFitnessGoal();
            case 5: return m.isAchievedGoal() ? "Yes" : "No";
            case 6: return m.getMonthlyFee();
            default: return "";
        }
    }
}
