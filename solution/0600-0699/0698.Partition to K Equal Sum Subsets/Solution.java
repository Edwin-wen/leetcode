// clang-format off
// ============================================================================
// 698. 划分为k个相等的子集 - 方法一：DFS + 剪枝
//
// 【算法思路】
// 若所有元素之和不能被 k 整除，则必然无法划分，直接返回 false；否则每个子集的目标和为 s = sum(nums) / k。
// 构造长度为 k 的桶和数组 cur[0..k-1] 记录每个子集当前已填入的数字之和。先将 nums 按降序排列，大数字优先放置，能更早触发超界剪枝。
// 递归分配第 i 个数字时枚举目标桶 j：若 cur[j] == cur[j - 1]，说明第 j 个桶与前一个桶当前状态完全对称，跳过以避免重复搜索；将 nums[i] 试放入桶 j，若 cur[j] <= s 则继续递归，失败则回溯减去 nums[i]。
//
// 【图示推演】
// 示例：nums = [4, 3, 2, 3, 5, 2, 1], k = 4 -> 总和 20, s = 5
// 降序排列：[5, 4, 3, 3, 2, 2, 1]
//   放 5 -> cur=[5, 0, 0, 0]
//   放 4 -> j=0 超 5；j=1 可放 -> cur=[5, 4, 0, 0]（跳过相同 0 桶）
//   放 3 -> j=2 可放 -> cur=[5, 4, 3, 0]
//   放 3 -> j=3 可放 -> cur=[5, 4, 3, 3]
//   放 2, 2, 1 依次补满 -> cur=[5, 5, 5, 5] -> 返回 true
//
// 【复杂度分析】
// - 时间复杂度：O(k^n)，受对称性剪枝与降序超界剪枝优化，实际远小于最坏指数级，其中 n <= 16。
// - 空间复杂度：O(n + k)，桶数组 cur 占 O(k)，递归调用栈深度为 O(n)。
// ============================================================================
// clang-format on

class Solution {
    private int[] nums;
    private int[] cur;
    private int s;

    public boolean canPartitionKSubsets(int[] nums, int k) {
        for (int v : nums) {
            s += v;
        }
        // 总和不能被 k 整除时直接返回 false
        if (s % k != 0) {
            return false;
        }
        s /= k;
        cur = new int[k];
        Arrays.sort(nums);
        this.nums = nums;
        // 先升序排序再从末尾下标逆向递归，实现降序大数优先试探
        return dfs(nums.length - 1);
    }

    private boolean dfs(int i) {
        if (i < 0) {
            return true;
        }
        for (int j = 0; j < cur.length; ++j) {
            // 若相邻桶当前和相等则跳过，消除等价桶对称搜索
            if (j > 0 && cur[j] == cur[j - 1]) {
                continue;
            }
            cur[j] += nums[i];
            // 放入后未超过目标和 s 才继续搜索，否则回溯撤销
            if (cur[j] <= s && dfs(i - 1)) {
                return true;
            }
            cur[j] -= nums[i];
        }
        return false;
    }
}