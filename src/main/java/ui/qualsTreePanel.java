package ui;

import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.util.ArrayList;
import java.util.List;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTree;
import javax.swing.event.TreeSelectionEvent;
import javax.swing.event.TreeSelectionListener;

import entity.target;
import entity.targetGroup;
import ui.components.qualsTreeModal;
import ui.components.qualsTreeRender;
import ui.dialog.addQualJdialog;

public class qualsTreePanel extends JPanel {
    public static final List<targetGroup> quals = new ArrayList<>();
    private final qualsTreeModal model = new qualsTreeModal(quals);
    private final JTree tree = new JTree(model);

    public qualsTreePanel() {
        super(new BorderLayout());
        setBorder(BorderFactory.createTitledBorder("题目列表"));

        tree.setShowsRootHandles(true);
        tree.setCellRenderer(new qualsTreeRender());
  
        tree.setRowHeight(22);


        tree.expandRow(0);
        tree.setRootVisible(false); 

        tree.putClientProperty("JTree.lineStyle", "None");
        // tree.setRootVisible(false);
        // 示例数据
        targetGroup g = new targetGroup();
        g.setName("题目1");
        g.setTargets(List.of(new target("192.168.64.3", 80, false, true),
                             new target("192.168.64.4", 80, false, true),
                             new target("192.168.64.5", 80, false, true)));
        model.addGroup(g);
        tree.addTreeSelectionListener(new TreeSelectionListener() {
            @Override
            public void valueChanged(TreeSelectionEvent e) {
            Object obj = e.getPath().getLastPathComponent();
            if (obj instanceof targetGroup) {
                targetGroup g = (targetGroup) obj;
                logPanel.logTableModel.applyFilter(g.getName());
                SiteManagerPanel.showGroupPanel(g);
            }
            if (obj instanceof target) {
                target t = (target) obj;
                logPanel.logTableModel.applayFilterByHost(t.getHost()+":"+t.getPort());
                SiteManagerPanel.showSitePanel();
            }
            
            }
        });
        tree.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mousePressed(java.awt.event.MouseEvent e) {
                if (tree.getRowForLocation(e.getX(), e.getY()) == -1) {   // 点在空白处
                    tree.clearSelection();                                // 1. 取消树的选择
                    logPanel.logTableModel.clearFilter();                 // 2. 表格恢复无过滤
                    SiteManagerPanel.showLogPanel();
                }
            }
        });
        JPanel crudPanel = new JPanel(new GridLayout(1,2,10,10));
        crudPanel.setBorder(BorderFactory.createTitledBorder("管理"));
        JButton addButton = new JButton("添加题目");
        addButton.addActionListener(e -> {
            new addQualJdialog(model);
        });
        JButton deleteButton = new JButton("删除");
        deleteButton.addActionListener(e -> {
            Object lastPathComponent = tree.getSelectionPath().getLastPathComponent();
            if (lastPathComponent instanceof targetGroup) {
                targetGroup group = (targetGroup) lastPathComponent;
                model.removeGroupByName(group.getName());
            }
            if (lastPathComponent instanceof target) {
                target t = (target) lastPathComponent;
                model.removeTargetByHostAndPort(t.getHost(), t.getPort());
            }
        });
        crudPanel.add(addButton);
        crudPanel.add(deleteButton);
        add(new JScrollPane(tree), BorderLayout.CENTER);
        add(crudPanel, BorderLayout.SOUTH);
    }

    /* 对外暴露的简单封装，业务层直接调这些方法即可 */
    public void addGroup(targetGroup g) {
        model.addGroup(g);
    }

    public void reload() {
        model.reload();
    }
}