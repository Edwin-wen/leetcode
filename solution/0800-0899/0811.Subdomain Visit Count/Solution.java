// clang-format off
// ============================================================================
// 811. 子域名访问计数 - 方法一：哈希表
// 【题目描述】
// 网站域名 "discuss.leetcode.com" 由多个子域名组成。顶级域名为 "com" ，二级域名为 "leetcode.com" ，最低一级为 "discuss.leetcode.com" 。当访问域名 "discuss.leetcode.com" 时，同时也会隐式访问其父域名 "leetcode.com" 以及 "com" 。
//
// 计数配对域名 是遵循 "rep d1.d2.d3" 或 "rep d1.d2" 格式的一个域名表示，其中 rep 表示访问域名的次数，d1.d2.d3 为域名本身。
//
// - 例如，"9001 discuss.leetcode.com" 就是一个 计数配对域名 ，表示 discuss.leetcode.com 被访问了 9001 次。
//
// 给你一个 计数配对域名 组成的数组 cpdomains ，解析得到输入中每个子域名对应的 计数配对域名 ，并以数组形式返回。可以按 任意顺序 返回答案。
//
// 示例 1：
//
// 输入：cpdomains = ["9001 discuss.leetcode.com"]
// 输出：["9001 leetcode.com","9001 discuss.leetcode.com","9001 com"]
// 解释：例子中仅包含一个网站域名："discuss.leetcode.com"。
// 按照前文描述，子域名 "leetcode.com" 和 "com" 都会被访问，所以它们都被访问了 9001 次。
//
// 示例 2：
//
// 输入：cpdomains = ["900 google.mail.com", "50 yahoo.com", "1 intel.mail.com", "5 wiki.org"]
// 输出：["901 mail.com","50 yahoo.com","900 google.mail.com","5 wiki.org","5 org","1 intel.mail.com","951 com"]
// 解释：按照前文描述，会访问 "google.mail.com" 900 次，"yahoo.com" 50 次，"intel.mail.com" 1 次，"wiki.org" 5 次。
// 而对于父域名，会访问 "mail.com" 900 + 1 = 901 次，"com" 900 + 50 + 1 = 951 次，和 "org" 5 次。
//
// 提示：
//
// - 1 <= cpdomain.length <= 100
//
// - 1 <= cpdomain[i].length <= 100
//
// - cpdomain[i] 会遵循 "rep_i d1_i.d2_i.d3_i" 或 "rep_i d1_i.d2_i" 格式
//
// - rep_i 是范围 [1, 10^4] 内的一个整数
//
// - d1_i、d2_i 和 d3_i 由小写英文字母组成
//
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