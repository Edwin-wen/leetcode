// ============================================================================
// 3583. 统计特殊三元组 - 方法一：枚举中间数字 + 哈希表
//
// 【算法思路】
// 特殊三元组满足 i < j < k 且 nums[i] == nums[k] == nums[j] * 2，枚举中间元素 x = nums[j] 可将复杂度降至线性。
// 使用两个哈希表 left 和 right 分别维护当前位置左侧与右侧各数字的出现频次，初始将所有元素计入 right。
// 从左到右遍历每个 x：先将 right[x] 减 1，累加 left[2x] * right[2x]（取模 10^9 + 7），再将 left[x] 加 1。
//
// 【图示推演】
// 以 nums = [8, 4, 2, 8, 4] 为例：
// 初始 right = {8:2, 4:2, 2:1}, left = {}
// x=8: right[8]->1, left[16]*right[16]=0, left[8]->1
// x=4: right[4]->1, left[8]*right[8]=1*1=1, left[4]->1 (ans=1)
// x=2: right[2]->0, left[4]*right[4]=1*1=1, left[2]->1 (ans=2)
// 后续 x=8, 4 均无匹配，最终 ans = 2
//
// 【复杂度分析】
// 时间复杂度 O(n)，空间复杂度 O(n)，其中 n 为数组长度。
// ============================================================================

function specialTriplets(nums: number[]): number {
    // left 与 right 分别统计当前元素左侧与右侧各数值的出现次数
    const left = new Map<number, number>();
    const right = new Map<number, number>();
    for (const x of nums) {
        right.set(x, (right.get(x) || 0) + 1);
    }
    let ans = 0;
    const mod = 1e9 + 7;
    for (const x of nums) {
        // 当前元素作为中间值，先从右侧频次表中移除
        right.set(x, (right.get(x) || 0) - 1);
        const lx = left.get(x * 2) || 0;
        const rx = right.get(x * 2) || 0;
        // 累加左右两侧值为 2*x 的组合数并取模
        ans = (ans + ((lx * rx) % mod)) % mod;
        // 将当前元素计入左侧频次表
        left.set(x, (left.get(x) || 0) + 1);
    }
    return ans;
}
