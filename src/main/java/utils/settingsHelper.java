package utils;

import java.util.regex.Pattern;

public class settingsHelper {
    public static String regex = "flag\\{[^}]*\\}";
    public static Integer THREAD_NUM = 10;
    public static Pattern flagPattern = Pattern.compile("flag\\{[^}]*\\}");
    public static void setRegex(String regex){
        settingsHelper.regex = regex;
        flagPattern = Pattern.compile(regex);
    }
    public static Integer getTHREAD_NUM(){
        return THREAD_NUM;
    }
    public static void setTHREAD_NUM(Integer threadNum){
        settingsHelper.THREAD_NUM = threadNum;
    }
}
