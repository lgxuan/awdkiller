package entity;

import java.util.List;

import burp.api.montoya.http.message.requests.HttpRequest;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class targetGroup {
    private String name;

    private List<target> targets;

    private Boolean isHttps = false;
    private HttpRequest flagSubmitTemplate = null;
    public targetGroup(String name, List<target> targets, Boolean isHttps) {
        this.name = name;
        this.targets = targets;
        this.isHttps = isHttps;

    }
    public Boolean hasTemplate() {
        if (flagSubmitTemplate != null){
            return true;
        }
        return false;
    }
}
