// clang-format off
// ============================================================================
// 1274. 矩形内船只的数目 - 方法一：四叉树分治（递归）
// 【算法思路】
// 题目保证矩形内至多只有 10 艘船，且提供了区域查询接口 sea.hasShips(topRight, bottomLeft)。
// 采用二维四分治：若当前矩形非法（x1 > x2 或 y1 > y2）或 hasShips 返回 false，直接剪枝返回 0；若退化为单个点且有船，则返回 1。
// 否则以中点 (midx, midy) 将矩形划分为 4 个互不重叠的子矩形，递归统计并相加。
// 【图示推演】
// 矩形 [x1..x2] x [y1..y2] 按 midx=(x1+x2)/2, midy=(y1+y2)/2 四等分：
//   +------------------+------------------+
//   | b: [x1,midx]     | a: [midx+1,x2]   |
//   |    x [midy+1,y2] |    x [midy+1,y2] |
//   +------------------+------------------+
//   | c: [x1,midx]     | d: [midx+1,x2]   |
//   |    x [y1,midy]   |    x [y1,midy]   |
//   +------------------+------------------+
// 无船的子矩形会在入口处被 hasShips 直接剪枝，查询集中在有船路径上。
// 【复杂度分析】
// 时间复杂度：O(C * log(max(m, n)))，其中 C <= 10 为船只数，m, n 为矩形边长；空间复杂度：O(log(max(m, n)))。
// ============================================================================
// clang-format on

/**
 * // This is Sea's API interface.
 * // You should not implement it, or speculate about its implementation
 * class Sea {
 *     public boolean hasShips(int[] topRight, int[] bottomLeft);
 * }
 */

class Solution {
    public int countShips(Sea sea, int[] topRight, int[] bottomLeft) {
        int x1 = bottomLeft[0], y1 = bottomLeft[1];
        int x2 = topRight[0], y2 = topRight[1];
        if (x1 > x2 || y1 > y2) {
            return 0;
        }
        // 调用交互接口剪枝空区域
        if (!sea.hasShips(topRight, bottomLeft)) {
            return 0;
        }
        // 退化为单格且有船，返回 1
        if (x1 == x2 && y1 == y2) {
            return 1;
        }
        int midx = (x1 + x2) >> 1;
        int midy = (y1 + y2) >> 1;
        // 四分矩形，分别递归统计四个子区域内的船只数
        int a = countShips(sea, topRight, new int[] {midx + 1, midy + 1});
        int b = countShips(sea, new int[] {midx, y2}, new int[] {x1, midy + 1});
        int c = countShips(sea, new int[] {midx, midy}, bottomLeft);
        int d = countShips(sea, new int[] {x2, midy}, new int[] {midx + 1, y1});
        return a + b + c + d;
    }
}