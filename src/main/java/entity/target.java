package entity;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import lombok.Data;

@Data
public class target {
    private String host;
    private int port;
    private boolean isHttps;
    private boolean isEnabled;
    private Map<String,Boolean> isUsed = new HashMap<>();
    private String password = null;
    private List<String> flag = new ArrayList<>();
    public target(String host, int port, boolean isHttps, boolean isEnabled) {
        this.host = host;
        this.port = port;
        this.isHttps = isHttps;
        this.isEnabled = isEnabled;
    }
    // 不用作为构造参数
    private undead undead;
    public synchronized void addFlagRe(String flag){
        if (flag != null && !flag.trim().isEmpty()) {
            this.flag.add(flag);
            this.isUsed.put(flag, false);
        }
    }
    public synchronized String getFlagRe(){
        if (flag == null || flag.isEmpty()){
            return null;
        }
        // 从最新的flag开始查找，找到第一个未使用的flag
        for (int i = flag.size() - 1; i >= 0; i--) {
            String currentFlag = flag.get(i);
            if (currentFlag != null && !isUsed.get(currentFlag)) {
                isUsed.put(currentFlag, true);
                return currentFlag;
            }
        }
        return null;
    }

}
