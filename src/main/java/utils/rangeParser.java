package utils;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class rangeParser {

    // 预编译正则，匹配 [start-end] 形式的区间
    private static final Pattern RANGE_PATTERN = Pattern.compile("\\[(-?\\d+)-(-?\\d+)\\]");

    /**
     * 展开形如 "192.168.1.[1-2]:[8080-8081]" 的字符串
     * 返回 ["192.168.1.1:8080", "192.168.1.1:8081", "192.168.1.2:8080", "192.168.1.2:8081"]
     */
    public static List<String> expand(String input) {
        List<String> result = new ArrayList<>();
        expand0(input, 0, "", result);
        return result;
    }

    /* 递归回溯展开 */
    private static void expand0(String input, int pos, String prefix, List<String> out) {
        Matcher m = RANGE_PATTERN.matcher(input);
        if (!m.find(pos)) {                 // 没有更多区间
            out.add(prefix + input.substring(pos));
            return;
        }
        int start = Integer.parseInt(m.group(1));
        int end   = Integer.parseInt(m.group(2));
        if (start > end) {                  // 容错：小的在前
            int tmp = start; start = end; end = tmp;
        }
        String left = input.substring(pos, m.start()); // 区间前固定部分
        for (int i = start; i <= end; i++) {
            expand0(input, m.end(), prefix + left + i, out);
        }
    }

    /* 简单测试 */
    public static void main(String[] args) {
        List<String> list = expand("192.168.1.[1-10]:[8080-8090]");
        list.forEach(System.out::println);
    }
}