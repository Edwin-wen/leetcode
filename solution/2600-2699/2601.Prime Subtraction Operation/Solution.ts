// ============================================================================
// 2601. 质数减法运算 - 方法一：预处理质数 + 二分查找
//
// 【算法思路】
// 1. 先预处理出 1000 以内（或 max(nums) 以内）的所有质数，按升序存入列表 p。
// 2. 从右向左贪心遍历数组：保持右侧元素尽可能大以留给左侧更大空间；若 nums[i] < nums[i + 1] 则无需操作。
// 3. 若 nums[i] >= nums[i + 1]，需减去一个严格大于 nums[i] - nums[i + 1] 且严格小于 nums[i] 的最小质数，在 p 中二分查找该最小质数，若不存在则返回 false。
//
// 【图示推演】
// 示例: nums = [4, 9, 6, 10]
// i=2: nums[2]=6 < 10，跳过
// i=1: nums[1]=9 >= 6，需减 > 3 的最小质数 -> p=5 < 9，nums[1] 变为 4
// i=0: nums[0]=4 >= 4，需减 > 0 的最小质数 -> p=2 < 4，nums[0] 变为 2 -> [2, 4, 6, 10]，返回 true
//
// 【复杂度分析】
// 时间复杂度：O(M * sqrt(M) + n log M)，空间复杂度：O(M)，其中 M = max(nums) <= 1000。
// ============================================================================

function primeSubOperation(nums: number[]): boolean {
    const p: number[] = [];
    // 预处理 1000 以内的升序质数表
    for (let i = 2; i <= 1000; ++i) {
        let ok = true;
        for (const j of p) {
            if (i % j === 0) {
                ok = false;
                break;
            }
        }
        if (ok) {
            p.push(i);
        }
    }
    // 二分查找第一个严格大于 x 的质数下标
    const search = (x: number): number => {
        let l = 0;
        let r = p.length;
        while (l < r) {
            const mid = (l + r) >> 1;
            if (p[mid] > x) {
                r = mid;
            } else {
                l = mid + 1;
            }
        }
        return l;
    };
    const n = nums.length;
    for (let i = n - 2; i >= 0; --i) {
        if (nums[i] < nums[i + 1]) {
            continue;
        }
        // 查找需减去的最小质数并验证其严格小于 nums[i]
        const j = search(nums[i] - nums[i + 1]);
        if (j === p.length || p[j] >= nums[i]) {
            return false;
        }
        nums[i] -= p[j];
    }
    return true;
}
