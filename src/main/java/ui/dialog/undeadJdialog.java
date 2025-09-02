package ui.dialog;

import java.awt.BorderLayout;
import java.awt.GridLayout;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JDialog;
import javax.swing.JPanel;
import javax.swing.JRadioButton;

import burp.api.montoya.http.message.requests.HttpRequest;
import entity.targetGroup;
import ui.qualsTreePanel;

public class undeadJdialog extends JDialog {
    public undeadJdialog(HttpRequest request){
        super();
        setTitle("不死马种植");
        setSize(400, 300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
        setModal(true);
        setResizable(false);
        JPanel panel = new JPanel(new BorderLayout());
        JPanel controller = new JPanel(new GridLayout(3, 1, 10, 10));
        controller.setBorder(BorderFactory.createTitledBorder("不死马种植"));
        JComboBox<String> questionComboBox = new JComboBox<>();
        for (targetGroup g : qualsTreePanel.quals) {
            questionComboBox.addItem(g.getName());
        }
        controller.add(questionComboBox);
        // 是否随机密码
        JRadioButton randomPasswordRadio = new JRadioButton("随机连接密码");
        randomPasswordRadio.setSelected(true);
        controller.add(randomPasswordRadio);
        // controller.add(submitButton);
        panel.add(controller, BorderLayout.CENTER);

        JButton submitButton = new JButton("保存");
        submitButton.addActionListener(e -> {
            dispose();
            targetGroup targetGroup = qualsTreePanel.quals.get(questionComboBox.getSelectedIndex());
            
        });
        panel.add(submitButton, BorderLayout.SOUTH);
        add(panel);
        setVisible(true);
    }
    public static void main(String[] args) {
        new undeadJdialog(null);
    }
}
