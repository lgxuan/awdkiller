package ui.dialog;

import java.awt.BorderLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;

import entity.target;
import entity.targetGroup;
import ui.components.qualsTreeModal;
import utils.rangeParser;

public class addQualJdialog extends JDialog {

    public addQualJdialog(qualsTreeModal model) {
        super();
        setTitle("添加题目");
        setSize(500, 300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
        setResizable(false);
        setLayout(new BorderLayout());

        // 参数设置面板
        JPanel controller = new JPanel(new GridBagLayout());
        controller.setBorder(BorderFactory.createTitledBorder("参数设置"));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);

        /* 题目名称 */
        gbc.gridx = 0; gbc.gridy = 0;
        gbc.anchor = GridBagConstraints.EAST;
        controller.add(new JLabel("题目名称："), gbc);

        gbc.gridx = 1; gbc.gridy = 0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1;               // 让输入框占剩余空间
        JTextField nameField = new JTextField();
        controller.add(nameField, gbc);

        /* 目标地址 */
        gbc.gridx = 0; gbc.gridy = 1;
        gbc.fill  = GridBagConstraints.NONE;
        gbc.weightx = 0;
        controller.add(new JLabel("目标地址："), gbc);

        gbc.gridx = 1; gbc.gridy = 1;
        gbc.fill  = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1;
        JTextField targetField = new JTextField();
        controller.add(targetField, gbc);

        gbc.gridx = 1; gbc.gridy = 2;
        gbc.fill  = GridBagConstraints.NONE;
        gbc.weightx = 1;
        controller.add(new JLabel("可用'[]'来指定范围，例如'192.168.1.[1-10]:[8080-8090]'"), gbc);

        gbc.gridx = 0; gbc.gridy = 3;
        gbc.fill  = GridBagConstraints.NONE;
        gbc.weightx = 0;
        controller.add(new JLabel("启用https"), gbc);

        gbc.gridx = 1; gbc.gridy = 3;
        gbc.fill  = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1;
        JCheckBox httpsField = new JCheckBox();
        controller.add(httpsField, gbc);
        gbc.gridx = 0; gbc.gridy = 4;
        gbc.fill  = GridBagConstraints.NONE;
        gbc.weightx = 0;
        controller.add(new JLabel("白名单"), gbc);

        gbc.gridx = 1; gbc.gridy = 4;
        gbc.fill  = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1;
        JTextField whiteListField = new JTextField();
        controller.add(whiteListField, gbc);
        gbc.gridx = 1; gbc.gridy = 5;
        gbc.fill  = GridBagConstraints.NONE;
        gbc.weightx = 1;
        controller.add(new JLabel("每个目标用,分割例如'192.168.1.1:8080,192.168.1.2:8081'"), gbc);
        // 添加按钮
        JButton addButton = new JButton("添加");
        addButton.addActionListener(e -> {
            String name = nameField.getText();
            String target = targetField.getText();
            String whiteList = whiteListField.getText();
            boolean https = httpsField.isSelected();
            targetGroup group = generateTargetGroup(name, target, whiteList, https);
            
            if (group != null) {
                dispose();
                model.addGroup(group);
                JOptionPane.showMessageDialog(this, "添加成功");
            } else {
                JOptionPane.showMessageDialog(this, "添加失败，请检查输入");
            }
            
        });


        add(controller, BorderLayout.CENTER);
        add(addButton, BorderLayout.SOUTH);

        setVisible(true);
    }
    private targetGroup generateTargetGroup(String name, String target, String whiteList, boolean https) {
        if (name.isEmpty() || target.isEmpty()) {
            return null;
        }
        List<String> targets = rangeParser.expand(target);
        List<String> whiteListTargets = whiteList.isEmpty() ? null : Arrays.asList(whiteList.split(","));
        targets.removeIf(t -> whiteListTargets != null && whiteListTargets.contains(t));
        if (targets.isEmpty()) {
            return null;
        }
        List<target> targets1 = new ArrayList<>();
        for (String t : targets) {
            String[] parts = t.split(":");
            if (parts.length != 2) {
                return null;
            }
            String host = parts[0];
            int port = Integer.parseInt(parts[1]);
            target target1 = new target(host, port, https,true);
            targets1.add(target1);
        }
        return new targetGroup(name, targets1, https);
    }
    public static void main(String[] args) {
        new addQualJdialog(null);
    }
}