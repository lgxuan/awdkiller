import burp.api.montoya.BurpExtension;
import burp.api.montoya.MontoyaApi;
import burp.api.montoya.ui.editor.extension.EditorCreationContext;
import burp.api.montoya.ui.editor.extension.ExtensionProvidedHttpRequestEditor;
import burp.api.montoya.ui.editor.extension.HttpRequestEditorProvider;
import ui.mainPanel;
import ui.menus.fromReqAttack;
import ui.reuqestEditor.awdKillerReq;

public class awdKiller implements BurpExtension {
    private static MontoyaApi montoyaApi;
    @Override
    public void initialize(MontoyaApi montoyaApi) {
        awdKiller.montoyaApi = montoyaApi;
        montoyaApi.extension().setName("awd killer");
        mainPanel main = new mainPanel(montoyaApi);
        montoyaApi.userInterface().registerSuiteTab("AWD Killer", main);
        fromReqAttack fromReqAttack = new fromReqAttack(montoyaApi);
        montoyaApi.userInterface().registerContextMenuItemsProvider(fromReqAttack);
        montoyaApi.userInterface().registerHttpRequestEditorProvider(new awdKillerReqProvider());
    }

    private class awdKillerReqProvider implements HttpRequestEditorProvider {
        @Override
        public ExtensionProvidedHttpRequestEditor provideHttpRequestEditor(EditorCreationContext creationContext) {
            return new awdKillerReq(montoyaApi,creationContext);

        }

    }

}