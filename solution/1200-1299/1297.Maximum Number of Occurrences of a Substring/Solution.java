// clang-format off
// ============================================================================
// 1297. 子串的最大出现次数 - 方法一：哈希表 + 枚举
// 【算法思路】
// 若一个更长的合法子串出现了 t 次，则其长度为 minSize 的前缀子串必然也至少出现 t 次，且不同字母数不超过原串。
// 因此无需枚举 maxSize，只需枚举所有长度为 minSize 的子串，用集合判断不同字母数是否 <= maxLetters，并用哈希表统计合法子串出现次数的最大值。
// 【图示推演】
// 示例: s = 「aababcaab」, maxLetters = 2, minSize = 3
// i=0: t=「aab」 -> 字母集{a,b}(2<=2) -> cnt[「aab」]=1, ans=1
// i=1: t=「aba」 -> 字母集{a,b}(2<=2) -> cnt[「aba」]=1, ans=1
// i=2: t=「bab」 -> 字母集{a,b}(2<=2) -> cnt[「bab」]=1, ans=1
// i=3: t=「abc」 -> 字母集{a,b,c}(3>2) -> 跳过
// i=6: t=「aab」 -> 字母集{a,b}(2<=2) -> cnt[「aab」]=2, ans=2
// 最终返回 ans = 2
// 【复杂度分析】
// 时间复杂度：O(n * minSize)，共枚举约 n 个长度为 minSize 的子串。
// 空间复杂度：O(n * minSize)，哈希表存储合法子串。
// ============================================================================
// clang-format on

class Solution {
    public int maxFreq(String s, int maxLetters, int minSize, int maxSize) {
        int ans = 0;
        Map<String, Integer> cnt = new HashMap<>();
        // 枚举所有长度为 minSize 的子串起点
        for (int i = 0; i < s.length() - minSize + 1; ++i) {
            String t = s.substring(i, i + minSize);
            Set<Character> ss = new HashSet<>();
            for (int j = 0; j < minSize; ++j) {
                // 将子串字符加入集合以统计不同字母数
                ss.add(t.charAt(j));
            }
            if (ss.size() <= maxLetters) {
                // 合法子串计数加一并维护最大出现次数
                cnt.merge(t, 1, Integer::sum);
                ans = Math.max(ans, cnt.get(t));
            }
        }
        return ans;
    }
}
