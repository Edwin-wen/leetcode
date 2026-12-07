// clang-format off
// ============================================================================
// 3625. 统计梯形的数目 II - 方法一：哈希表 + 枚举
// 【题目描述】
// 给你一个二维整数数组 points，其中 points[i] = [x_i, y_i] 表示第 i 个点在笛卡尔平面上的坐标。
//
// 返回可以从 points 中任意选择四个不同点组成的梯形的数量。
//
// 梯形 是一种凸四边形，具有 至少一对 平行边。两条直线平行当且仅当它们的斜率相同。
//
// 示例 1：
//
// 输入： points = [[-3,2],[3,0],[2,3],[3,2],[2,-3]]
//
// 输出： 2
//
// 解释：
//
// [图示见题面] [图示见题面]
//
// 有两种不同方式选择四个点组成一个梯形：
//
// - 点 [-3,2], [2,3], [3,2], [2,-3] 组成一个梯形。
//
// - 点 [2,3], [3,2], [3,0], [2,-3] 组成另一个梯形。
//
// 示例 2：
//
// 输入： points = [[0,0],[1,0],[0,1],[2,1]]
//
// 输出： 1
//
// 解释：
//
// [图示见题面]
//
// 只有一种方式可以组成一个梯形。
//
// 提示：
//
// - 4 <= points.length <= 500
//
// - –1000 <= x_i, y_i <= 1000
//
// - 所有点两两不同。
//
// 【算法思路】
// 枚举所有点对，计算两点连线的斜率 k 与截距 b（垂直线记 k 为极大值、b = x1），用 cnt1[k][b] 统计每条直线上的点对数；同一斜率 k 下，不同截距 b 的点对两两组合可构成至少有一对平行边的梯形。
// 由于平行四边形有两对平行边，在 cnt1 中会被重复统计两次；利用「平行四边形对角线中点重合且斜率不同」的性质，用 cnt2[p][k] 统计中点编码 p 与斜率 k 的点对数，将同一中点下不同斜率的点对组合数从答案中扣除一次即可去重。
// 【图示推演】
// 点对 (x1,y1),(x2,y2) -> 直线 (k, b) 与中点编码 p=(x1+x2+2000)*4001+(y1+y2+2000)：
//   cnt1[k] 中不同截距计数 t1, t2, ... -> 累加 sum(s * t) 得所有含平行边的四边形（平行四边形计 2 次）
//   cnt2[p] 中不同斜率计数 t1, t2, ... -> 扣除 sum(s * t) 恰好减去每个平行四边形多计的 1 次
// 【复杂度分析】
// 时间复杂度：O(n^2)，枚举所有点对并遍历哈希表；空间复杂度：O(n^2)，哈希表最多存储 O(n^2) 条点对信息。
// ============================================================================
// clang-format on

class Solution {
    public int countTrapezoids(int[][] points) {
        int n = points.length;
        Map<Double, Map<Double, Integer>> cnt1 = new HashMap<>(n * n);
        Map<Integer, Map<Double, Integer>> cnt2 = new HashMap<>(n * n);

        for (int i = 0; i < n; ++i) {
            int x1 = points[i][0], y1 = points[i][1];
            for (int j = 0; j < i; ++j) {
                int x2 = points[j][0], y2 = points[j][1];
                // 计算点对连线的斜率 k 与截距 b，垂直线用 Double.MAX_VALUE 表示
                int dx = x2 - x1, dy = y2 - y1;
                double k = dx == 0 ? Double.MAX_VALUE : 1.0 * dy / dx;
                // 规范化 -0.0 为 0.0，避免 HashMap 键值不一致
                double b = dx == 0 ? x1 : 1.0 * (y1 * dx - x1 * dy) / dx;
                if (k == -0.0) {
                    k = 0.0;
                }
                if (b == -0.0) {
                    b = 0.0;
                }
                cnt1.computeIfAbsent(k, _ -> new HashMap<>()).merge(b, 1, Integer::sum);
                // 平移并编码中点坐标，步长 4001 避免哈希冲突
                int p = (x1 + x2 + 2000) * 4001 + (y1 + y2 + 2000);
                cnt2.computeIfAbsent(p, _ -> new HashMap<>()).merge(k, 1, Integer::sum);
            }
        }

        int ans = 0;
        for (var e : cnt1.values()) {
            int s = 0;
            for (int t : e.values()) {
                // 统计同斜率不同截距的点对组合数，随后在 cnt2 中扣除平行四边形重复计数
                ans += s * t;
                s += t;
            }
        }
        for (var e : cnt2.values()) {
            int s = 0;
            for (int t : e.values()) {
                ans -= s * t;
                s += t;
            }
        }
        return ans;
    }
}
