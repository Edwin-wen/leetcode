// ============================================================================
// 2601. 质数减法运算 - 方法二：预处理素数
//
// 【算法思路】
// 1. 预处理数组 p，使 p[x] 直接表示不小于 x 的最小质数，从而将方法一中的二分查找优化为 O(1) 查表。
// 2. 从右向左贪心遍历 nums：当 nums[i] >= nums[i + 1] 时，直接查表取 prime = p[nums[i] - nums[i + 1] + 1]。
// 3. 若不存在该质数或 prime >= nums[i]，则无法使数组严格递增，返回 false；否则令 nums[i] -= prime。
//
// 【图示推演】
// 示例: nums = [4, 9, 6, 10]，预处理表 p[1]=2, p[2]=2, p[3]=3, p[4]=5, p[5]=5...
// i=2: 6 < 10 跳过
// i=1: 9 >= 6 -> 查 p[9 - 6 + 1] = p[4] = 5 < 9 -> nums[1] = 4
// i=0: 4 >= 4 -> 查 p[4 - 4 + 1] = p[1] = 2 < 4 -> nums[0] = 2，返回 true
//
// 【复杂度分析】
// 时间复杂度：O(M * sqrt(M) + n)，空间复杂度：O(M)，其中 M = max(nums)。
// ============================================================================

function primeSubOperation(nums: number[]): boolean {
    const p: number[] = [];
    const max = Math.max(...nums);

    for (let i = 2; i < max; i++) {
        let isPrime = true;

        for (const x of p) {
            if (i % x === 0) {
                isPrime = false;
                break;
            }
        }

        // 填充查表数组，使 p[k] 为不小于 k 的最小质数
        while (isPrime && p.length <= i) {
            p.push(i);
        }
    }

    for (let i = nums.length - 2; i >= 0; i--) {
        if (nums[i] < nums[i + 1]) continue;

        const [x, next] = [nums[i], nums[i + 1]];
        // O(1) 查表获取严格大于 x - next 的最小质数
        const prime = p[x - next + 1];

        // 若无合法质数或质数不小于 x 则无解
        if (!prime || prime >= x) return false;
        nums[i] -= prime;
    }

    return true;
}
