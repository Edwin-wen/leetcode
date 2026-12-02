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

public class Solution {
    public long MaximumSubarraySum(int[] nums, int k) {
        int n = nums.Length;
        Dictionary<int, int> cnt = new Dictionary<int, int>(k);
        long s = 0;
        
        for (int i = 0; i < k; ++i) {
            if (!cnt.ContainsKey(nums[i])) {
                cnt[nums[i]] = 1;
            }
            else {
                cnt[nums[i]]++;
            }
            s += nums[i];
        }
        
        // 检查首个长度为 k 的窗口是否所有元素互异
        long ans = cnt.Count == k ? s : 0;
        
        for (int i = k; i < n; ++i) {
            if (!cnt.ContainsKey(nums[i])) {
                cnt[nums[i]] = 1;
            }
            else {
                cnt[nums[i]]++;
            }
            // 滑出窗口的元素频次降为 0 时从字典中移除
            if (--cnt[nums[i - k]] == 0) {
                cnt.Remove(nums[i - k]);
            }
            
            s += nums[i] - nums[i - k];
            
            // 字典键数等于 k 说明窗口内元素各不相同，更新答案
            if (cnt.Count == k) {
                ans = Math.Max(ans, s);
            }
        }
        
        return ans;
    }
}