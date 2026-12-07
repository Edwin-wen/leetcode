// clang-format off
// ============================================================================
// 1240. 铺瓷砖 - 方法一：递归回溯 + 状态压缩
//
// 【题目描述】
// 给定一个大小为 n x m 的长方形，返回贴满矩形所需的整数边正方形的最小数量。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：n = 2, m = 3
// 输出：3
// 解释：需要 3 个正方形来覆盖长方形。
// 2 个 1x1 的正方形
// 1 个 2x2 的正方形
//
// 示例 2：
//
// [图示见题面]
//
// 输入：n = 5, m = 8
// 输出：5
//
// 示例 3：
//
// [图示见题面]
//
// 输入：n = 11, m = 13
// 输出：6
//
// 提示：
//
// - 1 <= n, m <= 13
//
// 【算法思路】
// 由于矩形尺寸 n, m <= 13，可用长度为 n 的整数数组 filled 进行状态压缩，filled[i] 的第 j 位为 1 表示 (i, j) 已被覆盖。
// 按行优先顺序搜索第一个未覆盖的格子 (i, j)：若当前已用块数 t + 1 >= ans 则直接剪枝；否则计算从 (i, j) 出发向下、向右可延伸的最大连续空位长度 mx = min(r, c)。
// 从小到大枚举正方形边长 w = 1..mx，增量将新边框置 1 后递归 (i, j + w, t + 1)；全部尝试完毕后将 mx x mx 区域异或清零回溯。
//
// 【图示推演】
// n = 2, m = 3, 初始 filled = [000, 000], ans = 6
// (0,0) 处 mx = 2:
//   w=1: 铺 [0,0], 递归 (0,1,t=1) -> 后续至少需 5 块或 3 块
//   w=2: 铺 [0..1, 0..1], 递归 (0,2,t=1) -> 铺 2 个 1x1 共 t=3, 更新 ans=3
//
// 【复杂度分析】
// 时间复杂度：最坏指数级，但在 n, m <= 13 与最优性剪枝 t + 1 < ans 下运行极快。
// 空间复杂度：O(n + m)，用于存储行掩码数组 filled 及递归调用栈。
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
        // 最优性剪枝：t + 1 >= ans 时不可能得到更少块数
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
            // 从小到大枚举可放置的正方形边长 w，增量置位并递归
            for (int w = 1; w <= mx; ++w) {
                for (int k = 0; k < w; ++k) {
                    filled[i + w - 1] |= 1 << (j + k);
                    filled[i + k] |= 1 << (j + w - 1);
                }
                dfs(i, j + w, t + 1);
            }
            for (int x = i; x < i + mx; ++x) {
                for (int y = j; y < j + mx; ++y) {
                    // 将 mx x mx 区域异或清零，恢复回溯前状态
                    filled[x] ^= 1 << y;
                }
            }
        }
    }
}