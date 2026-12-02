// clang-format off
// ============================================================================
// 514. 自由之路 - 方法一：动态规划
//
// 【算法思路】
// 预处理 ring 中每个字母出现的所有下标列表 pos[c]。设 key 长 m、ring 长 n，定义 f[i][j] 为拼写完 key[0..i] 且指针恰好停在 ring[j] 处的最少总步数。
// 首字符从下标 0 旋转至 j 并确认，故 f[0][j] = min(j, n - j) + 1；对于 i >= 1，从上一字符的所有合法位置 k 转移：f[i][j] = min(f[i-1][k] + min(|j-k|, n - |j-k|) + 1)，答案为 f[m-1] 的最小值。
//
// 【图示推演】
// 以 ring = 「godding」(n = 7), key = 「gd」(m = 2) 为例：
// pos['g'] = [0, 6], pos['d'] = [2, 3]
// i=0 ('g'): f[0][0] = min(0, 7)+1 = 1, f[0][6] = min(6, 1)+1 = 2
// i=1 ('d'): j=2 由 k=0 转移得 1 + min(2, 5) + 1 = 4（最小），返回 4
//
// 【复杂度分析】
// 时间复杂度 O(m * n^2)，空间复杂度 O(m * n)。
// ============================================================================
// clang-format on

class Solution {
public:
    int findRotateSteps(string ring, string key) {
        int m = key.size(), n = ring.size();
        vector<int> pos[26];
        for (int j = 0; j < n; ++j) {
            // 预处理 ring 中每个小写字母出现的所有下标位置
            pos[ring[j] - 'a'].push_back(j);
        }
        int f[m][n];
        memset(f, 0x3f, sizeof(f));
        for (int j : pos[key[0] - 'a']) {
            // 初始化拼写首字符：从位置 0 旋转到 j 的最小环距加 1 步确认
            f[0][j] = min(j, n - j) + 1;
        }
        for (int i = 1; i < m; ++i) {
            for (int j : pos[key[i] - 'a']) {
                for (int k : pos[key[i - 1] - 'a']) {
                    // 枚举上一字符落点 k 转移到当前落点 j，加上环上最短旋转步数与 1 步按压
                    f[i][j] = min(f[i][j], f[i - 1][k] + min(abs(j - k), n - abs(j - k)) + 1);
                }
            }
        }
        int ans = 1 << 30;
        for (int j : pos[key[m - 1] - 'a']) {
            ans = min(ans, f[m - 1][j]);
        }
        return ans;
    }
};