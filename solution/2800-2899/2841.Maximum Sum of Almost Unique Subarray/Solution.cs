// ============================================================================
// 2841. 几乎唯一子数组的最大和 - 方法一：滑动窗口 + 哈希表
//
// 【算法思路】
// 使用固定长度为 k 的滑动窗口遍历数组，同时用哈希表 cnt 维护窗口内每个元素的出现次数，用 s 维护窗口元素和。
// 窗口右移时加入 nums[i]、移除 nums[i - k]（频次归零时从哈希表删除，保证 cnt 的大小即为不同元素个数）。
// 每当不同元素个数 >= m 时，用当前窗口和 s 更新最大和 ans。
//
// 【图示推演】
// 以 nums = [2, 6, 7, 3, 1, 7], m = 3, k = 4 为例：
//   窗口 [2,6,7,3]: 4 种元素 >= 3, s = 18 -> ans = 18
//   窗口 [6,7,3,1]: 4 种元素 >= 3, s = 17 -> ans = 18
//   窗口 [7,3,1,7]: 3 种元素 >= 3, s = 18 -> ans = 18
//   最终返回 ans = 18
//
// 【复杂度分析】
// 时间复杂度：O(n)，每个元素进出窗口各一次。
// 空间复杂度：O(k)，哈希表最多存储 k 个不同元素。
// ============================================================================

public class Solution {
    public long MaxSum(IList<int> nums, int m, int k) {
        Dictionary<int, int> cnt = new Dictionary<int, int>();
        int n = nums.Count;
        long s = 0;
        
        // 初始化首个长度为 k 的窗口频次与元素和
        for (int i = 0; i < k; ++i) {
            if (!cnt.ContainsKey(nums[i])) {
                cnt[nums[i]] = 1;
            }
            else {
                cnt[nums[i]]++;
            }
            s += nums[i];
        }
        
        long ans = cnt.Count >= m ? s : 0;
        
        for (int i = k; i < n; ++i) {
            if (!cnt.ContainsKey(nums[i])) {
                cnt[nums[i]] = 1;
            }
            else {
                cnt[nums[i]]++;
            }
            if (cnt.ContainsKey(nums[i - k])) {
                cnt[nums[i - k]]--;
                // 左端元素频次归零时从字典移除
                if (cnt[nums[i - k]] == 0) {
                    cnt.Remove(nums[i - k]);
                }
            }
            
            s += nums[i] - nums[i - k];
            
            // 窗口内不同元素不少于 m 时更新最大和
            if (cnt.Count >= m) {
                ans = Math.Max(ans, s);
            }
        }
        
        return ans;
    }
}