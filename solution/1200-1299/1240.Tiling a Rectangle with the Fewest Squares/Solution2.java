// clang-format off
// ============================================================================
// 1240. 铺瓷砖 - 方法二：从大到小枚举 + 状态压缩回溯
//
// 【算法思路】
// 在方法一的状态压缩与最优性剪枝基础上，优化正方形边长的枚举顺序：优先尝试更大的正方形，以便更快覆盖大面积空洞并尽早收紧上界 ans，使剪枝更早生效。
// 在 (i, j) 处算出最大可放边长 mx 后，先一次性将整个 mx x mx 区域的掩码置 1。
// 随后按 w = mx 递减至 1：先递归 dfs(i, j + w, t + 1)，再通过异或剥离当前最外层的第 w 行与第 w 列边框，自然过渡到边长 w - 1 的状态，循环结束时恰好完全恢复现场。
//
// 【图示推演】
// n = 2, m = 3, (0,0) 处 mx = 2
// 先整体填充 2x2 区域 -> w=2 优先递归 (0,2,t=1) 迅速得到 ans = 3
// 异或剥离外框 (0,1),(1,0),(1,1) -> 仅剩 1x1 区域，w=1 递归 (0,1,t=1)
// 再次剥离 (0,0) -> 区域完全复原，且因 ans=3 后续大量分支被 t+1<ans 剪枝
//
// 【复杂度分析】
// 时间复杂度：最坏指数级，但从大到小枚举显著提前剪枝，实际搜索节点远少于方法一。
// 空间复杂度：O(n + m)，用于存储行状态掩码与递归栈。
// ============================================================================
// clang-format on

class Solution {
    private int n;
    private int m;
    private int[] filled;
    private int ans;

    public int tilingRectangle(int n, int m) {
        this.n = n;
        this.m = m;
        ans = n * m;
        filled = new int[n];
        dfs(0, 0, 0);
        return ans;
    }

    private void dfs(int i, int j, int t) {
        if (j == m) {
            ++i;
            j = 0;
        }
        if (i == n) {
            ans = t;
            return;
        }
        if ((filled[i] >> j & 1) == 1) {
            dfs(i, j + 1, t);
        // 剪枝：再放一块无法优于当前最优解 ans 则停止
        } else if (t + 1 < ans) {
            int r = 0, c = 0;
            for (int k = i; k < n; ++k) {
                if ((filled[k] >> j & 1) == 1) {
                    break;
                }
                ++r;
            }
            for (int k = j; k < m; ++k) {
                if ((filled[i] >> k & 1) == 1) {
                    break;
                }
                ++c;
            }
            int mx = Math.min(r, c);
            for (int x = i; x < i + mx; ++x) {
                for (int y = j; y < j + mx; ++y) {
                    // 预先填满 mx x mx 最大正方形区域
                    filled[x] |= 1 << y;
                }
            }
            for (int w = mx; w > 0; --w) {
                dfs(i, j + w, t + 1);
                for (int k = 0; k < w; ++k) {
                    // 从大到小枚举 w，递归返回后异或剥离当前最外层边框
                    filled[i + w - 1] ^= 1 << (j + k);
                    if (k < w - 1) {
                        filled[i + k] ^= 1 << (j + w - 1);
                    }
                }
            }
        }
    }
}