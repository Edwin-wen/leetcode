// clang-format off
// ============================================================================
// 2052. 将句子分隔成行的最低成本 - 方法二：前缀和 + 动态规划
// 【算法思路】
// 将记忆化搜索改为自底向上的迭代动态规划，避免单词数较多时递归过深。设 f[i] 表示从第 i 个单词开始排版的最小总成本。
// 从 i = n - 1 倒序递推至 0：若从 i 到末尾可放入最后一行则 f[i] = 0；否则枚举下一行起点 j（满足当前行宽度 m <= k），转移 f[i] = min(f[i], f[j] + (k - m)^2)，最终答案为 f[0]。
// 【图示推演】
// 示例：sentence = 「i love leetcode」, k = 12，s = [0, 1, 5, 13]
//   i=2（「leetcode」, 宽 8 <= 12）：f[2] = 0
//   i=1（「love leetcode」, 宽 13 > 12）：仅 j=2 合法，m=4 -> f[1] = f[2] + (12-4)^2 = 64
//   i=0：j=1 得 121+64=185；j=2 得 36+0=36 -> f[0] = 36。
// 【复杂度分析】
// 时间复杂度：O(n^2)，其中 n 为单词数。
// 空间复杂度：O(n)，用于存储前缀和与 DP 数组。
// ============================================================================
// clang-format on

class Solution {
public:
    int minimumCost(string sentence, int k) {
        istringstream iss(sentence);
        vector<int> s = {0};
        string w;
        while (iss >> w) {
            // 构建单词长度前缀和数组 s
            s.push_back(s.back() + (int) w.size());
        }
        int n = s.size() - 1;
        vector<int> f(n);
        for (int i = n - 1; i >= 0; --i) {
            // 从 i 到末尾可作为最后一行，f[i] 保持为 0
            if (s[n] - s[i] + n - i - 1 <= k) {
                continue;
            }
            int ans = INT_MAX;
            for (int j = i + 1; j < n && s[j] - s[i] + j - i - 1 <= k; ++j) {
                int m = s[j] - s[i] + j - i - 1;
                // 倒序 DP 转移：当前行成本 (k - m)^2 加上后续最小成本 f[j]
                ans = min(ans, f[j] + (k - m) * (k - m));
            }
            f[i] = ans;
        }
        return f[0];
    }
};
