// clang-format off
// ============================================================================
// 3361. 两个字符串的切换距离 - 方法一：前缀和（破环成链）
//
// 【算法思路】
// 每位字符 s[i] 变为 t[i] 既可以沿字母表正向移动，也可以反向循环移动，且各位之间相互独立。
// 将长度为 26 的 nextCost 与 previousCost 各自倍增拼接成长度为 52 的链，并构造前缀和数组 s1 与 s2，即可在 O(1) 内查询任意环上弧段的移动代价。
// 对于每对字母 (x, y)，正向代价为 s1[y + (y < x ? 26 : 0)] - s1[x]，反向代价为 s2[x + (x < y ? 26 : 0)] - s2[y]，取较小值累加即可。
//
// 【图示推演】
// 字母表环：a(0) -> b(1) -> ... -> z(25) -> a(26) -> b(27) ...
// s1[i+1] = sum(nextCost[0..i mod 26])，表示从 0 顺时针走到 i+1 的代价
// s2[i+1] = sum(previousCost[1..i+1 mod 26])，表示从 i+1 逆时针走到 0 的代价
// 若 x = 1('b'), y = 0('a')：
//   正向：y < x，目标映射到 y+26 = 26，c1 = s1[26] - s1[1]
//   反向：x >= y，直接相减，c2 = s2[1] - s2[0] = previousCost[1]
//   取 min(c1, c2) 累加到总答案 ans
//
// 【复杂度分析】
// 时间复杂度：O(n + |Sigma|)，其中 n 为字符串长度，|Sigma| = 26。
// 空间复杂度：O(|Sigma|)，用于存储倍增后的两个前缀和数组。
// ============================================================================
// clang-format on

class Solution {
public:
    long long shiftDistance(string s, string t, vector<int>& nextCost, vector<int>& previousCost) {
        int m = 26;
        // 倍增破环成链，s1 为正向切换前缀和，s2 为反向切换前缀和
        vector<long long> s1((m << 1) + 1);
        vector<long long> s2((m << 1) + 1);
        for (int i = 0; i < (m << 1); ++i) {
            // 累计从字母 i 到 i+1 的正向代价与从 i+1 到 i 的反向代价
            s1[i + 1] = s1[i] + nextCost[i % m];
            s2[i + 1] = s2[i] + previousCost[(i + 1) % m];
        }

        long long ans = 0;
        for (int i = 0; i < s.size(); ++i) {
            int x = s[i] - 'a';
            int y = t[i] - 'a';
            // 计算 x 顺时针到 y 的代价 c1（跨过 z 时终点加 26）
            long long c1 = s1[y + (y < x ? m : 0)] - s1[x];
            // 计算 x 逆时针到 y 的代价 c2（跨过 a 时起点加 26）
            long long c2 = s2[x + (x < y ? m : 0)] - s2[y];
            // 两种方向取较小代价累加
            ans += min(c1, c2);
        }

        return ans;
    }
};
