// ============================================================================
// 3852. 不同频率的最小数对 - 方法一：哈希表
// 【算法思路】
// 要求 x < y、频次不同且优先最小化 x、其次最小化 y。由于 x 要尽可能小，若存在合法数对，x 必为数组中的最小值。
// 用哈希表 cnt 统计每个数的频次并记录最小值 x，再遍历所有键找出频次与 cnt[x] 不同的最小值 y；若不存在则返回 [-1, -1]。
// 【图示推演】
// 以 nums = [1, 1, 2, 2, 3, 4] 为例：
//   频次统计 cnt = {1:2, 2:2, 3:1, 4:1}，最小值 x = 1 (cnt[1] = 2)
//   遍历键：y=2 (cnt=2, 相同跳过)；y=3 (cnt=1 != 2, minY=3)；y=4 (4 > minY)
//   返回 [1, 3]
// 【复杂度分析】
// 时间复杂度：O(n)，其中 n 为数组 nums 的长度；空间复杂度：O(n)。
// ============================================================================

function minDistinctFreqPair(nums: number[]): number[] {
    const inf = Number.MAX_SAFE_INTEGER;
    // 哈希表统计每个值的频率
    const cnt = new Map<number, number>();

    let x = inf;
    for (const v of nums) {
        cnt.set(v, (cnt.get(v) ?? 0) + 1);
        // 维护数组中的最小值 x
        x = Math.min(x, v);
    }

    let minY = inf;
    for (const [y] of cnt) {
        // 查找频率与 x 不同的最小 y
        if (y < minY && cnt.get(x)! !== cnt.get(y)!) {
            minY = y;
        }
    }

    // 不存在合法数对时返回 [-1, -1]
    return minY === inf ? [-1, -1] : [x, minY];
}
