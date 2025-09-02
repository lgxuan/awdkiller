

 package ui.reuqestEditor;

 import java.awt.BorderLayout;
import java.awt.Component;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextArea;

import burp.api.montoya.MontoyaApi;
import burp.api.montoya.http.message.HttpRequestResponse;
import burp.api.montoya.http.message.params.ParsedHttpParameter;
import burp.api.montoya.http.message.requests.HttpRequest;
import burp.api.montoya.ui.Selection;
import burp.api.montoya.ui.editor.RawEditor;
import burp.api.montoya.ui.editor.extension.EditorCreationContext;
import burp.api.montoya.ui.editor.extension.ExtensionProvidedHttpRequestEditor;
import ui.dialog.flagSubmitTemplateJdialog;

 public class awdKillerReq implements ExtensionProvidedHttpRequestEditor
 {
    private final JPanel mainPanel;
     private RawEditor requestEditor;
     private HttpRequestResponse requestResponse;
    //  private final MontoyaApi api;
    private final List<String> flagLabelString = new ArrayList<>(Arrays.asList("flag提交模板设置，有三个占位符可用{{{host}}}、{{{port}}}、{{{flag}}},分别代表目标主机、目标端口、flag，占位符可加载请求的任意位置,必须有{{{flag}}}占位符", 
    "针对php从eval函数种植不死马,占位符可用{{{eval}}},必须有{{{eval}}}占位符", 
    "针对php从命令执行种植不死马,占位符可用{{{cmd}}},必须有{{{cmd}}}占位符"));
     private ParsedHttpParameter parsedHttpParameter;
 
     public awdKillerReq(MontoyaApi api, EditorCreationContext creationContext)
     {
        mainPanel = new JPanel(new BorderLayout());
        requestEditor = api.userInterface().createRawEditor();
        JPanel headerPanel = new JPanel(new BorderLayout());
        JComboBox<String> cooperationComboBox = new JComboBox<>(new String[]{"flag提交模板设置","php不死马[从eval获取]", "php不死马[从命令执行获取]"});
        JTextArea hintLabel = new JTextArea(flagLabelString.get(0));
        // hintLabel.setBorder(null);
        hintLabel.setLineWrap(true);        // 自动换行
        hintLabel.setWrapStyleWord(true);   // 按单词换行
        hintLabel.setOpaque(false);         // 透明背景
        hintLabel.setEditable(false);       // 不可编辑
        hintLabel.setFocusable(false);      // 不可获取焦点
        hintLabel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));          // 去掉边框
        hintLabel.setFont(new JLabel().getFont()); // 使用 JLabel 的字体
        cooperationComboBox.addActionListener(e -> {
            String selectedItem = (String) cooperationComboBox.getSelectedItem();
            if (selectedItem.equals("flag提交模板设置")) {
                hintLabel.setText(flagLabelString.get(0));
            } else if (selectedItem.equals("php不死马[从eval获取]")) {
                hintLabel.setText(flagLabelString.get(1));
            } else if (selectedItem.equals("php不死马[从命令执行获取]")) {
                hintLabel.setText(flagLabelString.get(2));
            }
        });
        JButton submitButton = new JButton("提交");
        submitButton.addActionListener(e -> {
            String selectedItem = (String) cooperationComboBox.getSelectedItem();
            if (selectedItem.equals("flag提交模板设置")) {
                new flagSubmitTemplateJdialog(requestResponse.request());
            } else if (selectedItem.equals("php不死马[eval]")) {
          
            } else if (selectedItem.equals("php不死马[命令执行]")) {
              
            }
        });
        headerPanel.add(cooperationComboBox, BorderLayout.NORTH);
        headerPanel.add(hintLabel, BorderLayout.CENTER);
        mainPanel.add(headerPanel, BorderLayout.NORTH);
        mainPanel.add(submitButton, BorderLayout.SOUTH);
        mainPanel.add(requestEditor.uiComponent(), BorderLayout.CENTER);
     }
 
     @Override
     public HttpRequest getRequest()
     {
         return requestResponse.request();
     }
 
     @Override
     public void setRequestResponse(HttpRequestResponse requestResponse)
     {
         this.requestResponse = requestResponse;
         this.requestEditor.setContents(requestResponse.request().toByteArray());
     }
 
     @Override
     public boolean isEnabledFor(HttpRequestResponse requestResponse)
     {
         return true;
     }
 
     @Override
     public String caption()
     {
         return "从该请求操作";
     }
 
     @Override
     public Component uiComponent()
     {
         return mainPanel;
     }
 
     @Override
     public Selection selectedData()
     {
         return requestEditor.selection().isPresent() ? requestEditor.selection().get() : null;
     }
 
     @Override
     public boolean isModified()
     {
         return requestEditor.isModified();
     }
 }