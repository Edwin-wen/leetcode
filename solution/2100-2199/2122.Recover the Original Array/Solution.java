// clang-format off
// ============================================================================
// 2122. 还原原数组 - 方法一：排序 + 枚举 k + 双指针
// 【题目描述】
// Alice 有一个下标从 0 开始的数组 arr ，由 n 个正整数组成。她会选择一个任意的 正整数 k 并按下述方式创建两个下标从 0 开始的新整数数组 lower 和 higher ：
//
// - 对每个满足 0 <= i < n 的下标 i ，lower[i] = arr[i] - k
//
// - 对每个满足 0 <= i < n 的下标 i ，higher[i] = arr[i] + k
//
// 不幸地是，Alice 丢失了全部三个数组。但是，她记住了在数组 lower 和 higher 中出现的整数，但不知道每个整数属于哪个数组。请你帮助 Alice 还原原数组。
//
// 给你一个由 2n 个整数组成的整数数组 nums ，其中 恰好 n 个整数出现在 lower ，剩下的出现在 higher ，还原并返回 原数组 arr 。如果出现答案不唯一的情况，返回 任一 有效数组。
//
// 注意：生成的测试用例保证存在 至少一个 有效数组 arr 。
//
// 示例 1：
//
// 输入：nums = [2,10,6,4,8,12]
// 输出：[3,7,11]
// 解释：
// 如果 arr = [3,7,11] 且 k = 1 ，那么 lower = [2,6,10] 且 higher = [4,8,12] 。
// 组合 lower 和 higher 得到 [2,6,10,4,8,12] ，这是 nums 的一个排列。
// 另一个有效的数组是 arr = [5,7,9] 且 k = 3 。在这种情况下，lower = [2,4,6] 且 higher = [8,10,12] 。
//
// 示例 2：
//
// 输入：nums = [1,1,3,3]
// 输出：[2,2]
// 解释：
// 如果 arr = [2,2] 且 k = 1 ，那么 lower = [1,1] 且 higher = [3,3] 。
// 组合 lower 和 higher 得到 [1,1,3,3] ，这是 nums 的一个排列。
// 注意，数组不能是 [1,3] ，因为在这种情况下，获得 [1,1,3,3] 唯一可行的方案是 k = 0 。
// 这种方案是无效的，k 必须是一个正整数。
//
// 示例 3：
//
// 输入：nums = [5,435]
// 输出：[220]
// 解释：
// 唯一可行的组合是 arr = [220] 且 k = 215 。在这种情况下，lower = [5] 且 higher = [435] 。
//
// 提示：
//
// - 2 * n == nums.length
//
// - 1 <= n <= 1000
//
// - 1 <= nums[i] <= 10^9
//
// - 生成的测试用例保证存在 至少一个 有效数组 arr
//
// 【算法思路】
// 将 nums 升序排序后，最小元素 nums[0] 必然属于 lower 数组，其对应的 higher 元素为 nums[i] = nums[0] + 2k，因此只需枚举 i 并检查差值 d = nums[i] - nums[0] 是否为正偶数。
// 确定候选 d = 2k 后，使用双指针 l、r 配合访问标记数组 vis 在有序数组中贪心配对：每次为最小的未配对元素 nums[l] 寻找恰好等于 nums[l] + d 的 nums[r]，若成功配出 n / 2 对则返回各对中点。
// 【图示推演】
// 以 nums = [2, 10, 6, 4, 8, 12] 为例，排序后得 [2, 4, 6, 8, 10, 12]：
//   枚举 i = 1: d = 4 - 2 = 2 (k = 1), 首对 (2, 4) -> 均值 3, 标记 vis[1]
//   双指针配对: l = 2 (6) 匹配 r = 3 (8) -> 均值 7, 标记 vis[3]
//               l = 4 (10) 匹配 r = 5 (12) -> 均值 11, 标记 vis[5]
//   凑齐 3 对，返回原数组 [3, 7, 11]
// 【复杂度分析】
// 时间复杂度：O(n^2)，空间复杂度：O(n)，其中 n 为数组 nums 的长度。
// ============================================================================
// clang-format on

class Solution {
    public int[] recoverArray(int[] nums) {
        // 升序排序，保证 nums[0] 必属于 lower 数组
        Arrays.sort(nums);
        for (int i = 1, n = nums.length; i < n; ++i) {
            int d = nums[i] - nums[0];
            // d = 2k 必须为正偶数，否则跳过
            if (d == 0 || d % 2 == 1) {
                continue;
            }
            boolean[] vis = new boolean[n];
            vis[i] = true;
            List<Integer> t = new ArrayList<>();
            t.add((nums[0] + nums[i]) >> 1);
            for (int l = 1, r = i + 1; r < n; ++l, ++r) {
                while (l < n && vis[l]) {
                    ++l;
                }
                while (r < n && nums[r] - nums[l] < d) {
                    ++r;
                }
                if (r == n || nums[r] - nums[l] > d) {
                    break;
                }
                // 标记已配对的 higher 元素并记录还原出的原数组元素
                vis[r] = true;
                t.add((nums[l] + nums[r]) >> 1);
            }
            if (t.size() == (n >> 1)) {
                int[] ans = new int[t.size()];
                int idx = 0;
                for (int e : t) {
                    ans[idx++] = e;
                }
                return ans;
            }
        }
        return null;
    }
}