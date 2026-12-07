// clang-format off
// ============================================================================
// 3662. 按频率筛选字符 - 方法一：计数
// 【算法思路】
// 第一遍遍历字符串 s，用长度为 26 的计数数组（或哈希表）cnt 统计每个小写字母在整个字符串中出现的总次数。
// 第二遍按原顺序遍历字符串 s，仅将满足 cnt[c] < k 的字符依次追加到结果字符串中，从而保持原相对顺序。
// 【图示推演】
// 示例 s = 「aadbbcccca」, k = 3：
//   频次统计：a:3, d:1, b:2, c:4
//   二次扫描保留 cnt < 3 的字符：d(1), b(2), b(2) -> 返回 「dbb」
// 【复杂度分析】
// 时间复杂度：O(n)，两次线性扫描字符串；空间复杂度：O(|Sigma|)，字符集大小 26。
// ============================================================================
// clang-format on

class Solution {
    public String filterCharacters(String s, int k) {
        int[] cnt = new int[26];
        for (char c : s.toCharArray()) {
            // 统计每个小写字母在字符串中的出现频次
            ++cnt[c - 'a'];
        }
        StringBuilder ans = new StringBuilder();
        for (char c : s.toCharArray()) {
            // 按原顺序筛选出现次数严格小于 k 的字符
            if (cnt[c - 'a'] < k) {
                ans.append(c);
            }
        }
        return ans.toString();
    }
}
