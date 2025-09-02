package ui.components;

import java.util.ArrayList;
import java.util.List;

import javax.swing.table.AbstractTableModel;

import entity.attackRecord;

public class reqrespTableModal extends AbstractTableModel {
    private final String[] COLUMN_NAMES = {"时间", "目标", "长度", "flag"};
    private final List<attackRecord> attackRecords = new ArrayList<>();
    private final List<attackRecord> viewRecords = new ArrayList<>();
    private final Object lock = new Object(); // 锁对象
    public void clearFilter() {
        synchronized (lock) {
            viewRecords.clear();
            viewRecords.addAll(attackRecords);
        }
        fireTableDataChanged();
    }
    public void applayFilterByHost(String host) {
        synchronized (lock) {
            viewRecords.clear();
            for (attackRecord r : attackRecords) {
                if (r.getTarget().equals(host)) {
                    viewRecords.add(r);
                }
            }
        }
        fireTableDataChanged();
    }
    public void applyFilter(String groupName) {
        synchronized (lock) {
            viewRecords.clear();
            for (attackRecord r : attackRecords) {
                if (r.getGroupName().equals(groupName)) {
                    viewRecords.add(r);
                }
            }
        }
        fireTableDataChanged();
    }
    @Override
    public int getRowCount() {
        synchronized (lock) {
            return viewRecords.size();
        }
    }

    @Override
    public int getColumnCount() {
        return COLUMN_NAMES.length;
    }

    @Override
    public boolean isCellEditable(int row, int column) {
        return false;
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        synchronized (lock) {
            if (rowIndex < 0 || rowIndex >= viewRecords.size()) {
                return null;
            }
            attackRecord record = viewRecords.get(rowIndex);
            switch (columnIndex) {
                case 0: return record.getTime();
                case 1: return record.getTarget();
                case 2: return record.getLength();
                case 3: return record.getFlag();
                default: return null;
            }
        }
    }

    @Override
    public String getColumnName(int column) {
        return COLUMN_NAMES[column];
    }

    public attackRecord getRecordAt(int row) {
        synchronized (lock) {
            return viewRecords.get(row);
        }
    }

    public void addRecord(attackRecord record) {
        synchronized (lock) {
            attackRecords.add(record);
            viewRecords.add(record);
        }
        fireTableDataChanged(); // 必须在锁外调用，避免死锁
    }

    public void clearRecords() {
        synchronized (lock) {
            attackRecords.clear();
            viewRecords.clear();
        }
        fireTableDataChanged(); // 必须在锁外调用
    }
}