// clang-format off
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
// clang-format on

class Solution {
    public long maxSum(List<Integer> nums, int m, int k) {
        Map<Integer, Integer> cnt = new HashMap<>();
        int n = nums.size();
        long s = 0;
        // 初始化首个长度为 k 的窗口频次与元素和
        for (int i = 0; i < k; ++i) {
            cnt.merge(nums.get(i), 1, Integer::sum);
            s += nums.get(i);
        }
        long ans = cnt.size() >= m ? s : 0;
        for (int i = k; i < n; ++i) {
            cnt.merge(nums.get(i), 1, Integer::sum);
            // 移出左端元素，频次归零时从哈希表删除
            if (cnt.merge(nums.get(i - k), -1, Integer::sum) == 0) {
                cnt.remove(nums.get(i - k));
            }
            s += nums.get(i) - nums.get(i - k);
            // 窗口内不同元素不少于 m 时更新最大和
            if (cnt.size() >= m) {
                ans = Math.max(ans, s);
            }
        }
        return ans;
    }
}