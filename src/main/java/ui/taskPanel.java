package ui;

import java.awt.BorderLayout;

import javax.swing.BorderFactory;
import javax.swing.JPanel;

public class taskPanel extends JPanel {
    public taskPanel() {
        super(new BorderLayout());
        setBorder(BorderFactory.createTitledBorder("任务面板"));
        
    }
    
}
