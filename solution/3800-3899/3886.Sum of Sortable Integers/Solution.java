// clang-format off
// ============================================================================
// 3886. 可排序整数求和 - 方法一：枚举 + 模拟
// 【题目描述】
// 给你一个长度为 n 的整数数组 nums。
//
// 如果一个整数 k 满足以下条件，则称其为 可排序整数：k 是 n 的 因数，且可以通过依次执行以下操作将 nums 排序为 非递减顺序：
//
// - 将 nums 划分为长度为 k 的 连续子数组。
//
// - 独立地对每个子数组进行循环移动（左移或右移任意次数）。
//
// 返回所有可能的可排序整数 k 的和。
//
// 子数组 是数组中的一个连续、非空元素序列。
//
// 示例 1：
//
// 输入： nums = [3,1,2]
//
// 输出： 3
//
// 解释：
//
// - 对于 n = 3，可能的因数是 1 和 3。
//
// - 对于 k = 1：每个子数组都只有一个元素。无法通过移动使数组排序。
//
// - 对于 k = 3：单个子数组 [3, 1, 2] 可以通过左移一次得到 [1, 2, 3]，从而将数组排序。
//
// - 只有 k = 3 可排序，因此答案是 3。
//
// 示例 2：
//
// 输入： nums = [7,6,5]
//
// 输出： 0
//
// 解释：
//
// - 对于 n = 3，可能的因数是 1 和 3。
//
// - 对于 k = 1：每个子数组都只有一个元素。无法通过移动使数组排序。
//
// - 对于 k = 3：单个子数组 [7, 6, 5] 无法通过任何移动排序为非递减顺序。
//
// - 没有任何可排序的 k，因此答案是 0。
//
// 示例 3：
//
// 输入： nums = [5,8]
//
// 输出： 3
//
// 解释：
//
// - 对于 n = 2，可能的因数是 1 和 2。
//
// - 由于 [5, 8] 本身已经有序，每个因数都可排序。
//
// - 因此答案是 1 + 2 = 3。
//
// 提示：
//
// - 1 <= n == nums.length <= 10^5
//
// - 1 <= nums[i] <= 10^5
//
// 【算法思路】
// 一段长度为 k 的子数组经循环移位能变为非递减，当且仅当将其首尾相接成环后严格下降（前 > 后）的次数至多为 1；且各段有序后整体非递减，当且仅当每个分界点 start 处满足前缀最大值 prefMax[start] <= 后缀最小值 suffMin[start]。
// 预处理前缀最大值 prefMax、后缀最小值 suffMin 以及相邻下降次数前缀和 prefDrop，随后枚举 n 的所有因数 k，对每个长度为 k 的分段用 O(1) 时间校验即可。
// 【图示推演】
// 以 nums = [3, 1, 2]（n = 3，因数 1 和 3）为例：
//   prefMax = [0, 3, 3, 3], suffMin = [1, 1, 2, inf], prefDrop = [0, 1, 1]
//   k = 1: start=1 处 prefMax[1]=3 > suffMin[1]=1，不合法
//   k = 3: 段 [0..2] 环内下降仅 (3>1) 共 1 次 <= 1，且 prefMax[0]<=suffMin[0]，合法 -> ans = 3
// 【复杂度分析】
// 时间复杂度：O(n + σ(n))，其中 σ(n) 为 n 的所有正因数之和；空间复杂度：O(n)。
// ============================================================================
// clang-format on

class Solution {
    public int sortableIntegers(int[] nums) {
        int n = nums.length;
        int[] prefMax = new int[n + 1];
        for (int i = 0; i < n; ++i) {
            // 预处理前缀最大值 prefMax[i+1] = max(nums[0..i])
            prefMax[i + 1] = Math.max(prefMax[i], nums[i]);
        }
        int[] suffMin = new int[n + 1];
        suffMin[n] = 1000000000;
        for (int i = n - 1; i >= 0; --i) {
            // 预处理后缀最小值 suffMin[i] = min(nums[i..n-1])
            suffMin[i] = Math.min(nums[i], suffMin[i + 1]);
        }
        int[] prefDrop = new int[n];
        for (int i = 1; i < n; ++i) {
            // 预处理相邻严格下降次数的前缀和 prefDrop
            prefDrop[i] = prefDrop[i - 1] + (nums[i - 1] > nums[i] ? 1 : 0);
        }
        int ans = 0;
        // 成对枚举 n 的所有因数 i 与 n / i 并校验
        for (int i = 1; i <= n / i; ++i) {
            if (n % i == 0) {
                if (check(nums, prefMax, suffMin, prefDrop, i)) {
                    ans += i;
                }
                if (i != n / i && check(nums, prefMax, suffMin, prefDrop, n / i)) {
                    ans += n / i;
                }
            }
        }
        return ans;
    }

    private boolean check(int[] nums, int[] prefMax, int[] suffMin, int[] prefDrop, int k) {
        int n = nums.length;
        for (int start = 0; start < n; start += k) {
            int end = start + k - 1;
            // 统计当前分段首尾相接成环后的严格下降总次数
            int drops = prefDrop[end] - prefDrop[start];
            if (nums[end] > nums[start]) {
                ++drops;
            }
            // 若环内下降超过 1 次或分界处前段最大值大于后段最小值则不可排序
            if (drops > 1 || prefMax[start] > suffMin[start]) {
                return false;
            }
        }
        return true;
    }
}
