package ui;

import java.awt.BorderLayout;
import java.awt.EventQueue;
import java.awt.GridLayout;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;

import burp.api.montoya.MontoyaApi;
import entity.targetGroup;
import utils.requestHelper;

public class SiteManagerPanel extends JPanel {

    private static JPanel mainSiteManagerPanel;   // 主容器
    private static MontoyaApi montoyaApi;
    // 三个业务面板
    private static JPanel logPanel;
    private static JPanel groupPanel;
    private static JPanel sitePanel;
    private static targetGroup currentGroup;
    // 日志文本区
    private static JTextArea logTextArea;

    /* ===================== 面板切换方法 ===================== */
    public static JPanel switchPanel(JPanel panel) {
        mainSiteManagerPanel.removeAll();
        mainSiteManagerPanel.add(panel, BorderLayout.CENTER);
        mainSiteManagerPanel.revalidate();
        mainSiteManagerPanel.repaint();
        return mainSiteManagerPanel;
    }

    public static void showLogPanel()   { switchPanel(logPanel);   }
    public static void showGroupPanel(targetGroup g) { 
        currentGroup = g;
        switchPanel(groupPanel); 
    }
    public static void showSitePanel()  { switchPanel(sitePanel);  }

    /* ===================== 日志相关方法 ===================== */
    /** 追加日志（线程安全） */
    public static void appendLog(String text) {
        EventQueue.invokeLater(() -> logTextArea.append(text+"\n"));
    }

    /** 清空日志（线程安全） */
    public static void clearLog() {
        EventQueue.invokeLater(() -> logTextArea.setText(""));
    }

    /* ===================== 构造器 ===================== */
    public SiteManagerPanel(MontoyaApi api) {
        super(new BorderLayout());
        montoyaApi = api;
        // 1. 主容器
        mainSiteManagerPanel = new JPanel(new BorderLayout());
        add(mainSiteManagerPanel, BorderLayout.CENTER);

        // 2. 初始化三个子面板
        logPanel   = initLogPanel();
        groupPanel = initGroupPanel();
        sitePanel  = initSitePanel();

        // 3. 默认显示日志面板
        showLogPanel();
    }

    /* ===================== 各子面板初始化 ===================== */
    private JPanel initLogPanel() {
        JPanel p = new JPanel(new BorderLayout());
        p.setBorder(BorderFactory.createTitledBorder("日志"));

        logTextArea = new JTextArea();
        logTextArea.setEditable(false);          // 只读
        logTextArea.setLineWrap(true);           // 自动换行
        logTextArea.setWrapStyleWord(true);

        JScrollPane scrollPane = new JScrollPane(logTextArea);
        p.add(scrollPane, BorderLayout.CENTER);
        return p;
    }

    private JPanel initGroupPanel() {
        JPanel p = new JPanel(new BorderLayout());
        p.setBorder(BorderFactory.createTitledBorder("题目操作"));
        JPanel controller = new JPanel(new GridLayout(8,2,10,10));
        JButton commondButton = new JButton("批量命令执行");
        commondButton.addActionListener(e -> {
            String command = JOptionPane.showInputDialog("请输入命令(对上马的目标执行命令)");

            if(command == null) return;
            SiteManagerPanel.appendLog(command);
            SiteManagerPanel.showLogPanel();
        });
        
        // JButton submitTemplateButton = new JButton("flag提交模板设置");
        // JLabel label = new JLabel("flag提交模板配置状态：";
        // label.setHorizontalAlignment(SwingConstants.CENTER);
        // controller.add(label);
        JButton submitButton = new JButton("flag提交");
        submitButton.addActionListener(e -> {
            if (currentGroup != null && !currentGroup.hasTemplate()){
                JOptionPane.showMessageDialog(null, "请先配置flag提交模板");
                return;
            }
            requestHelper.sendFlagSubmitTemplate(montoyaApi,currentGroup);
            JOptionPane.showMessageDialog(null, "操作成功");
            switchPanel(logPanel);
        });
        JButton clearStatusButton = new JButton("清空flag提交状态");
        controller.add(commondButton);
        // controller.add(submitTemplateButton);
        controller.add(submitButton);
        
        controller.add(clearStatusButton);
        p.add(controller, BorderLayout.CENTER);
        return p;
    }

    private JPanel initSitePanel() {
        JPanel p = new JPanel(new BorderLayout());
        p.setBorder(BorderFactory.createTitledBorder("站点"));
        return p;
    }

    /* ===================== 测试主函数 ===================== */
    public static void main(String[] args) {
        EventQueue.invokeLater(() -> {
            JFrame frame = new JFrame("Site Manager Panel");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(800, 600);
            frame.setLocationRelativeTo(null);
            frame.add(new SiteManagerPanel(null));
            frame.setVisible(true);

            // 测试日志功能
            appendLog("系统启动完成。\n");
            appendLog("当前时间：" + new java.util.Date() + "\n");
        });
    }
}