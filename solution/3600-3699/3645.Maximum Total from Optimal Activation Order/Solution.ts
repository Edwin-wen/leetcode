// ============================================================================
// 3645. 最优激活顺序得到的最大总和 - 方法一：按 limit 分组 + 贪心排序
// 【算法思路】
// 激活元素后若活跃数达到 x，所有 limit <= x 的元素都会永久失效。按 limit 从小到大依次激活时，同一 limit 组内至多可激活 limit 个元素，且激活满额后该组元素恰好全部变为非活跃，不占用后续更大 limit 组的名额。
// 因此各 limit 组彼此独立：用哈希表按 limit 分组收集对应的 value，对每组按价值降序排序后，贪心取前 min(lim, 组大小) 个元素求和即可。
// 【图示推演】
// 示例 value = [3, 5, 8], limit = [2, 1, 3]：
//   分组：lim=1 -> [5]；lim=2 -> [3]；lim=3 -> [8]
//   lim=1 取前 1 大：5；lim=2 取前 2 大：3；lim=3 取前 3 大：8
//   总和 = 5 + 3 + 8 = 16
// 【复杂度分析】
// 时间复杂度：O(n log n)，各组排序总耗时；空间复杂度：O(n)，哈希表存储分组元素。
// ============================================================================

function maxTotal(value: number[], limit: number[]): number {
    const g = new Map<number, number[]>();
    for (let i = 0; i < value.length; i++) {
        if (!g.has(limit[i])) {
            g.set(limit[i], []);
        }
        // 按 limit 分组收集对应元素的价值
        g.get(limit[i])!.push(value[i]);
    }
    let ans = 0;
    for (const [lim, vs] of g) {
        vs.sort((a, b) => b - a);
        // 降序排序后取前 lim 个最大价值求和
        ans += vs.slice(0, lim).reduce((acc, v) => acc + v, 0);
    }
    return ans;
}
