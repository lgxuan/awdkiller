package ui.components;

import java.awt.Component;

import javax.swing.JTree;
import javax.swing.tree.DefaultTreeCellRenderer;

import entity.target;
import entity.targetGroup;

public class qualsTreeRender extends DefaultTreeCellRenderer {
    
    @Override
    public Component getTreeCellRendererComponent(JTree tree, Object value,
            boolean selected, boolean expanded, boolean leaf, int row, boolean hasFocus) {
        
        super.getTreeCellRendererComponent(tree, value, selected, expanded, leaf, row, hasFocus);
        
        if (value instanceof targetGroup) {
            targetGroup group = (targetGroup) value;
            setText(group.getName());
        } else if (value instanceof target) {
            target t = (target) value;
            setText(t.getHost() + ":" + t.getPort());
        }
        return this;
    }
}