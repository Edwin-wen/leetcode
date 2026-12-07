// clang-format off
// ============================================================================
// 2602. 使数组元素全部相等的最少操作次数 - 方法一：排序 + 前缀和 + 二分查找
//
// 【题目描述】
// 给你一个正整数数组 nums 。
//
// 同时给你一个长度为 m 的整数数组 queries 。第 i 个查询中，你需要将 nums 中所有元素变成 queries[i] 。你可以执行以下操作 任意 次：
//
// - 将数组里一个元素 增大 或者 减小 1 。
//
// 请你返回一个长度为 m 的数组 answer ，其中 answer[i]是将 nums 中所有元素变成 queries[i] 的 最少 操作次数。
//
// 注意，每次查询后，数组变回最开始的值。
//
// 示例 1：
//
// 输入：nums = [3,1,6,8], queries = [1,5]
// 输出：[14,10]
// 解释：第一个查询，我们可以执行以下操作：
// - 将 nums[0] 减小 2 次，nums = [1,1,6,8] 。
// - 将 nums[2] 减小 5 次，nums = [1,1,1,8] 。
// - 将 nums[3] 减小 7 次，nums = [1,1,1,1] 。
// 第一个查询的总操作次数为 2 + 5 + 7 = 14 。
// 第二个查询，我们可以执行以下操作：
// - 将 nums[0] 增大 2 次，nums = [5,1,6,8] 。
// - 将 nums[1] 增大 4 次，nums = [5,5,6,8] 。
// - 将 nums[2] 减小 1 次，nums = [5,5,5,8] 。
// - 将 nums[3] 减小 3 次，nums = [5,5,5,5] 。
// 第二个查询的总操作次数为 2 + 4 + 1 + 3 = 10 。
//
// 示例 2：
//
// 输入：nums = [2,9,6,3], queries = [10]
// 输出：[20]
// 解释：我们可以将数组中所有元素都增大到 10 ，总操作次数为 8 + 1 + 4 + 7 = 20 。
//
// 提示：
//
// - n == nums.length
//
// - m == queries.length
//
// - 1 <= n, m <= 10^5
//
// - 1 <= nums[i], queries[i] <= 10^9
//
// 【算法思路】
// 1. 将 nums 升序排序并预处理前缀和数组 s，其中 s[i] 表示前 i 个元素之和。
// 2. 对每个查询值 x，总操作次数为 sum(|nums[k] - x|)：二分找到第一个大于 x 的下标 i，右侧 n - i 个元素的减少代价为 (s[n] - s[i]) - (n - i) * x。
// 3. 再二分找到第一个大于等于 x 的下标 j，左侧 j 个元素的增加代价为 j * x - s[j]，两者相加即为当前查询的最少操作次数。
//
// 【图示推演】
// 示例: nums = [3, 1, 6, 8], queries = [1, 5]
// 排序后 nums = [1, 3, 6, 8], 前缀和 s = [0, 1, 4, 10, 18]
// 查询 x=5: 第一个 >5 的下标 i=2，右侧减小代价 (18-4) - 2*5 = 4
// 第一个 >=5 的下标 j=2，左侧增大代价 2*5 - 4 = 6 -> 总代价 4 + 6 = 10
//
// 【复杂度分析】
// 时间复杂度：O((n + m) log n)，空间复杂度：O(n)，其中 n 为 nums 长度，m 为 queries 长度。
// ============================================================================
// clang-format on

class Solution {
    public List<Long> minOperations(int[] nums, int[] queries) {
        // 升序排序并预处理前缀和
        Arrays.sort(nums);
        int n = nums.length;
        long[] s = new long[n + 1];
        for (int i = 0; i < n; ++i) {
            s[i + 1] = s[i] + nums[i];
        }
        List<Long> ans = new ArrayList<>();
        for (int x : queries) {
            int i = search(nums, x + 1);
            // 计算大于 x 的元素减小到 x 的总代价
            long t = s[n] - s[i] - 1L * (n - i) * x;
            i = search(nums, x);
            // 计算小于 x 的元素增大到 x 的总代价
            t += 1L * x * i - s[i];
            ans.add(t);
        }
        return ans;
    }

    private int search(int[] nums, int x) {
        int l = 0, r = nums.length;
        while (l < r) {
            int mid = (l + r) >> 1;
            if (nums[mid] >= x) {
                r = mid;
            } else {
                l = mid + 1;
            }
        }
        return l;
    }
}