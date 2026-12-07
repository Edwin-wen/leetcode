// clang-format off
// ============================================================================
// 3837. 相等元素的延迟计数 - 方法一：哈希表 + 倒序枚举
//
// 【算法思路】
// 对于下标 i，合法的 j 位于后缀区间 [i + k + 1, n - 1]。当 i 从 n - k - 2 递减到 0 时，该合法区间每次恰好向左扩展一个新元素 nums[i + k + 1]。
// 用哈希表 cnt 动态维护当前合法区间内各数值的出现次数：倒序枚举 i，先将 nums[i + k + 1] 的计数加 1，再直接读取 cnt[nums[i]] 填入 ans[i] 即可（i > n - k - 2 的位置无合法 j，保持默认 0）。
//
// 【图示推演】
// 以 nums = [1, 2, 1, 1], k = 1 为例（n = 4，起点 i = 4 - 1 - 2 = 1）：
//   i=1: 加入 nums[3]=1 -> cnt={1:1} -> ans[1] = cnt[2] = 0
//   i=0: 加入 nums[2]=1 -> cnt={1:2} -> ans[0] = cnt[1] = 2
//   其余位置保持 0 -> 返回 [2, 0, 0, 0]。
//
// 【复杂度分析】
// - 时间复杂度：O(n)，倒序遍历一次，哈希表操作均摊 O(1)。
// - 空间复杂度：O(n)，哈希表最多存储 n 个不同元素。
// ============================================================================
// clang-format on

class Solution {
    public int[] delayedCount(int[] nums, int k) {
        int n = nums.length;
        var cnt = new HashMap<Integer, Integer>();
        int[] ans = new int[n];
        for (int i = n - k - 2; i >= 0; --i) {
            // 将新进入延迟窗口 [i+k+1, n-1] 的元素加入哈希表计数
            cnt.merge(nums[i + k + 1], 1, Integer::sum);
            // 查询当前元素在延迟窗口内的出现次数
            ans[i] = cnt.getOrDefault(nums[i], 0);
        }
        return ans;
    }
}
