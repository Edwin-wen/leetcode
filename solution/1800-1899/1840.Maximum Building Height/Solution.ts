// ============================================================================
// 1840. 最高建筑高度 - 方法一：排序 + 两次传递松弛 + 区间峰值计算
//
// 【算法思路】
// 1. 补充隐含限制：1 号建筑高度为 [1, 0]，若 n 号建筑未在限制中则补充 [n, n - 1]；按建筑编号升序排序。
// 2. 因相邻建筑高度差不超过 1，先从左向右传递限制：r[i][1] = min(r[i][1], r[i-1][1] + r[i][0] - r[i-1][0])；再从右向左传递限制：r[i][1] = min(r[i][1], r[i+1][1] + r[i+1][0] - r[i][0])，得到每个限制点的真实最高高度。
// 3. 相邻两限制点之间先增后减达到最高峰 t，满足 (t - h1) + (t - h2) <= id2 - id1，即 t = (h1 + h2 + id2 - id1) / 2，枚举所有相邻区间取最大值即可。
//
// 【图示推演】
// 以 n = 5, restrictions = [[2,1], [4,1]] 为例：
//   补充并排序：[[1,0], [2,1], [4,1], [5,4]]
//   左->右松弛：[[1,0], [2,1], [4,1], [5,2]]（5号受4号限制：min(4, 1+1)=2）
//   右->左松弛：[[1,0], [2,1], [4,1], [5,2]]
//   各段峰值：[1,2]->1, [2,4]->(1+1+2)/2=2, [4,5]->(1+2+1)/2=2 -> 返回 2
//
// 【复杂度分析】
// - 时间复杂度：O(m log m)，排序限制数组需 O(m log m)，两次传递与峰值枚举均为 O(m)，其中 m 为限制数量。
// - 空间复杂度：O(m)（或 O(log m) 原地排序）。
// ============================================================================

function maxBuilding(n: number, restrictions: number[][]): number {
    // 补充 1 号建筑限制 [1, 0] 并按编号排序
    restrictions.push([1, 0]);
    restrictions.sort((a, b) => a[0] - b[0]);
    if (restrictions[restrictions.length - 1][0] !== n) {
        restrictions.push([n, n - 1]);
    }

    const m = restrictions.length;
    for (let i = 1; i < m; ++i) {
        // 从左向右传递高度差约束
        restrictions[i][1] = Math.min(
            restrictions[i][1],
            restrictions[i - 1][1] + restrictions[i][0] - restrictions[i - 1][0],
        );
    }

    for (let i = m - 2; i >= 0; --i) {
        // 从右向左传递高度差约束
        restrictions[i][1] = Math.min(
            restrictions[i][1],
            restrictions[i + 1][1] + restrictions[i + 1][0] - restrictions[i][0],
        );
    }

    let ans = 0;
    for (let i = 0; i < m - 1; ++i) {
        // 计算相邻两限制点之间的最高峰值高度
        const t = Math.floor(
            (restrictions[i][1] +
                restrictions[i + 1][1] +
                restrictions[i + 1][0] -
                restrictions[i][0]) /
                2,
        );
        ans = Math.max(ans, t);
    }

    return ans;
}
