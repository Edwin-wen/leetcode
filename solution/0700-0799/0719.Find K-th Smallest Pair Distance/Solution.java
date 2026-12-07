// clang-format off
// ============================================================================
// 719. 找出第 K 小的数对距离 - 方法一：排序 + 二分答案
//
// 【题目描述】
// 数对 (a,b) 由整数 a 和 b 组成，其数对距离定义为 a 和 b 的绝对差值。
//
// 给你一个整数数组 nums 和一个整数 k ，数对由 nums[i] 和 nums[j] 组成且满足 0 <= i < j < nums.length 。返回 所有数对距离中 第 k 小的数对距离。
//
// 示例 1：
//
// 输入：nums = [1,3,1], k = 1
// 输出：0
// 解释：数对和对应的距离如下：
// (1,3) -> 2
// (1,1) -> 0
// (3,1) -> 2
// 距离第 1 小的数对是 (1,1) ，距离为 0 。
//
// 示例 2：
//
// 输入：nums = [1,1,1], k = 2
// 输出：0
//
// 示例 3：
//
// 输入：nums = [1,6,1], k = 3
// 输出：5
//
// 提示：
//
// - n == nums.length
//
// - 2 <= n <= 10^4
//
// - 0 <= nums[i] <= 10^6
//
// - 1 <= k <= n * (n - 1) / 2
//
// 【算法思路】
// 第 k 小的数对距离必然落在区间 [0, max(nums) - min(nums)] 内，且「距离不超过 d 的数对总数 count(d)」随 d 单调非减。
// 因此先将 nums 升序排序（不改变无序数对集合），再对距离 d 执行二分查找，寻找满足 count(d) >= k 的最小距离 d。
// 对于给定的候选距离 dist，统计满足 nums[i] - nums[j] <= dist（j < i）的数对个数：
// - 可以对每个右端点 i，在区间 [0, i) 内二分查找第一个 >= nums[i] - dist 的左端点 j，累加 i - j；
// - 也可以利用双指针（滑动窗口）在 O(n) 时间内完成计数。
//
// 【图示推演】
// 示例：nums = [1, 3, 1], k = 1 -> 排序得 [1, 1, 3]
// 距离范围：[0, 3 - 1] = [0, 2]
// 1) mid = 1: count(1) 统计 <= 1 的对数：(1,1) 距离 0 <= 1 -> 1 对 >= k(1) -> right = 1
// 2) mid = 0: count(0) 统计 <= 0 的对数：(1,1) 距离 0 <= 0 -> 1 对 >= k(1) -> right = 0
// left == right == 0 结束 -> 返回 0
//
// 【复杂度分析】
// - 时间复杂度：排序 O(n log n)，二分值域 O(log M) 轮，每轮内层二分计数 O(n log n)（或双指针 O(n)），总计 O(n log n * log M) 或 O(n log n + n log M)，其中 M = max(nums) - min(nums)。
// - 空间复杂度：O(log n)（排序栈空间），仅使用常数额外变量。
// ============================================================================
// clang-format on

class Solution {
    public int smallestDistancePair(int[] nums, int k) {
        // 升序排序后所有数对差值范围为 [0, nums[n-1] - nums[0]]
        Arrays.sort(nums);
        int left = 0, right = nums[nums.length - 1] - nums[0];
        while (left < right) {
            int mid = (left + right) >> 1;
            // 外层对距离二分，定位满足计数 >= k 的最小 dist
            if (count(mid, nums) >= k) {
                right = mid;
            } else {
                left = mid + 1;
            }
        }
        return left;
    }

    private int count(int dist, int[] nums) {
        int cnt = 0;
        for (int i = 0; i < nums.length; ++i) {
            int left = 0, right = i;
            while (left < right) {
                int mid = (left + right) >> 1;
                int target = nums[i] - dist;
                // 内层对右端点 i 二分寻找首个不小于 nums[i] - dist 的左端点
                if (nums[mid] >= target) {
                    right = mid;
                } else {
                    left = mid + 1;
                }
            }
            // 累计以 i 为右端点的合法数对数目
            cnt += i - left;
        }
        return cnt;
    }
}