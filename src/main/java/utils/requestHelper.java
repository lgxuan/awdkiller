package utils;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.regex.Matcher;

import javax.swing.JOptionPane;

import burp.api.montoya.MontoyaApi;
import burp.api.montoya.core.ByteArray;
import burp.api.montoya.http.HttpService;
import burp.api.montoya.http.message.HttpRequestResponse;
import burp.api.montoya.http.message.requests.HttpRequest;
import burp.api.montoya.http.message.responses.HttpResponse;
import entity.attackRecord;
import entity.target;
import entity.targetGroup;
import ui.SiteManagerPanel;
import ui.logPanel;

public class requestHelper {
    private final static ExecutorService targetExecutorService = Executors.newFixedThreadPool(settingsHelper.getTHREAD_NUM());
    public static void sendRequestToGroup(HttpRequest request,MontoyaApi montoyaApi,targetGroup targetGroup,Boolean changeHostHeaders){
        targetGroup.getTargets().forEach(target -> {
            targetExecutorService.execute(() -> {
            HttpRequest newReq  = request;
            if(changeHostHeaders) newReq = newReq.withHeader("Host", target.getHost());
            newReq = newReq.withService(HttpService.httpService(target.getHost(), target.getPort(), targetGroup.getIsHttps()));
            sendRequestToTarget(newReq,montoyaApi,target,targetGroup.getName());
            });
        });
    }
    public static void sendRequestToTarget(HttpRequest request,MontoyaApi montoyaApi,target target,String groupName){
        HttpRequestResponse requestResponse = montoyaApi.http().sendRequest(request);
        HttpResponse response = requestResponse.response();
        String responseString = response.toString();
        Matcher matcher = settingsHelper.flagPattern.matcher(responseString);
        String flag = null;
        if (matcher.find()) {
            flag = matcher.group(0);
            target.addFlagRe(flag);
            SiteManagerPanel.appendLog(String.format("[%s][%s] 获得flag %s", groupName,target.getHost()+":"+target.getPort(),flag));
        }
        String time = new SimpleDateFormat("MM-dd HH:mm:ss").format(new Date());
        
        attackRecord record = new attackRecord(time,target.getHost()+":"+target.getPort(),String.valueOf(response.toByteArray().length()),flag,request.toByteArray().getBytes(),response.toByteArray().getBytes(),groupName);
        logPanel.logTableModel.addRecord(record);
    }
    public static void submitFlag(MontoyaApi montoyaApi,String flag,HttpRequest request,String groupName,String targetHostPort){
        montoyaApi.http().sendRequest(request);
        SiteManagerPanel.appendLog(String.format("[%s][%s] 执行了flag提交任务%s", groupName,targetHostPort,flag));
    }
    public static void sendFlagSubmitTemplate(MontoyaApi montoyaApi,targetGroup targetGroup){
        HttpRequest request = targetGroup.getFlagSubmitTemplate();
    
        if (request == null) {
            JOptionPane.showMessageDialog(null, "当前题目无flag提交模板");
            return;
        }
        HttpService service = request.httpService();
        targetGroup.getTargets().forEach(target -> {
            
            // JOptionPane.showMessageDialog(null, target);
            targetExecutorService.execute(() -> {
            String flag = target.getFlagRe();
            String requestString = request.toString();
            requestString = requestString.replace("{{{host}}}", target.getHost());
            requestString = requestString.replace("{{{port}}}", String.valueOf(target.getPort()));
            requestString = requestString.replace("{{{flag}}}", flag);
            // JOptionPane.showMessageDialog(null, requestString);
            HttpRequest newRequest = HttpRequest.httpRequest(service,ByteArray.byteArray(requestString));
            // JOptionPane.showMessageDialog(null, newRequest);
            submitFlag(montoyaApi,flag,newRequest,targetGroup.getName(),target.getHost()+":"+String.valueOf(target.getPort()));
            });
        });
    }
    public static void main(String[] args) {
        target test = new target("192.168.1.1", 80, false, true);
        test.addFlagRe("flag1");
        System.out.println(test);
    }
}
