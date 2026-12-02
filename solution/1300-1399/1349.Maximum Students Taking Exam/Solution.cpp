// clang-format off
// ============================================================================
// 1349. 参加考试的最大学生数 - 方法一：状态压缩 + 记忆化搜索
// 【算法思路】
// 由于列数 n <= 8，可将每一行可用座位压缩为一个 n 位二进制掩码 ss[i]（第 j 位为 1 表示 seats[i][j] == '.'）。
// 定义记忆化搜索 dfs(seat, i) 表示第 i 行当前可用掩码为 seat 时，从第 i 行到末尾最多能坐的学生数：枚举所有与 seat 相容且无左右相邻（(mask & (mask << 1)) == 0）的坐法 mask，再从下一行 ss[i+1] 中屏蔽斜前方位置（~(mask >> 1) 与 ~(mask << 1)）后递归。
// 【图示推演】
// 示例: seats 3x6 -> ss = [010010, 100001, 010010]
// 第 0 行 seat=010010: 选 mask=010010 (cnt=2)
// 屏蔽斜前方后第 1 行 nxt = 100001 & ~100100 & ~001001 = 000000 -> 第 1 行只能坐 0 人
// 第 2 行 seat=010010: 选 mask=010010 (cnt=2) -> 总人数 2 + 0 + 2 = 4
// 【复杂度分析】
// 时间复杂度：O(m * 4^n)，状态数为 O(m * 2^n)，每个状态枚举 2^n 种掩码。
// 空间复杂度：O(m * 2^n)，记忆化数组 f 与递归栈空间。
// ============================================================================
// clang-format on

class Solution {
public:
    int maxStudents(vector<vector<char>>& seats) {
        int m = seats.size();
        int n = seats[0].size();
        vector<int> ss(m);
        vector<vector<int>> f(1 << n, vector<int>(m, -1));
        for (int i = 0; i < m; ++i) {
            for (int j = 0; j < n; ++j) {
                if (seats[i][j] == '.') {
                    // 将第 i 行的可用座位 '.' 压缩为二进制掩码 ss[i]
                    ss[i] |= 1 << j;
                }
            }
        }
        function<int(int, int)> dfs = [&](int seat, int i) -> int {
            if (f[seat][i] != -1) {
                return f[seat][i];
            }
            int ans = 0;
            for (int mask = 0; mask < 1 << n; ++mask) {
                // 剪枝：mask 必须是 seat 的子集且不能有左右相邻的 1
                if ((seat | mask) != seat || (mask & (mask << 1)) != 0) {
                    continue;
                }
                int cnt = __builtin_popcount(mask);
                if (i == m - 1) {
                    ans = max(ans, cnt);
                } else {
                    int nxt = ss[i + 1];
                    nxt &= ~(mask >> 1);
                    nxt &= ~(mask << 1);
                    // 屏蔽当前行 mask 在下一行的左下、右下斜相邻位置后递归
                    ans = max(ans, cnt + dfs(nxt, i + 1));
                }
            }
            return f[seat][i] = ans;
        };
        return dfs(ss[0], 0);
    }
};