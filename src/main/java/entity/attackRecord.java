package entity;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class attackRecord {
    private String time;
    private String target;
    private String length;
    private String flag;
    private byte[] requestBytes;
    private byte[] responseBytes;
    private String groupName;
    public boolean isContainsFlag() {
        return flag != null && flag.length() > 0;
    }
}
