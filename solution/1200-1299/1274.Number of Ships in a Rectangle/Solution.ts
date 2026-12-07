// ============================================================================
// 1274. 矩形内船只的数目 - 方法一：四叉树分治（递归）
// 【题目描述】
// (此题是 交互式问题 )
//
// 在用笛卡尔坐标系表示的二维海平面上，有一些船。每一艘船都在一个整数点上，且每一个整数点最多只有 1 艘船。
//
// 有一个函数 Sea.hasShips(topRight, bottomLeft) ，输入参数为右上角和左下角两个点的坐标，当且仅当这两个点所表示的矩形区域（包含边界）内至少有一艘船时，这个函数才返回 true ，否则返回 false 。
//
// 给你矩形的右上角 topRight 和左下角 bottomLeft 的坐标，请你返回此矩形内船只的数目。题目保证矩形内 至多只有 10 艘船。
//
// 调用函数 hasShips 超过400次 的提交将被判为 错误答案（Wrong Answer） 。同时，任何尝试绕过评测系统的行为都将被取消比赛资格。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：
// ships = [[1,1],[2,2],[3,3],[5,5]], topRight = [4,4], bottomLeft = [0,0]
// 输出：3
// 解释：在 [0,0] 到 [4,4] 的范围内总共有 3 艘船。
//
// 示例 2:
//
// 输入：ans = [[1,1],[2,2],[3,3]], topRight = [1000,1000], bottomLeft = [0,0]
// 输出：3
//
// 提示：
//
// - ships 数组只用于评测系统内部初始化。你必须“蒙着眼睛”解决这个问题。你无法得知 ships 的信息，所以只能通过调用 hasShips 接口来求解。
//
// - 0 <= bottomLeft[0] <= topRight[0] <= 1000
//
// - 0 <= bottomLeft[1] <= topRight[1] <= 1000
//
// - topRight != bottomLeft
//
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

/**
 * // This is the Sea's API interface.
 * // You should not implement it, or speculate about its implementation
 * class Sea {
 *      hasShips(topRight: number[], bottomLeft: number[]): boolean {}
 * }
 */

function countShips(sea: Sea, topRight: number[], bottomLeft: number[]): number {
    const [x1, y1] = bottomLeft;
    const [x2, y2] = topRight;
    // 非法区域或区域内无船时直接剪枝返回 0
    if (x1 > x2 || y1 > y2 || !sea.hasShips(topRight, bottomLeft)) {
        return 0;
    }
    // 收敛到单个坐标点且有船，返回 1
    if (x1 === x2 && y1 === y2) {
        return 1;
    }
    const midx = (x1 + x2) >> 1;
    const midy = (y1 + y2) >> 1;
    // 划分为四个子矩形递归统计船只总数
    const a = countShips(sea, topRight, [midx + 1, midy + 1]);
    const b = countShips(sea, [midx, y2], [x1, midy + 1]);
    const c = countShips(sea, [midx, midy], bottomLeft);
    const d = countShips(sea, [x2, midy], [midx + 1, y1]);
    return a + b + c + d;
}
