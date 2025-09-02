package ui.dialog;

import java.awt.BorderLayout;
import java.awt.GridLayout;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JDialog;
import javax.swing.JOptionPane;
import javax.swing.JPanel;

import burp.api.montoya.http.message.requests.HttpRequest;
import entity.targetGroup;
import ui.qualsTreePanel;


public class flagSubmitTemplateJdialog extends JDialog {
    public flagSubmitTemplateJdialog(HttpRequest request) {
        super();
        setTitle("flag提交模板设置");
        setSize(400, 300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
        setModal(true);
        setResizable(false);
        JPanel panel = new JPanel(new BorderLayout());
        JPanel controller = new JPanel(new GridLayout(2, 1, 10, 10));
        controller.setBorder(BorderFactory.createTitledBorder("flag提交模板"));
        JComboBox<String> questionComboBox = new JComboBox<>();
        for (targetGroup g : qualsTreePanel.quals) {
            questionComboBox.addItem(g.getName());
        }
        controller.add(questionComboBox);
        // controller.add(submitButton);
        panel.add(controller, BorderLayout.CENTER);
        JButton submitButton = new JButton("保存");
        submitButton.addActionListener(e -> {
            dispose();
            targetGroup targetGroup = qualsTreePanel.quals.get(questionComboBox.getSelectedIndex());
            targetGroup.setFlagSubmitTemplate(request);
            JOptionPane.showMessageDialog(null, "保存成功");
        });
        panel.add(submitButton, BorderLayout.SOUTH);
        add(panel);
        setVisible(true);
    }
    public static void main(String[] args) {
        new flagSubmitTemplateJdialog(null);
    }
}
