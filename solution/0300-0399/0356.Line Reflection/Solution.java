// clang-format off
// ============================================================================
// 356. 直线镜像 - 方法一：极值中线 + 集合查重
//
// 【题目描述】
// 在一个二维平面空间中，给你 n 个点的坐标。问，是否能找出一条平行于 y 轴的直线，让这些点关于这条直线成镜像排布？
//
// 注意：题目数据中可能有重复的点。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：points = [[1,1],[-1,1]]
// 输出：true
// 解释：可以找出 x = 0 这条线。
//
// 示例 2：
//
// [图示见题面]
//
// 输入：points = [[1,1],[-1,-1]]
// 输出：false
// 解释：无法找出这样一条线。
//
// 提示：
//
// - n == points.length
//
// - 1 <= n <= 10^4
//
// - -10^8 <= points[i][j] <= 10^8
//
// 进阶：你能找到比 O(n^2) 更优的解法吗?
//
// 【算法思路】
// 若所有点关于平行于 y 轴的某条竖直线 x = mid 成镜像对称，则最左端点的横坐标 minX 与最右端点的横坐标 maxX 必然互为镜像，即 mid = (minX + maxX) / 2。
// 令 s = minX + maxX（避免除以 2 产生浮点数误差）。先遍历一次所有点，求得 minX、maxX 并将全部点去重存入集合 pointSet；
// 再遍历每个点 (x, y)，验证其镜像点 (s - x, y) 是否也存在于 pointSet 中。若全部存在则返回 true，否则返回 false。
//
// 【图示推演】
// 以 points = [[1, 1], [-1, 1]] 为例：
//   扫描得到 minX = -1, maxX = 1 -> s = -1 + 1 = 0, pointSet = {(1,1), (-1,1)}
//   检验 (1, 1): 对称点 (0 - 1, 1) = (-1, 1) 在集合中
//   检验 (-1, 1): 对称点 (0 - (-1), 1) = (1, 1) 在集合中 -> 返回 true
//
// 【复杂度分析】
// 时间复杂度：O(n)（基于哈希集合）或 O(n log n)（基于平衡树集合），其中 n 为点数。
// 空间复杂度：O(n)，集合最多存储 n 个坐标点。
// ============================================================================
// clang-format on

class Solution {
    public boolean isReflected(int[][] points) {
        final int inf = 1 << 30;
        int minX = inf, maxX = -inf;
        Set<List<Integer>> pointSet = new HashSet<>();
        for (int[] p : points) {
            // 求取横坐标极值并将点放入 HashSet 去重
            minX = Math.min(minX, p[0]);
            maxX = Math.max(maxX, p[0]);
            pointSet.add(List.of(p[0], p[1]));
        }
        // 对称轴对应的两倍横坐标值 s
        int s = minX + maxX;
        for (int[] p : points) {
            // 验证每个点关于 x = s / 2 的对称点是否都在集合中
            if (!pointSet.contains(List.of(s - p[0], p[1]))) {
                return false;
            }
        }
        return true;
    }
}