// clang-format off
// ============================================================================
// 1900. 最佳运动员的比拼回合 - 方法一：记忆化搜索 + 二进制枚举
//
// 【算法思路】
// 定义状态 dfs(l, r, n) 表示当前共有 n 名运动员、两位最佳运动员位于 0-indexed 下标 l 和 r 时，两人相遇的最早和最晚回合数。若 l + r == n - 1，说明本回合两人直接对决，返回 [1, 1]。
// 否则，令 m = n / 2，用 m 位二进制掩码枚举前 m 场对决的胜负（若 n 为奇数则中间位 m 自动轮空晋级），并强制将 l、r 设为胜者、其对手设为败者。
// 按原顺序重新统计晋级人数 c 以及 l、r 在下一轮的新下标 a、b，递归求解 dfs(a, b, c) 并更新最早/最晚回合数；用三维数组 f[l][r][n]（或 @cache）记忆化结果避免重复搜索。
//
// 【图示推演】
// 示例: n = 5, firstPlayer = 1(l=0), secondPlayer = 3(r=2)
// l+r = 2 != 4 -> m=2, 枚举前2场胜负并强制 l=0, r=2 胜, 对手 4 败, 中间位 2 轮空:
//   第2场 (1 vs 3): 若 1 胜 -> 晋级 [0,1,2], 新状态 (0,2,3), 0+2==2 -> 第2回合相遇
//   第2场 (1 vs 3): 若 3 胜 -> 晋级 [0,2,3], 新状态 (0,1,3) -> 需第3回合相遇 -> 返回 [2, 3]
//
// 【复杂度分析】
// - 时间复杂度：状态数受限于 O(n^3)（n <= 28），每层枚举 2^(n/2) 种胜负组合，配合记忆化在约束范围内高效完成。
// - 空间复杂度：O(n^3)，用于三维记忆化数组 f[30][30][31]。
// ============================================================================
// clang-format on

class Solution {
    static int[][][] f = new int[30][30][31];

    public int[] earliestAndLatest(int n, int firstPlayer, int secondPlayer) {
        return dfs(firstPlayer - 1, secondPlayer - 1, n);
    }

    private int[] dfs(int l, int r, int n) {
        if (f[l][r][n] != 0) {
            return decode(f[l][r][n]);
        }
        // 若 l + r == n - 1，两人本回合直接交手返回 [1, 1]
        if (l + r == n - 1) {
            f[l][r][n] = encode(1, 1);
            return new int[] {1, 1};
        }
        int min = Integer.MAX_VALUE, max = Integer.MIN_VALUE;
        int m = n >> 1;
        // 二进制枚举前 m 场对决的胜负，并强制 l、r 获胜
        for (int i = 0; i < (1 << m); i++) {
            boolean[] win = new boolean[n];
            for (int j = 0; j < m; j++) {
                if (((i >> j) & 1) == 1) {
                    win[j] = true;
                } else {
                    win[n - 1 - j] = true;
                }
            }
            if ((n & 1) == 1) {
                win[m] = true;
            }
            win[n - 1 - l] = win[n - 1 - r] = false;
            win[l] = win[r] = true;
            int a = 0, b = 0, c = 0;
            // 重新编号得到下一轮两人下标 a、b 与总人数 c
            for (int j = 0; j < n; j++) {
                if (j == l) {
                    a = c;
                }
                if (j == r) {
                    b = c;
                }
                if (win[j]) {
                    c++;
                }
            }
            int[] t = dfs(a, b, c);
            min = Math.min(min, t[0] + 1);
            max = Math.max(max, t[1] + 1);
        }
        f[l][r][n] = encode(min, max);
        return new int[] {min, max};
    }

    private int encode(int x, int y) {
        return (x << 8) | y;
    }

    private int[] decode(int val) {
        return new int[] {val >> 8, val & 255};
    }
}
