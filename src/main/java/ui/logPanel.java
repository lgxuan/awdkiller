package ui;

import java.awt.BorderLayout;

import javax.swing.BorderFactory;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.ListSelectionModel;

import entity.attackRecord;
import ui.components.reqrespTableModal;
import ui.components.reqrespTableRender;

public class logPanel extends JPanel {

    public static final reqrespTableModal logTableModel = new reqrespTableModal();
    public final JTable requestTable = new JTable(logTableModel);
    
    public logPanel() {
        super(new BorderLayout());
        setBorder(BorderFactory.createTitledBorder("请求列表"));

        requestTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        requestTable.setAutoCreateRowSorter(true);
        // 测试数据
        attackRecord record1 = new attackRecord("2021-01-01 12:00:00", "192.168.1.1:80", "100", "flag{1234567890}",new byte[100],new byte[100],"test");
        attackRecord record2 = new attackRecord("2021-01-01 12:00:01", "192.168.1.2:80", "100", "flag{1234567890}",new byte[100],new byte[100],"test");
        logTableModel.addRecord(record1);
        logTableModel.addRecord(record2);
       
        reqrespTableRender renderer = new reqrespTableRender();
        requestTable.setDefaultRenderer(Object.class, renderer);

        // for (int i = 0; i < requestTable.getColumnCount(); i++) {
        //     requestTable.getColumnModel().getColumn(i).setCellRenderer(renderer);
        // }
        requestTable.setAutoResizeMode(JTable.AUTO_RESIZE_ALL_COLUMNS); 
        add(new JScrollPane(requestTable), BorderLayout.CENTER);
    }
    public reqrespTableModal getModel() {
        return logTableModel;
    }
}