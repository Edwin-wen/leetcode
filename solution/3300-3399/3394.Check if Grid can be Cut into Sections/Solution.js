// ============================================================================
// 3394. 判断网格图能否被切割成块 - 方法一：坐标投影 + 扫描线
// 【算法思路】
// 两条平行切割线把所有互不重叠的矩形分成三块非空区域，等价于矩形在 x 轴或 y 轴上的投影区间合并后至少形成 3 个互不相交（允许端点相接）的独立区间块。
// 分别在 x 轴和 y 轴上构造扫描线事件：起点记为 1（覆盖数 +1），终点记为 0（覆盖数 -1），同坐标时终点 0 排在起点 1 之前以允许在贴边处切割。扫描过程中每当覆盖数 overlap 降回 0 即完成一个独立块，若独立块数 lines >= 3 则存在合法的两条切割线。
// 【图示推演】
// 示例 1: y 轴投影区间 [0,2], [2,4], [2,3], [4,5]
// 扫描线排序后: (0,+1)->(2,-1)[overlap=0, lines=1]->(2,+1)->(2,+1)->(3,-1)->(4,-1)[overlap=0, lines=2]->(4,+1)->(5,-1)[overlap=0, lines=3]
// lines = 3 >= 3（对应 y=2 与 y=4 两条水平切割线）-> 返回 true
// 【复杂度分析】
// 时间复杂度：O(m log m)，其中 m 为矩形数量，主要开销为排序。空间复杂度：O(m)。
//
// 【语言实现说明】
// 本 JavaScript 实现直接按区间起点排序后合并投影区间，维护当前最右端点 longest，每当新区间起点 >= longest 时计数一次独立块。
// ============================================================================

function checkValidCuts(n, rectangles) {
    const check = (arr, getVals) => {
        let [c, longest] = [3, 0];

        for (const x of arr) {
            const [start, end] = getVals(x);

            // 当前区间与前面重叠，扩展当前合并区间的最右端点
            if (start < longest) {
                longest = Math.max(longest, end);
            // 当前区间与前面分离（含贴边），开启新块，凑满 3 块立即返回 true
            } else {
                longest = end;
                if (--c === 0) return true;
            }
        }

        return false;
    };

    const sortByX = ([a], [b]) => a - b;
    const sortByY = ([, a], [, b]) => a - b;
    const getX = ([x1, , x2]) => [x1, x2];
    const getY = ([, y1, , y2]) => [y1, y2];

    // 分别按 x 轴和 y 轴起点排序后检查能否分成至少 3 块
    return check(rectangles.toSorted(sortByX), getX) || check(rectangles.toSorted(sortByY), getY);
}
