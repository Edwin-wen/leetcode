// clang-format off
// ============================================================================
// 3144. 分割字符频率相等的最少子字符串 - 方法四：动态规划 + 哈希表
//
// 【算法思路】
// 采用后缀迭代动态规划，定义 f[i] 表示后缀 s[i..n-1] 的最少平衡分割数，边界 f[n] = 0，从 i = n - 1 倒序递推至 0。
// 对每个起点 i 向右枚举 j，维护字符计数 cnt 与频次分布表 freq；当 freq.size() == 1 时，s[i..j] 为平衡子串，用 1 + f[j+1] 更新 f[i]，最终返回 f[0]。
//
// 【图示推演】
// 示例：s = 「fabccddg」，f[8] = 0
//   i=7 (「g」): freq={1:1} -> f[7] = 1 + f[8] = 1
//   i=3, j=6 (「ccdd」): freq={2:2} -> f[3] = 1 + f[7] = 2
//   i=0, j=2 (「fab」): freq={1:3} -> f[0] = 1 + f[3] = 3
//
// 【复杂度分析】
// 时间复杂度：O(n^2)，外层倒序枚举起点，内层向右扩展并 O(1) 更新哈希表。
// 空间复杂度：O(n + |Σ|)，一维 DP 数组 f 及当前层计数表。
// ============================================================================
// clang-format on

class Solution {
public:
    int minimumSubstringsInPartition(string s) {
        int n = s.size();
        vector<int> f(n + 1);
        // 从右往左倒序计算后缀最少分割数 f[i]
        for (int i = n - 1; i >= 0; --i) {
            int cnt[26]{};
            unordered_map<int, int> freq;
            int ans = n - i;
            for (int j = i; j < n; ++j) {
                int k = s[j] - 'a';
                // 更新字符频次并维护频次计数表 freq
                if (cnt[k]) {
                    freq[cnt[k]]--;
                    if (freq[cnt[k]] == 0) {
                        freq.erase(cnt[k]);
                    }
                }
                ++cnt[k];
                ++freq[cnt[k]];
                // freq 大小为 1 表示 s[i..j] 平衡，用 1 + f[j+1] 更新
                if (freq.size() == 1) {
                    ans = min(ans, 1 + f[j + 1]);
                }
            }
            f[i] = ans;
        }
        return f[0];
    }
};
