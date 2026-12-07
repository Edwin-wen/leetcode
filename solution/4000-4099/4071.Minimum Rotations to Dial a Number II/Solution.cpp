// clang-format off
// ============================================================================
// 4071. 拨号的最少旋转次数 II - 方法一：枚举翻转分界点
// 【算法思路】
// 先计算原串所有相邻字符间的最短环形距离之和 total。翻转后缀 s[k..n-1] 不会改变后缀内部任何相邻边的总代价，仅改变起始边或分界边。
// 当 k = 0（整串翻转）时，总代价为 total + dist(0, s[n-1])；当 k > 0 时，原边 (s[k-1], s[k]) 被替换为 (s[k-1], s[n-1])，且仍从 0 拨到 s[0]，总代价为 total - dist(s[k-1], s[k]) + dist(0, s[0]) + dist(s[k-1], s[n-1])（其中 k = n - 1 等价于不翻转）。枚举所有 k 取最小值即可。
// 【图示推演】
// 示例: s = 「1502」, total = dist(1,5)+dist(5,0)+dist(0,2) = 4 + 5 + 2 = 11
// k=0 (翻转为「2051」): dist(0,2) + 11 = 13
// k=1 (翻转为「1205」): 断边(1,5)=4, 接边(1,2)=1, 起边(0,1)=1 -> 11 - 4 + 1 + 1 = 9
// k=2 (翻转为「1520」): 11 - 5 + 1 + 3 = 10 | k=3 (不翻转): 11 - 2 + 1 + 2 = 12
// 取全部候选最小值 -> 返回 9
// 【复杂度分析】
// 时间复杂度：O(n)，空间复杂度：O(1)，其中 n 为字符串 s 的长度。
// ============================================================================
// clang-format on

class Solution {
public:
    int minRotations(int n, string s) {
        int total = 0;
        // 预处理原串所有相邻字符间的最短环形距离总和 total
        for (int i = 1; i < n; ++i) {
            int diff = abs(s[i] - s[i - 1]);
            total += min(diff, 10 - diff);
        }

        char first = s[0];
        char last = s[n - 1];
        int toFirst = min(first - '0', 10 - (first - '0'));
        // 初始化答案为整串翻转 (k = 0) 时的总旋转次数
        int ans = total + min(last - '0', 10 - (last - '0'));

        for (int i = 1; i < n; ++i) {
            char pre = s[i - 1];
            char cur = s[i];
            int diff = abs(pre - cur);
            int edge = min(diff, 10 - diff);
            diff = abs(pre - last);
            int toLast = min(diff, 10 - diff);
            // 枚举后缀翻转起点 i，O(1) 计算断边 (pre, cur) 并接边 (pre, last) 后的总代价
            ans = min(ans, total - edge + toFirst + toLast);
        }

        return ans;
    }
};