// clang-format off
// ============================================================================
// 2597. 美丽子集的数目 - 方法一：计数 + 回溯
//
// 【算法思路】
// 1. 由于 n <= 18，可直接通过 DFS 回溯枚举每个元素的选或不选，并用计数数组 cnt 维护当前子集中各数值的出现频次。
// 2. 递归到下标 i 时，始终可以不选 nums[i]；仅当当前子集中不存在 nums[i] + k 且不存在 nums[i] - k 时，才允许选择 nums[i]，递归后再撤销计数。
// 3. 初始将 ans 设为 -1 以扣除空集，每次到达递归终点 i >= n 时令 ans 加一。
//
// 【图示推演】
// 示例: nums = [2, 4, 6], k = 2, 初始 ans = -1
// i=0 (2): 不选 -> 可得 {}, {4}, {6} (注意 {4,6} 因差为 2 被剪枝)
// i=0 (2): 选 2 -> 4 因 2 已选被剪枝 -> 可得 {2}, {2,6}
// 共 5 个叶节点，扣除空集后 ans = 4
//
// 【复杂度分析】
// 时间复杂度：O(2^n)，空间复杂度：O(n + M)，其中 M 为值域上界。
// ============================================================================
// clang-format on

class Solution {
    private int[] nums;
    private int[] cnt = new int[1010];
    // 初始化为 -1 以扣除空集
    private int ans = -1;
    private int k;

    public int beautifulSubsets(int[] nums, int k) {
        this.k = k;
        this.nums = nums;
        dfs(0);
        return ans;
    }

    private void dfs(int i) {
        if (i >= nums.length) {
            ++ans;
            return;
        }
        dfs(i + 1);
        // 检查 nums[i] + k 与 nums[i] - k 是否均未出现
        boolean ok1 = nums[i] + k >= cnt.length || cnt[nums[i] + k] == 0;
        boolean ok2 = nums[i] - k < 0 || cnt[nums[i] - k] == 0;
        if (ok1 && ok2) {
            // 选入当前元素，递归后回溯恢复计数
            ++cnt[nums[i]];
            dfs(i + 1);
            --cnt[nums[i]];
        }
    }
}