package ui;

import java.awt.BorderLayout;
import java.awt.Component;

import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTabbedPane;
import javax.swing.SwingConstants;

import burp.api.montoya.MontoyaApi;
import burp.api.montoya.core.ByteArray;
import burp.api.montoya.http.message.requests.HttpRequest;
import burp.api.montoya.http.message.responses.HttpResponse;
import burp.api.montoya.ui.UserInterface;
import burp.api.montoya.ui.editor.EditorOptions;
import burp.api.montoya.ui.editor.HttpRequestEditor;
import burp.api.montoya.ui.editor.HttpResponseEditor;
import entity.attackRecord;

/**
 * 请求响应显示面板
 * 使用Burp原生的HttpRequestEditor和HttpResponseEditor来显示请求和响应
 */
public class requestResponsePanel extends JPanel {
    private static final long serialVersionUID = 1L;
    
    private MontoyaApi montoyaApi;
    private HttpRequestEditor requestEditor;
    private HttpResponseEditor responseEditor;
    private JTabbedPane tabbedPane;
    private attackRecord currentRecord;
    
    public requestResponsePanel(MontoyaApi montoyaApi) {
        this.montoyaApi = montoyaApi;
        initializeComponents();
        setupLayout();
    }
    
    private void initializeComponents() {
        // 创建信息标签
   
        // 创建标签页
        tabbedPane = new JTabbedPane();
        
        if (montoyaApi != null) {
            UserInterface userInterface = montoyaApi.userInterface();
            
            // 创建请求编辑器
            requestEditor = userInterface.createHttpRequestEditor(EditorOptions.READ_ONLY);
            tabbedPane.addTab("请求", requestEditor.uiComponent());
            
            // 创建响应编辑器
            responseEditor = userInterface.createHttpResponseEditor(EditorOptions.READ_ONLY);
            tabbedPane.addTab("响应", responseEditor.uiComponent());
        } else {
            // 如果没有MontoyaApi，显示提示信息
            JLabel noApiLabel = new JLabel("MontoyaApi 不可用", SwingConstants.CENTER);
            tabbedPane.addTab("请求", noApiLabel);
            tabbedPane.addTab("响应", new JLabel("MontoyaApi 不可用", SwingConstants.CENTER));
        }
    }
    
    private void setupLayout() {
        setLayout(new BorderLayout());
        // add(infoLabel, BorderLayout.NORTH);
        add(tabbedPane, BorderLayout.CENTER);
    }
    
    /**
     * 显示请求记录的详情
     */
    public void showRequestRecord(attackRecord record) {
        if (record == null) {
            clearDisplay();
            return;
        }
        
        this.currentRecord = record;
        // updateInfoLabel(record);
        
        if (requestEditor != null && responseEditor != null) {
            try {
                // 设置请求内容
                if (record.getRequestBytes() != null && record.getRequestBytes().length > 0) {
                    ByteArray requestByteArray = ByteArray.byteArray(record.getRequestBytes());
                    HttpRequest request = HttpRequest.httpRequest(requestByteArray);
                    requestEditor.setRequest(request);
                } else {
                    requestEditor.setRequest(null);
                }
                
                // 设置响应内容
                if (record.getResponseBytes() != null && record.getResponseBytes().length > 0) {
                    ByteArray responseByteArray = ByteArray.byteArray(record.getResponseBytes());
                    HttpResponse response = HttpResponse.httpResponse(responseByteArray);
                    responseEditor.setResponse(response);
                } else {
                    responseEditor.setResponse(null);
                }
                
            } catch (Exception e) {
                System.err.println("显示请求响应时发生错误: " + e.getMessage());
                e.printStackTrace();
            }
        }
    }
    

    
    /**
     * 清空显示
     */
    public void clearDisplay() {
        this.currentRecord = null;

        if (requestEditor != null) {
            requestEditor.setRequest(null);
        }
        if (responseEditor != null) {
            responseEditor.setResponse(null);
        }
    }
    
    /**
     * 获取当前显示的记录
     */
    public attackRecord getCurrentRecord() {
        return currentRecord;
    }
    
    /**
     * 获取请求编辑器组件（用于外部访问）
     */
    public Component getRequestEditorComponent() {
        return requestEditor != null ? requestEditor.uiComponent() : null;
    }
    
    /**
     * 获取响应编辑器组件（用于外部访问）
     */
    public Component getResponseEditorComponent() {
        return responseEditor != null ? responseEditor.uiComponent() : null;
    }
    
    /**
     * 设置是否可编辑
     */
    public void setEditable(boolean editable) {
        // 注意：这里需要重新创建编辑器，因为EditorOptions在创建时就确定了
        if (montoyaApi != null && requestEditor != null && responseEditor != null) {
            UserInterface userInterface = montoyaApi.userInterface();
            
            // 移除旧的编辑器
            tabbedPane.removeAll();
            
            // 创建新的编辑器（目前只支持只读模式）
            EditorOptions options = EditorOptions.READ_ONLY;
            requestEditor = userInterface.createHttpRequestEditor(options);
            responseEditor = userInterface.createHttpResponseEditor(options);
            
            // 添加到标签页
            tabbedPane.addTab("请求", requestEditor.uiComponent());
            tabbedPane.addTab("响应", responseEditor.uiComponent());
            
            // 如果有当前记录，重新显示
            if (currentRecord != null) {
                showRequestRecord(currentRecord);
            }
        }
    }
}
