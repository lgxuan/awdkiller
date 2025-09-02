package ui;
import java.awt.BorderLayout;

import javax.swing.JPanel;
import javax.swing.JSplitPane;

import burp.api.montoya.MontoyaApi;
import entity.attackRecord;

public class attackPanel {
    private static JPanel mainAttackPanel;
    private static JPanel qualManagePanel;
    private static JPanel attackLogPanel;
    private static JSplitPane rightPanel;
    private static JSplitPane rightUpPanel;
    private static JPanel rightDownPanel;
    private static JPanel siteSettingPanel;
    private static JSplitPane mainSplitPane;
    private static qualsTreePanel qualsTreePanel;
    public static JPanel createAttackPanel(MontoyaApi montoyaApi) {
        mainAttackPanel = new JPanel(new BorderLayout());

        qualManagePanel = new JPanel(new BorderLayout());
        qualsTreePanel = new qualsTreePanel();
  
        qualManagePanel.add(qualsTreePanel, BorderLayout.CENTER);
        requestResponsePanel requestResponsePanel = new requestResponsePanel(montoyaApi);
        rightDownPanel = new JPanel(new BorderLayout());
        rightDownPanel.add(requestResponsePanel, BorderLayout.CENTER);
        siteSettingPanel  = new JPanel(new BorderLayout());
        siteSettingPanel.add(new SiteManagerPanel(montoyaApi), BorderLayout.CENTER);
        attackLogPanel = new JPanel(new BorderLayout());
        logPanel logPanel = new logPanel();
        logPanel.requestTable.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent e) {
                int row = logPanel.requestTable.getSelectedRow();
                if (row >= 0) {
                    attackRecord record = logPanel.getModel().getRecordAt(row);
                    if (record != null && requestResponsePanel != null) {
                        requestResponsePanel.showRequestRecord(record);
                    }
                }
            }
        });
        attackLogPanel.add(logPanel, BorderLayout.CENTER);
        
        rightUpPanel = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT,attackLogPanel,siteSettingPanel);

        rightUpPanel.setResizeWeight(0.75); // 左边3右1
        rightPanel = new JSplitPane(JSplitPane.VERTICAL_SPLIT,rightUpPanel,rightDownPanel);
       
        rightPanel.setResizeWeight(0.5); // 中间、右边各再分一半 → 整体各占 1/3
        rightPanel.setContinuousLayout(true);

 

        mainSplitPane = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT,
        qualManagePanel, rightPanel);
        mainSplitPane.setResizeWeight(0.3);
        mainSplitPane.setContinuousLayout(true);

        mainAttackPanel.add(mainSplitPane, BorderLayout.CENTER);
        return mainAttackPanel;
    }

    public static JPanel getAttackPanel() {
        return mainAttackPanel;
    }

    public static void main(String[] args) {
        // SwingUtilities.invokeLater(() -> {
        //     JFrame f = new JFrame("三等分示例");
        //     f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        //     f.setSize(800, 400);
        //     f.add(createAttackPanel());
        //     f.setLocationRelativeTo(null);
        //     f.setVisible(true);
        // });
    }
}