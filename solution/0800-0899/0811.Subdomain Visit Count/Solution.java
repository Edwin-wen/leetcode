// clang-format off
// ============================================================================
// 811. 子域名访问计数 - 方法一：哈希表
// 【算法思路】
// 每条计数配对域名由访问次数和完整域名两部分组成，用空格分隔，域名各级之间用点号「.」分隔。
// 先解析出访问次数 v，再从空格位置向后扫描；每当遇到空格或点号「.」时，其右侧后缀即为一个合法子域名，将其访问次数在哈希表中累加 v。
// 最后遍历哈希表，将每个子域名及其总访问次数拼接为「次数 域名」格式返回。
// 【图示推演】
// 输入：「9001 discuss.leetcode.com」
//   解析次数 v = 9001
//   遇到空格 -> 后缀「discuss.leetcode.com」 += 9001
//   遇到第一个「.」 -> 后缀「leetcode.com」 += 9001
//   遇到第二个「.」 -> 后缀「com」 += 9001
// 【复杂度分析】
// 时间复杂度：O(L)，其中 L 为 cpdomains 中所有字符串的长度之和。
// 空间复杂度：O(L)，哈希表用于存储所有出现的子域名及其访问次数。
// ============================================================================
// clang-format on

class Solution {
    public List<String> subdomainVisits(String[] cpdomains) {
        // 哈希表 cnt 维护子域名到累计访问次数的映射
        Map<String, Integer> cnt = new HashMap<>();
        for (String s : cpdomains) {
            int i = s.indexOf(" ");
            // 定位空格并解析当前记录的访问次数 v
            int v = Integer.parseInt(s.substring(0, i));
            for (; i < s.length(); ++i) {
                // 空格或点号后面的切片即为完整域名或其父级子域名，更新计数
                if (s.charAt(i) == ' ' || s.charAt(i) == '.') {
                    String t = s.substring(i + 1);
                    cnt.put(t, cnt.getOrDefault(t, 0) + v);
                }
            }
        }
        List<String> ans = new ArrayList<>();
        // 将所有键值对拼接成目标格式的字符串列表
        for (var e : cnt.entrySet()) {
            ans.add(e.getValue() + " " + e.getKey());
        }
        return ans;
    }
}