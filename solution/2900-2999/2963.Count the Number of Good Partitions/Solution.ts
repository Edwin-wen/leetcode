// ============================================================================
// 2963. 统计好分割方案的数目 - 方法一：哈希表 + 分组 + 快速幂
//
// 【算法思路】
// 相同数字必须落在同一个子数组中，因此先用哈希表 last 记录每个数字最后一次出现的下标。
// 从左到右扫描数组并维护当前最小不可分割块的右边界 j = max(j, last[nums[i]])；当 i == j 时，说明当前块内所有元素在右侧均不再出现，独立块数 k 加 1。
// 最终数组被切分为 k 个互不重叠的独立块，相邻块之间共有 k - 1 个缝隙可选切或不切，故好分割方案数为 2^(k - 1) mod (10^9 + 7)。
//
// 【图示推演】
// 以 nums = [1, 2, 1, 3] 为例：
//   last = {1: 2, 2: 1, 3: 3}
//   i=0(1): j=max(-1,2)=2
//   i=1(2): j=max(2,1)=2
//   i=2(1): j=max(2,2)=2 == i -> 独立块 [1,2,1] 结束，k=1
//   i=3(3): j=max(2,3)=3 == i -> 独立块 [3] 结束，k=2
//   共 k=2 块，1 条可选切缝 -> 2^(2-1) = 2 种方案
//
// 【复杂度分析】
// 时间复杂度：O(n)，两次线性扫描数组，快速幂耗时 O(log n)。
// 空间复杂度：O(n)，哈希表 last 存储每个数字的末次出现下标。
// ============================================================================

function numberOfGoodPartitions(nums: number[]): number {
    const qpow = (a: number, n: number, mod: number) => {
        let ans = 1;
        for (; n; n >>= 1) {
            if (n & 1) {
                ans = Number((BigInt(ans) * BigInt(a)) % BigInt(mod));
            }
            a = Number((BigInt(a) * BigInt(a)) % BigInt(mod));
        }
        return ans;
    };
    const last: Map<number, number> = new Map();
    const n = nums.length;
    for (let i = 0; i < n; ++i) {
        // 记录每个数字最后一次出现的下标
        last.set(nums[i], i);
    }
    const mod = 1e9 + 7;
    let [j, k] = [-1, 0];
    for (let i = 0; i < n; ++i) {
        // 更新当前最小不可分割块的右边界 j
        j = Math.max(j, last.get(nums[i])!);
        // 到达块右边界时独立块数 k 加 1
        if (i === j) {
            ++k;
        }
    }
    // k 个独立块对应 2^(k - 1) % mod 种好分割方案
    return qpow(2, k - 1, mod);
}
