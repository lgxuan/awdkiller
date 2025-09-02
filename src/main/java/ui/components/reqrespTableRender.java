package ui.components;

import java.awt.Color;
import java.awt.Component;

import javax.swing.JLabel;
import javax.swing.JTable;
import javax.swing.table.DefaultTableCellRenderer;

import entity.attackRecord;

/**
 * 请求表格自定义渲染器
 * 用于为包含Flag的行设置绿色背景
 */
public class reqrespTableRender extends DefaultTableCellRenderer {
    private static final long serialVersionUID = 1L;
    
    // 定义颜色
    private static final Color FLAG_BACKGROUND = new Color(220, 255, 220); // 浅绿色背景
    private static final Color FLAG_FOREGROUND = new Color(0, 100, 0);     // 深绿色文字
    private static final Color NORMAL_BACKGROUND = Color.WHITE;             // 正常背景
    private static final Color NORMAL_FOREGROUND = Color.BLACK;             // 正常文字
    private static final Color SELECTED_BACKGROUND = new Color(184, 207, 229); // 选中背景
    
    @Override
    public Component getTableCellRendererComponent(JTable table, Object value,
                                                   boolean isSelected, boolean hasFocus,
                                                   int row, int column) {
        super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
        setHorizontalAlignment(JLabel.CENTER);
        // 获取表格模型中的数据
        reqrespTableModal model = (reqrespTableModal) table.getModel();
        attackRecord record = model.getRecordAt(row);


        if (record != null) {
            if (isSelected) {
                // 选中状态
                setBackground(SELECTED_BACKGROUND);
                setForeground(Color.BLACK);
            } else if (record.isContainsFlag()) {
                // 包含Flag的行用绿色标注
                setBackground(FLAG_BACKGROUND);
                setForeground(FLAG_FOREGROUND);
            } else {
                // 正常行
                setBackground(NORMAL_BACKGROUND);
                setForeground(NORMAL_FOREGROUND);
            }
        } else {
            // 默认样式
            setBackground(NORMAL_BACKGROUND);
            setForeground(NORMAL_FOREGROUND);
        }
        
        return this;
    }
}
