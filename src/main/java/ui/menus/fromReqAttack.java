package ui.menus;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;

import javax.swing.JMenuItem;
import javax.swing.JOptionPane;

import burp.api.montoya.MontoyaApi;
import burp.api.montoya.http.message.HttpRequestResponse;
import burp.api.montoya.http.message.requests.HttpRequest;
import burp.api.montoya.ui.contextmenu.ContextMenuEvent;
import burp.api.montoya.ui.contextmenu.ContextMenuItemsProvider;
import ui.dialog.targetSelectorJdialog;

public class fromReqAttack implements ContextMenuItemsProvider{

    private MontoyaApi montoyaApi;
    public fromReqAttack(MontoyaApi montoyaApi) {
        this.montoyaApi = montoyaApi;
    }   
    @Override
    public List provideMenuItems(ContextMenuEvent event) {
        ArrayList<JMenuItem> menus = new ArrayList<>();
        JMenuItem TestJMenuItem = new JMenuItem("根据该请求发起攻击");
        TestJMenuItem.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                event.messageEditorRequestResponse().ifPresent(requestResponse -> {
                    HttpRequestResponse requestResponse2 = requestResponse.requestResponse();
                    HttpRequest request = requestResponse2.request();
                    new targetSelectorJdialog(request,montoyaApi);
                });
                event.selectedRequestResponses().forEach(requestResponse -> {
                    JOptionPane.showMessageDialog(null, requestResponse.request().url());
                });
            }
        });
        menus.add(TestJMenuItem);
        return menus;
    }
}