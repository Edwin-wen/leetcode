// ============================================================================
// 2461. 长度为 K 子数组中的最大和 - 方法一：滑动窗口 + 哈希表
//
// 【算法思路】
// 维护一个固定长度为 k 的滑动窗口，用哈希表 cnt 统计窗口内各元素的出现频次，用变量 s 维护窗口元素总和（需使用 64 位整数防溢出）。
// 窗口内所有元素互不相同当且仅当哈希表的键数 cnt.size() == k。先初始化首个窗口 [0, k-1]，随后每次向右滑动一格：加入新元素 nums[i]、移除旧元素 nums[i-k]（频次归零时删除该键）并更新窗口和 s。
// 每当 cnt.size() == k 时，用 s 更新最大子数组和 ans。
//
// 【图示推演】
// 示例：nums = [1, 5, 4, 2, 9, 9, 9], k = 3
// [1, 5, 4]: cnt={1:1,5:1,4:1} (size=3==k) -> s=10, ans=10
// [5, 4, 2]: cnt={5:1,4:1,2:1} (size=3==k) -> s=11, ans=11
// [4, 2, 9]: cnt={4:1,2:1,9:1} (size=3==k) -> s=15, ans=15
// [2, 9, 9]: cnt={2:1,9:2}     (size=2!=k) -> 跳过 -> 返回 15
//
// 【复杂度分析】
// - 时间复杂度：O(n)，每个元素至多进入和离开滑动窗口各一次，其中 n 为数组长度。
// - 空间复杂度：O(k)，哈希表最多存储 k 个不同元素。
// ============================================================================

function maximumSubarraySum(nums: number[], k: number): number {
    const n = nums.length;
    const cnt: Map<number, number> = new Map();
    let s = 0;
    for (let i = 0; i < k; ++i) {
        cnt.set(nums[i], (cnt.get(nums[i]) ?? 0) + 1);
        s += nums[i];
    }
    // 初始化首个窗口的合法最大和
    let ans = cnt.size === k ? s : 0;
    for (let i = k; i < n; ++i) {
        cnt.set(nums[i], (cnt.get(nums[i]) ?? 0) + 1);
        cnt.set(nums[i - k], cnt.get(nums[i - k])! - 1);
        // 滑出元素计数归零时删键以维持 Map 大小准确
        if (cnt.get(nums[i - k]) === 0) {
            cnt.delete(nums[i - k]);
        }
        s += nums[i] - nums[i - k];
        // 窗口内所有元素互异时更新最大子数组和
        if (cnt.size === k) {
            ans = Math.max(ans, s);
        }
    }
    return ans;
}
