// ============================================================================
// 2601. 质数减法运算 - 方法二：预处理素数
//
// 【题目描述】
// 给你一个下标从 0 开始的整数数组 nums ，数组长度为 n 。
//
// 你可以执行无限次下述运算：
//
// - 选择一个之前未选过的下标 i ，并选择一个 严格小于 nums[i] 的质数 p ，从 nums[i] 中减去 p 。
//
// 如果你能通过上述运算使得 nums 成为严格递增数组，则返回 true ；否则返回 false 。
//
// 严格递增数组 中的每个元素都严格大于其前面的元素。
//
// 示例 1：
//
// 输入：nums = [4,9,6,10]
// 输出：true
// 解释：
// 在第一次运算中：选择 i = 0 和 p = 3 ，然后从 nums[0] 减去 3 ，nums 变为 [1,9,6,10] 。
// 在第二次运算中：选择 i = 1 和 p = 7 ，然后从 nums[1] 减去 7 ，nums 变为 [1,2,6,10] 。
// 第二次运算后，nums 按严格递增顺序排序，因此答案为 true 。
//
// 示例 2：
//
// 输入：nums = [6,8,11,12]
// 输出：true
// 解释：nums 从一开始就按严格递增顺序排序，因此不需要执行任何运算。
//
// 示例 3：
//
// 输入：nums = [5,8,3]
// 输出：false
// 解释：可以证明，执行运算无法使 nums 按严格递增顺序排序，因此答案是 false 。
//
// 提示：
//
// - 1 <= nums.length <= 1000
//
// - 1 <= nums[i] <= 1000
//
// - nums.length == n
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
