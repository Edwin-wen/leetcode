// ============================================================================
// 3946. 购买最多物品数目 I - 方法一：动态规划（0-1 背包）
//
// 【算法思路】
// 每种物品只有第一次购买会触发免费赠送（自身 1 件加上所有满足 factor_i 整除 factor_j 的物品 j，合计 cnt 件），后续重复购买不再触发赠送，因此应将「首次购买」与「剩余预算重复购买最便宜物品」拆开处理。
// 对所有物品做 0-1 背包：f[j] 表示首次购买阶段花费至多 j 预算能获得的最大物品总数。最后枚举首次购买花费 i，用剩余预算 (budget - i) 全部购买最便宜单价 mn 的物品，取 f[i] + floor((budget - i) / mn) 的最大值。
//
// 【图示推演】
// 示例：items = [[6,2], [2,6], [3,4]], budget = 9, mn = 2
// 各物品首次购买收益 cnt：factor=6 -> 1, factor=2 -> 2 (6,2), factor=3 -> 2 (6,3)
// 0-1 背包后：f[4]=2 (买物品2得2件), 剩余预算 9-4=5 可买 floor(5/2)=2 件最便宜物品
// 总计 2 + 2 = 4，为所有预算分配方案中的最大值
//
// 【复杂度分析】
// 时间复杂度：O(n^2 + n * budget)，其中 n 为物品种数，统计整除关系 O(n^2)，0-1 背包 O(n * budget)。
// 空间复杂度：O(budget)，一维滚动数组 f 大小为 budget + 1。
// ============================================================================

function maximumSaleItems(items: number[][], budget: number): number {
    const f: number[] = new Array(budget + 1).fill(0);
    let mn: number = Infinity;

    for (const [factor, price] of items) {
        mn = Math.min(mn, price);

        let cnt = 0;
        for (const [factor_j, _] of items) {
            // 统计当前因子可整除的物品总数作为首次购买收益
            if (factor_j % factor === 0) {
                cnt++;
            }
        }

        // 倒序遍历预算执行 0-1 背包转移
        for (let j = budget; j >= price; j--) {
            f[j] = Math.max(f[j], f[j - price] + cnt);
        }
    }

    let ans = 0;
    for (let i = 0; i <= budget; i++) {
        // 结合剩余预算购买最便宜物品的数量更新最大值
        ans = Math.max(ans, f[i] + Math.floor((budget - i) / mn));
    }

    return ans;
}
