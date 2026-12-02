// ============================================================================
// 719. 找出第 K 小的数对距离 - 方法一：排序 + 二分答案
//
// 【算法思路】
// 第 k 小的数对距离必然落在区间 [0, max(nums) - min(nums)] 内，且「距离不超过 d 的数对总数 count(d)」随 d 单调非减。
// 因此先将 nums 升序排序（不改变无序数对集合），再对距离 d 执行二分查找，寻找满足 count(d) >= k 的最小距离 d。
// 对于给定的候选距离 dist，统计满足 nums[i] - nums[j] <= dist（j < i）的数对个数：
// - 可以对每个右端点 i，在区间 [0, i) 内二分查找第一个 >= nums[i] - dist 的左端点 j，累加 i - j；
// - 也可以利用双指针（滑动窗口）在 O(n) 时间内完成计数。
//
// 【图示推演】
// 示例：nums = [1, 3, 1], k = 1 -> 排序得 [1, 1, 3]
// 距离范围：[0, 3 - 1] = [0, 2]
// 1) mid = 1: count(1) 统计 <= 1 的对数：(1,1) 距离 0 <= 1 -> 1 对 >= k(1) -> right = 1
// 2) mid = 0: count(0) 统计 <= 0 的对数：(1,1) 距离 0 <= 0 -> 1 对 >= k(1) -> right = 0
// left == right == 0 结束 -> 返回 0
//
// 【复杂度分析】
// - 时间复杂度：排序 O(n log n)，二分值域 O(log M) 轮，每轮内层二分计数 O(n log n)（或双指针 O(n)），总计 O(n log n * log M) 或 O(n log n + n log M)，其中 M = max(nums) - min(nums)。
// - 空间复杂度：O(log n)（排序栈空间），仅使用常数额外变量。
//
// 【语言实现说明】
// JavaScript 实现在判定距离 <= mid 的数对数量时采用线性双指针（滑动窗口），每轮计数仅需 O(n) 时间，总时间复杂度为 O(n log n + n log M)。
// ============================================================================

/**
 * @param {number[]} nums
 * @param {number} k
 * @return {number}
 */
function smallestDistancePair(nums, k) {
    // 升序排序以支持单调计数与确定最大差值上界
    nums.sort((a, b) => a - b);
    const n = nums.length;
    let left = 0,
        right = nums[n - 1] - nums[0];

    while (left < right) {
        const mid = (left + right) >> 1;
        let count = 0,
            i = 0;

        for (let j = 0; j < n; j++) {
            // 双指针向右收缩左边界 i，保证窗口内差值 <= mid
            while (nums[j] - nums[i] > mid) {
                i++;
            }
            // 累加当前右端点 j 可配对的左端点个数 j - i
            count += j - i;
        }

        // 若距离不超过 mid 的数对已达到 k 个，尝试继续缩小距离上界
        if (count >= k) {
            right = mid;
        } else {
            left = mid + 1;
        }
    }

    return left;
}
