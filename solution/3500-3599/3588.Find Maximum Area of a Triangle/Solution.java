// clang-format off
// ============================================================================
// 3588. 找到最大三角形面积 - 方法一：枚举 + 哈希表
//
// 【题目描述】
// 给你一个二维数组 coords，大小为 n x 2，表示一个无限笛卡尔平面上 n 个点的坐标。
//
// 找出一个 最大 三角形的 两倍 面积，其中三角形的三个顶点来自 coords 中的任意三个点，并且该三角形至少有一条边与 x 轴或 y 轴平行。严格地说，如果该三角形的最大面积为 A，则返回 2 * A。
//
// 如果不存在这样的三角形，返回 -1。
//
// 注意，三角形的面积 不能 为零。
//
// 示例 1：
//
// 输入： coords = [[1,1],[1,2],[3,2],[3,3]]
//
// 输出： 2
//
// 解释：
//
// [图示见题面]
//
// 图中的三角形的底边为 1，高为 2。因此，它的面积为 1/2 * 底边 * 高 = 1。
//
// 示例 2：
//
// 输入： coords = [[1,1],[2,2],[3,3]]
//
// 输出： -1
//
// 解释：
//
// 唯一可能的三角形的顶点是 (1, 1)、(2, 2) 和 (3, 3)。它的任意边都不与 x 轴或 y 轴平行。
//
// 提示：
//
// - 1 <= n == coords.length <= 10^5
//
// - 1 <= coords[i][0], coords[i][1] <= 10^6
//
// - 所有 coords[i] 都是 唯一 的。
//
// 【算法思路】
// 题目求至少有一条边平行于坐标轴的最大三角形的两倍面积，即 底 × 高。
// 先考虑底边平行于 y 轴的情况：用哈希表 f、g 分别记录每个横坐标 x 对应的最小和最大纵坐标，同时维护全局最小横坐标 mn 与最大横坐标 mx；对每个 x，最长底边为 g[x] - f[x]，最大高为 max(mx - x, x - mn)。
// 再将所有点的横纵坐标互换后重复上述过程，覆盖底边平行于 x 轴的情况；若最终最大面积为 0 则返回 -1。
//
// 【图示推演】
// 以 coords = [[1,1], [1,2], [3,2], [3,3]] 为例：
// 第一次 calc（竖直底边）：mn=1, mx=3
//   x=1: y in [1,2], 底=1, 高=max(3-1, 1-1)=2 -> 2A = 2
//   x=3: y in [2,3], 底=1, 高=max(3-3, 3-1)=2 -> 2A = 2
// 交换坐标后 calc（水平底边）：y=2 上有 x=1,3，底=2, 高=1 -> 2A = 2
// 最终返回 2
//
// 【复杂度分析】
// 时间复杂度 O(n)，空间复杂度 O(n)，其中 n 为点的数量。
// ============================================================================
// clang-format on

class Solution {
    public long maxArea(int[][] coords) {
        long ans = calc(coords);
        for (int[] c : coords) {
            int tmp = c[0];
            // 交换所有点的横纵坐标，复用 calc 处理底边平行于 x 轴的情况
            c[0] = c[1];
            c[1] = tmp;
        }
        ans = Math.max(ans, calc(coords));
        return ans > 0 ? ans : -1;
    }

    private long calc(int[][] coords) {
        int mn = Integer.MAX_VALUE, mx = 0;
        // f 和 g 分别记录每个横坐标 x 对应的最小与最大纵坐标
        Map<Integer, Integer> f = new HashMap<>();
        Map<Integer, Integer> g = new HashMap<>();

        for (int[] c : coords) {
            int x = c[0], y = c[1];
            mn = Math.min(mn, x);
            mx = Math.max(mx, x);
            if (f.containsKey(x)) {
                f.put(x, Math.min(f.get(x), y));
                g.put(x, Math.max(g.get(x), y));
            } else {
                f.put(x, y);
                g.put(x, y);
            }
        }

        long ans = 0;
        for (var e : f.entrySet()) {
            int x = e.getKey();
            int y = e.getValue();
            int d = g.get(x) - y;
            ans = Math.max(ans, (long) d * Math.max(mx - x, x - mn));
        // 以当前 x 上最远两点的纵坐标差为底、到最远横坐标的距离为高更新答案
        }
        return ans;
    }
}
