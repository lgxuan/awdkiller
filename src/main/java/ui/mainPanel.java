package ui;

import java.awt.BorderLayout;

import javax.swing.JPanel;
import javax.swing.JTabbedPane;

import burp.api.montoya.MontoyaApi;
public class mainPanel extends JPanel{
 
    public mainPanel(MontoyaApi montoyaApi) {
        super(new BorderLayout());
        JTabbedPane mainTabbedPane = new JTabbedPane();
        attackPanel.createAttackPanel(montoyaApi);
        settingPanel settingPanel = new settingPanel();
        mainTabbedPane.addTab("攻击面板", attackPanel.getAttackPanel());
        mainTabbedPane.addTab("全局设置", settingPanel);
        mainTabbedPane.addTab("任务面板", new taskPanel());
        this.add(mainTabbedPane, BorderLayout.CENTER);
        this.setVisible(true);
    }

}
