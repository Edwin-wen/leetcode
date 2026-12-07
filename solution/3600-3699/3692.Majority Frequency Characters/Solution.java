// clang-format off
// ============================================================================
// 3692. 众数频率字符 - 方法一：哈希表
//
// 【算法思路】
// 1. 先统计字符串 s 中每个小写字母的出现频率 cnt。
// 2. 再用哈希表 f 按频率分组，f[v] 收集所有恰好出现 v 次的字符。
// 3. 遍历 f，找出字符数量最多的频率组；若组大小相同，则选择频率 v 更大的那一组，最后拼接返回。
//
// 【图示推演】
// 示例: s = 「pfpfgi」
//   字符频次: p:2, f:2, g:1, i:1
//   按频次分组 f: {2: ['p', 'f'], 1: ['g', 'i']}
//   比较各组: 组 2 大小=2, 组 1 大小=2 -> 并列最大，选频次更大的组 2
//   返回 「pf」
//
// 【复杂度分析】
// 时间复杂度：O(n + |Σ|)，其中 n 为字符串长度，|Σ| = 26 为字符集大小。
// 空间复杂度：O(|Σ|)，用于存储字符频次和频率分组。
// ============================================================================
// clang-format on

class Solution {
    public String majorityFrequencyGroup(String s) {
        // 统计每个小写字母的出现频次
        int[] cnt = new int[26];
        for (char c : s.toCharArray()) {
            ++cnt[c - 'a'];
        }
        // 按出现频次将字符归入对应的频率组
        Map<Integer, StringBuilder> f = new HashMap<>();
        for (int i = 0; i < cnt.length; ++i) {
            if (cnt[i] > 0) {
                f.computeIfAbsent(cnt[i], k -> new StringBuilder()).append((char) ('a' + i));
            }
        }
        int mx = 0;
        int mv = 0;
        String ans = "";
        for (var e : f.entrySet()) {
            int v = e.getKey();
            var cs = e.getValue();
            // 优先选组大小更大的频率组，大小相同时选频次更高的组
            if (mx < cs.length() || (mx == cs.length() && mv < v)) {
                mx = cs.length();
                mv = v;
                ans = cs.toString();
            }
        }
        return ans;
    }
}
