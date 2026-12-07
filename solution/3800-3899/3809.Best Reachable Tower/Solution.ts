// ============================================================================
// 3809. 最好可到达的塔 - 方法一：一次遍历
// 【算法思路】
// 每座塔是否可到达只取决于它与 center 的曼哈顿距离 |x - cx| + |y - cy| 是否不超过 radius。
// 维护当前最优塔的下标 idx（初始为 -1），遍历所有塔时跳过不可到达的塔。
// 对可到达的塔，依次按质量因子 q 更大、质量相同时坐标 (x, y) 字典序更小的规则更新 idx。
// 【图示推演】
// 示例：towers = [[1,2,5], [2,1,7], [3,1,9]], center = [1,1], radius = 2
//   i=0 (1,2,q=5): dist=|1-1|+|2-1|=1 <= 2 -> idx 更新为 0 (q=5)
//   i=1 (2,1,q=7): dist=|2-1|+|1-1|=1 <= 2 -> q=7 > 5 -> idx 更新为 1 (q=7)
//   i=2 (3,1,q=9): dist=|3-1|+|1-1|=2 <= 2 -> q=9 > 7 -> idx 更新为 2 (q=9)
// 遍历结束，idx=2，返回坐标 [3, 1]
// 【复杂度分析】
// 时间复杂度：O(n)，空间复杂度：O(1)，其中 n 为塔的数量。
// ============================================================================

function bestTower(towers: number[][], center: number[], radius: number): number[] {
    const [cx, cy] = center;
    let idx = -1;
    for (let i = 0; i < towers.length; i++) {
        const [x, y, q] = towers[i];
        // 计算当前塔到中心点的曼哈顿距离
        const dist = Math.abs(x - cx) + Math.abs(y - cy);
        // 超出可达半径时跳过当前塔
        if (dist > radius) {
            continue;
        }
        if (
            idx === -1 ||
            towers[idx][2] < q ||
            (towers[idx][2] === q &&
                // 按质量更大优先、同质量坐标字典序更小的条件更新最优下标
                (x < towers[idx][0] || (x === towers[idx][0] && y < towers[idx][1])))
        ) {
            idx = i;
        }
    }
    // 返回最优塔坐标或无解标记 [-1, -1]
    return idx === -1 ? [-1, -1] : [towers[idx][0], towers[idx][1]];
}
