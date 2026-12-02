// clang-format off
// ============================================================================
// 1370. 上升下降字符串 - 方法一：计数 + 模拟
// 【算法思路】
// 用长度为 26 的数组 cnt 统计每个小写字母的出现次数。
// 反复执行两轮扫描：先从 a 到 z 升序遍历，每遇到剩余次数大于 0 的字符就追加到结果并减一；再从 z 到 a 降序遍历执行相同操作，直到结果长度等于原字符串长度。
// 【图示推演】
// s = 「aaaabbbbcccc」 -> cnt: a=4, b=4, c=4
// 第1轮升序: +「abc」(余3,3,3); 降序: +「cba」(余2,2,2)
// 第2轮升序: +「abc」(余1,1,1); 降序: +「cba」(余0,0,0) => 「abccbaabccba」
// 【复杂度分析】
// 时间复杂度：O(n * |Sigma|)，空间复杂度：O(|Sigma|)，其中 n 为字符串长度，|Sigma| = 26。
// ============================================================================
// clang-format on

class Solution {
    public String sortString(String s) {
        int[] cnt = new int[26];
        int n = s.length();
        for (int i = 0; i < n; ++i) {
            // 统计每个字母的出现次数
            cnt[s.charAt(i) - 'a']++;
        }
        StringBuilder sb = new StringBuilder();
        while (sb.length() < n) {
            for (int i = 0; i < 26; ++i) {
                // 升序遍历 a..z 拼接上升段
                if (cnt[i] > 0) {
                    sb.append((char) ('a' + i));
                    --cnt[i];
                }
            }
            for (int i = 25; i >= 0; --i) {
                // 降序遍历 z..a 拼接下降段
                if (cnt[i] > 0) {
                    sb.append((char) ('a' + i));
                    --cnt[i];
                }
            }
        }
        return sb.toString();
    }
}