// clang-format off
// ============================================================================
// 398. 随机数索引 - 方法一：水塘抽样（Reservoir Sampling）
//
// 【题目描述】
// 给你一个可能含有 重复元素 的整数数组 nums ，请你随机输出给定的目标数字 target 的索引。你可以假设给定的数字一定存在于数组中。
//
// 实现 Solution 类：
//
// - Solution(int[] nums) 用数组 nums 初始化对象。
//
// - int pick(int target) 从 nums 中选出一个满足 nums[i] == target 的随机索引 i 。如果存在多个有效的索引，则每个索引的返回概率应当相等。
//
// 示例：
//
// 输入
// ["Solution", "pick", "pick", "pick"]
// [[[1, 2, 3, 3, 3]], [3], [1], [3]]
// 输出
// [null, 4, 0, 2]
//
// 解释
// Solution solution = new Solution([1, 2, 3, 3, 3]);
// solution.pick(3); // 随机返回索引 2, 3 或者 4 之一。每个索引的返回概率应该相等。
// solution.pick(1); // 返回 0 。因为只有 nums[0] 等于 1 。
// solution.pick(3); // 随机返回索引 2, 3 或者 4 之一。每个索引的返回概率应该相等。
//
// 提示：
//
// - 1 <= nums.length <= 2 * 10^4
//
// - -2^31 <= nums[i] <= 2^31 - 1
//
// - target 是 nums 中的一个整数
//
// - 最多调用 pick 函数 10^4 次
//
// 【算法思路】
// 当调用 pick(target) 时，在 nums 中从左到右顺序扫描所有元素，
// 用计数器 n 统计到目前为止遇到过的等于 target 的元素个数：
// 每遇到第 n 个满足 nums[i] == target 的位置 i，就在 [1, n] 中等概率随机生成整数 x，
// 若 x == n（概率为 1 / n），则将候选索引 ans 更新为 i。
// 假设数组中共有 k 个位置等于 target，则每个有效索引最终留作答案的概率严格为 1 / k，且无需额外哈希表存储索引列表。
//
// 【图示推演】
// 示例 nums = [1, 2, 3, 3, 3]，调用 pick(3)：
//   i=2 (第1个3)：n=1，[1,1] 随机必中 1 -> ans = 2（留存概率 1）
//   i=3 (第2个3)：n=2，以 1/2 概率替换为 ans = 3（2、3 各占 1/2）
//   i=4 (第3个3)：n=3，以 1/3 概率替换为 ans = 4（2、3、4 最终各占 1/3）。
//
// 【复杂度分析】
// 时间复杂度：初始化 O(1)（若拷贝数组为 O(n)），每次 pick 为 O(N)（N 为 nums 长度）；空间复杂度：O(1) 额外辅助空间。
// ============================================================================
// clang-format on

class Solution {
    private int[] nums;
    private Random random = new Random();

    public Solution(int[] nums) {
        this.nums = nums;
    }

    public int pick(int target) {
        int n = 0, ans = 0;
        for (int i = 0; i < nums.length; ++i) {
            // 过滤出所有值等于 target 的元素位置
            if (nums[i] == target) {
                ++n;
                // 在 [1, n] 范围内随机取值，命中概率为 1/n
                int x = 1 + random.nextInt(n);
                if (x == n) {
                    // 概率命中时更新蓄水池下标 ans
                    ans = i;
                }
            }
        }
        return ans;
    }
}

/**
 * Your Solution object will be instantiated and called as such:
 * Solution obj = new Solution(nums);
 * int param_1 = obj.pick(target);
 */