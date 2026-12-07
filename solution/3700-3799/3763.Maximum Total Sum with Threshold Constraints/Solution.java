// clang-format off
// ============================================================================
// 3763. 带阈值约束的最大总和 - 方法一：贪心 + 排序
//
// 【题目描述】
// 给定两个整数数组 nums 和 threshold，长度都是 n。
//
// 从 step = 1 开始，重复执行下面操作：
//
// - 找到一个 未使用 的下标 i 使得 threshold[i] <= step。
//
// - 如果没有这样的下标存在，流程结束。
//
// - 将 nums[i] 加到你的累计总和中。
//
// - 将索引 i 标记为已使用，并将 step 增加 1。
//
// 返回通过选择索引来获得的 最大总和。
//
// 示例 1：
//
// 输入：nums = [1,10,4,2,1,6], threshold = [5,1,5,5,2,2]
//
// 输出：17
//
// 解释：
//
// - 在 step = 1，由于 threshold[1] <= step，选择 i = 1。总和变为 10。标记下标 1。
//
// - 在 step = 2，由于 threshold[4] <= step，选择 i = 4。总和变为 11。标记下标 4。
//
// - 在 step = 3，由于 threshold[5] <= step，选择 i = 5。总和变为 17。标记下标 5。
//
// - 在 step = 4，我们不能选择下标 0，2 或 3 因为它们的阈值 > 4，所以我们结束流程。
//
// 示例 2：
//
// 输入：nums = [4,1,5,2,3], threshold = [3,3,2,3,3]
//
// 输出：0
//
// 解释：
//
// 在 step = 1 时没有下标 i 使得 threshold[i] <= 1，所以流程立刻结束。因此，总和为 0。
//
// 示例 3：
//
// 输入：nums = [2,6,10,13], threshold = [2,1,1,1]
//
// 输出：31
//
// 解释：
//
// - 在 step = 1，由于 threshold[3] <= step，选择 i = 3。总和变为 13。标记下标 3。
//
// - 在 step = 2，由于 threshold[2] <= step，选择 i = 2。总和变为 23。标记下标 2。
//
// - 在 step = 3，由于 threshold[1] <= step，选择 i = 1。总和变为 29。标记下标 1。
//
// - 在 step = 4，由于 threshold[0] <= step，选择 i = 0。总和变为 31。标记下标 0。
//
// - 在 step = 4 后所有下标都已经被选择，所以流程结束。
//
// 提示：
//
// - n == nums.length == threshold.length
//
// - 1 <= n <= 10^5
//
// - 1 <= nums[i] <= 10^9
//
// - 1 <= threshold[i] <= n
//
// 【算法思路】
// 每一步 step 只能从未使用的下标中选择 threshold[i] <= step 的元素，且选完后 step 自增 1；为使总和最大，贪心策略是在每一步从当前所有已解锁的候选中取出最大值。
// 先将下标数组 idx 按 threshold[i] 升序排列，再维护一个有序集合或最大堆存储所有满足 threshold[idx[i]] <= step 的 nums[idx[i]]。
// 随着 step 从 1 递增，不断把新解锁的元素加入容器并弹出最大值累加到答案；一旦容器为空说明无法继续，直接结束循环。
//
// 【图示推演】
// 以 nums = [1, 10, 4, 2, 1, 6], threshold = [5, 1, 5, 5, 2, 2] 为例：
// 按阈值排序后的 (threshold, nums): (1,10), (2,1), (2,6), (5,1), (5,4), (5,2)
// step=1: 解锁 {10}       -> 取最大 10, ans=10, 剩余 {}
// step=2: 解锁 {1, 6}     -> 取最大 6,  ans=16, 剩余 {1}
// step=3: 无新解锁        -> 取最大 1,  ans=17, 剩余 {}
// step=4: 下一个阈值 5>4, 容器为空 -> 结束，返回 17。
//
// 【复杂度分析】
// 时间复杂度：O(n log n)，排序与每个元素入队/出队一次均需 O(n log n)。
// 空间复杂度：O(n)，用于存储下标数组与有序集合/优先队列。
// ============================================================================
// clang-format on

class Solution {
    public long maxSum(int[] nums, int[] threshold) {
        int n = nums.length;
        Integer[] idx = new Integer[n];
        Arrays.setAll(idx, i -> i);
        // 将下标按对应阈值升序排列
        Arrays.sort(idx, Comparator.comparingInt(i -> threshold[i]));
        TreeMap<Integer, Integer> tm = new TreeMap<>();
        long ans = 0;
        for (int i = 0, step = 1;; ++step) {
            // 将所有阈值不超过当前步数的元素加入 TreeMap 计数
            while (i < n && threshold[idx[i]] <= step) {
                tm.merge(nums[idx[i]], 1, Integer::sum);
                ++i;
            }
            if (tm.isEmpty()) {
                break;
            }
            // 贪心取出 TreeMap 中的最大键并累加到总和
            int x = tm.lastKey();
            ans += x;
            if (tm.merge(x, -1, Integer::sum) == 0) {
                tm.remove(x);
            }
        }
        return ans;
    }
}
