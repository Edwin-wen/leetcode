// ============================================================================
// 2366. 将数组排序的最少替换次数 - 方法一：贪心
//
// 【算法思路】
// 为使数组非递减且拆分次数最少，右侧元素应尽量保持最大，因此从右向左遍历并维护右侧允许的最大上界 mx（初始为 nums[n-1]）。
// 若 nums[i] <= mx 无需拆分，直接更新 mx = nums[i]；否则至少需拆分为 k = ceil(nums[i] / mx) 个不超过 mx 的正整数，消耗 k - 1 次操作，为给左侧留出尽可能大的上界，应尽量均匀拆分，使最小一份为 floor(nums[i] / k)，更新 mx = floor(nums[i] / k)。
//
// 【图示推演】
// 示例：nums = [3, 9, 3]
// 1. 初始 mx = nums[2] = 3, ans = 0
// 2. i=1: nums[1]=9 > mx=3 -> k = ceil(9/3) = 3，ans += 2，mx = 9//3 = 3
// 3. i=0: nums[0]=3 <= mx=3 -> 不拆，mx = 3 -> 返回 2
//
// 【复杂度分析】
// 时间复杂度：O(n)，从右到左线性扫描数组一次。
// 空间复杂度：O(1)，仅使用常数额外变量。
// ============================================================================

function minimumReplacement(nums: number[]): number {
    const n = nums.length;
    let mx = nums[n - 1];
    let ans = 0;
    for (let i = n - 2; i >= 0; --i) {
        if (nums[i] <= mx) {
            mx = nums[i];
            continue;
        }
        // 计算最少拆分段数 k = ceil(nums[i] / mx)
        const k = Math.ceil(nums[i] / mx);
        ans += k - 1;
        // 均匀拆分后取最小段 floor(nums[i] / k) 更新上界
        mx = Math.floor(nums[i] / k);
    }
    return ans;
}
