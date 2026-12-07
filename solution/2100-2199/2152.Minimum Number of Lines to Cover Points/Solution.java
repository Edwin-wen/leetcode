// clang-format off
// ============================================================================
// 2152. 穿过所有点的所需最少直线数量 - 方法一：状态压缩 + 记忆化搜索
//
// 【题目描述】
// 给定一个 points 数组，points[i] = [xi, yi] 表示直角坐标系 X-Y 的一个点。
//
// 现在考虑向 X-Y 坐标系中添加 直线，使得每个点 至少 在一条直线上。
//
// 返回能够穿过所有点的所需 最少直线 数量。
//
// 示例 1:
//
// [图示见题面]
//
// 输入: points = [[0,1],[2,3],[4,5],[4,3]]
// 输出: 2
// 解释: 所需最少直线数量为 2 ，一种可能的答案是添加:
// - 一条穿过点 (0, 1) 和 点(4, 5) 的直线
// - 另一条穿过点 (2, 3) 和点 (4, 3) 的直线
//
// 示例 2:
//
// [图示见题面]
//
// 输入: points = [[0,2],[-2,-2],[1,4]]
// 输出: 1
// 解释: 所需最少直线数量为 1 ，唯一的答案是:
// - 一条穿过点 (-2, -2) 和点 (1, 4) 的直线
//
// 提示:
//
// - 1 <= points.length <= 10
//
// - points[i].length == 2
//
// - -100 <= x_i, y_i <= 100
//
// - points 中元素都是唯一的
//
// 【算法思路】
// 点数 n <= 10，可用 n 位二进制整数 state 表示已覆盖的点集，设计记忆化搜索 dfs(state) 表示从当前覆盖状态出发，覆盖剩余所有点所需的最少直线数。
// 每次枚举未覆盖点 i 与另一点 j 确定一条直线，用向量叉积 (x2-x1)*(y3-y1) == (x3-x1)*(y2-y1) 将共线的其他未覆盖点 k 一并置位得到 nxt，递归转移 dfs(nxt) + 1；若仅剩最后一个点 i=n-1 未覆盖，则单独用一条直线覆盖。
//
// 【图示推演】
// 以 points = [(0,1), (2,3), (4,5), (4,3)] (编号 0,1,2,3) 为例：
//   初始 state = 0000：
//   选点0与点1连线 -> 检查点2共线(叉积相等) -> nxt = 0111 (覆盖0,1,2)
//     递归 dfs(0111)：仅剩点3(i=n-1)未覆盖 -> 单独一条线 -> nxt = 1111
//     dfs(1111) = 0 -> dfs(0111) = 1 -> dfs(0000) = min(..., 1 + 1) = 2
//   最终最少需要 2 条直线
//
// 【复杂度分析】
// - 时间复杂度：O(2^n * n^3)，共有 2^n 个状态，每个状态内三重循环枚举直线与共线点。
// - 空间复杂度：O(2^n)，用于记忆化数组 f 与递归栈。
// ============================================================================
// clang-format on

class Solution {
    private int[] f;
    private int[][] points;
    private int n;

    public int minimumLines(int[][] points) {
        n = points.length;
        this.points = points;
        f = new int[1 << n];
        return dfs(0);
    }

    private int dfs(int state) {
        // 全部点已覆盖，返回 0
        if (state == (1 << n) - 1) {
            return 0;
        }
        if (f[state] != 0) {
            return f[state];
        }
        int ans = 1 << 30;
        for (int i = 0; i < n; ++i) {
            if (((state >> i) & 1) == 0) {
                for (int j = i + 1; j < n; ++j) {
                    int nxt = state | 1 << i | 1 << j;
                    for (int k = j + 1; k < n; ++k) {
                        // 将与直线 (i, j) 共线的点 k 一并标记为已覆盖
                        if (((state >> k) & 1) == 0 && check(i, j, k)) {
                            nxt |= 1 << k;
                        }
                    }
                    ans = Math.min(ans, dfs(nxt) + 1);
                }
                // 若最后一个点未被配对覆盖，单独使用一条直线覆盖
                if (i == n - 1) {
                    ans = Math.min(ans, dfs(state | 1 << i) + 1);
                }
            }
        }
        return f[state] = ans;
    }

    private boolean check(int i, int j, int k) {
        int x1 = points[i][0], y1 = points[i][1];
        int x2 = points[j][0], y2 = points[j][1];
        int x3 = points[k][0], y3 = points[k][1];
        // 使用二维向量叉积公式判断三点共线
        return (x2 - x1) * (y3 - y1) == (x3 - x1) * (y2 - y1);
    }
}