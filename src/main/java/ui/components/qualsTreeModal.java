package ui.components;

import java.util.List;

import javax.swing.event.EventListenerList;
import javax.swing.event.TreeModelEvent;
import javax.swing.event.TreeModelListener;
import javax.swing.tree.TreeModel;
import javax.swing.tree.TreePath;

import entity.target;
import entity.targetGroup;

/**
 * 把 List<targetGroup> 包装成 JTree 能用的 TreeModel。
 * 第一层节点：每个 targetGroup
 * 第二层节点：每个 targetGroup 里的 target
 */
public class qualsTreeModal implements TreeModel {

    private final List<targetGroup> quals;
    private final EventListenerList listenerList = new EventListenerList();

    public qualsTreeModal(List<targetGroup> quals) {
        this.quals = quals;
    }

    /* ------------------ 对外暴露的增删改方法 ------------------ */

    public void addGroup(targetGroup g) {
        quals.add(g);
        fireRootChanged();
    }
    public void removeTargetByHostAndPort(String host, int port) {
        for (int i = 0; i < quals.size(); i++) {
            targetGroup g = quals.get(i);
            List<target> targets = g.getTargets();
            
            // 找到要删除的target的索引
            int targetIndex = -1;
            for (int j = 0; j < targets.size(); j++) {
                target t = targets.get(j);
                if (host != null && host.equals(t.getHost()) && t.getPort() == port) {
                    targetIndex = j;
                    break;
                }
            }
            
            if (targetIndex >= 0) {
                // 删除target
                targets.remove(targetIndex);
                
                // 发送正确的删除事件
                Object[] path = {getRoot(), g};
                int[] childIndices = {targetIndex};
                Object[] removedChildren = {new target(host, port, false, false)}; // 创建被删除的对象用于事件
                
                TreeModelEvent e = new TreeModelEvent(this, path, childIndices, removedChildren);
                for (TreeModelListener l : listenerList.getListeners(TreeModelListener.class)) {
                    l.treeNodesRemoved(e);
                }
                
                // 如果组变空了，也可以选择刷新整个结构
                if (targets.isEmpty()) {
                    fireRootChanged();
                }
                break; // 找到并删除后就退出循环
            }
        }
    }
    public void removeGroupByName(String name) {
        quals.removeIf(g -> g.getName().equals(name));
        fireRootChanged();
    }
    public void removeGroup(int index) {
        if (index >= 0 && index < quals.size()) {
            quals.remove(index);
            fireRootChanged();
        }
    }

    public void reload() {
        fireRootChanged();
    }

    private void fireRootChanged() {
        Object[] listeners = listenerList.getListenerList();
        TreeModelEvent e = new TreeModelEvent(this, new Object[]{getRoot()});
        for (int i = listeners.length - 2; i >= 0; i -= 2) {
            if (listeners[i] == TreeModelListener.class) {
                ((TreeModelListener) listeners[i + 1]).treeStructureChanged(e);
            }
        }
    }

    /* ------------------ TreeModel 接口实现 ------------------ */

    @Override
    public Object getRoot() {
        return "Root";        // 不可见，因为 JTree.setRootVisible(false)
    }

    @Override
    public int getChildCount(Object parent) {
        if (parent == getRoot()) {
            return quals.size();
        }
        if (parent instanceof targetGroup) {
            return ((targetGroup) parent).getTargets().size();
        }
        return 0;
    }

    @Override
    public Object getChild(Object parent, int index) {
        if (parent == getRoot()) {
            return quals.get(index);
        }
        if (parent instanceof targetGroup) {
            return ((targetGroup) parent).getTargets().get(index);
        }
        return null;
    }

    @Override
    public int getIndexOfChild(Object parent, Object child) {
        if (parent == getRoot()) {
            return quals.indexOf(child);
        }
        if (parent instanceof targetGroup) {
            return ((targetGroup) parent).getTargets().indexOf(child);
        }
        return -1;
    }

    @Override
    public boolean isLeaf(Object node) {
        return node instanceof target;
    }

    @Override
    public void valueForPathChanged(TreePath path, Object newValue) {
        // 如需要支持重命名可在此实现
    }

    @Override
    public void addTreeModelListener(TreeModelListener l) {
        listenerList.add(TreeModelListener.class, l);
    }

    @Override
    public void removeTreeModelListener(TreeModelListener l) {
        listenerList.remove(TreeModelListener.class, l);
    }
}