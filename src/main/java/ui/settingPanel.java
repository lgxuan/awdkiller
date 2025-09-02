package ui;

import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.regex.Pattern;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;

import utils.settingsHelper;

public class settingPanel extends JPanel {
    public settingPanel() {
        super(new BorderLayout());
        JPanel controller = new JPanel(new GridLayout(10, 1, 10, 10));

        setBorder(BorderFactory.createTitledBorder("全局设置"));
        JButton button = new JButton("flag正则设置");
        button.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String regex = JOptionPane.showInputDialog("请输入flag正则",settingsHelper.regex);
                // 判断是否能正常编译
                try {
                    if(regex == null) return;
                    Pattern.compile(regex);
                    settingsHelper.setRegex(regex);
                    JOptionPane.showMessageDialog(null, "flag正则设置成功","提示",JOptionPane.INFORMATION_MESSAGE);
                } catch (Exception e1) {
                    JOptionPane.showMessageDialog(null, "flag正则不合法");
                    e1.printStackTrace();
                }
            }
        });
        controller.add(button);
        JPanel threadNumPanel = new JPanel(new GridLayout(1, 2, 10, 10));
        threadNumPanel.setBorder(BorderFactory.createTitledBorder("线程数"));
        JTextField threadNumTextField = new JTextField(String.valueOf(settingsHelper.THREAD_NUM));
        JButton threadNumButton = new JButton("保存");
        threadNumPanel.add(threadNumTextField);
        threadNumButton.addActionListener(e -> {
            try {
                settingsHelper.setTHREAD_NUM(Integer.parseInt(threadNumTextField.getText()));
            } catch (Exception e1) {
                JOptionPane.showMessageDialog(null, "线程数不合法");
            }
        });
        threadNumPanel.add(threadNumButton);
        controller.add(threadNumPanel);
        this.add(controller, BorderLayout.CENTER);
    }
}
