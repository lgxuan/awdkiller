package ui.dialog;

import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JDialog;
import javax.swing.JPanel;
import javax.swing.JRadioButton;

import burp.api.montoya.MontoyaApi;
import burp.api.montoya.http.message.requests.HttpRequest;
import entity.targetGroup;
import ui.qualsTreePanel;
import utils.requestHelper;

public class targetSelectorJdialog extends JDialog {
    private static final ExecutorService executorService = Executors.newFixedThreadPool(10);
    public targetSelectorJdialog(HttpRequest request,MontoyaApi montoyaApi) {
        super((java.awt.Window) null, "选择目标", ModalityType.APPLICATION_MODAL);
    
        JPanel settingPanel = new JPanel(new GridLayout(2, 1, 10, 10));
        settingPanel.setBorder(BorderFactory.createTitledBorder("参数设置"));
        setSize(400, 200);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());
        // 选择题目
        JComboBox<String> questionComboBox = new JComboBox<>();
        for (targetGroup g : qualsTreePanel.quals) {
            questionComboBox.addItem(g.getName());
        }
        // 单选
        JRadioButton headersRadio = new JRadioButton("是否自动更改header处Host");
        headersRadio.setSelected(false);
        // 攻击按钮
        JButton attackButton = new JButton("执行攻击");
        attackButton.addActionListener(e -> {
            executorService.execute(() -> {
            targetGroup targetGroup = qualsTreePanel.quals.get(questionComboBox.getSelectedIndex());
            
            Boolean changeHostHeaders = headersRadio.isSelected();
            // JOptionPane.showMessageDialog(null, String.valueOf(changeHostHeaders));
            requestHelper.sendRequestToGroup(request,montoyaApi,targetGroup,changeHostHeaders);
          
            });
            dispose();
        });
        settingPanel.add(questionComboBox);
        settingPanel.add(headersRadio);
        add(settingPanel, BorderLayout.CENTER);
        add(attackButton, BorderLayout.SOUTH);
        setVisible(true);
    }
    public static void main(String[] args) {
        new targetSelectorJdialog(null,null);
    }
}
