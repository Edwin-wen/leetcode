// clang-format off
// ============================================================================
// 2967. 使数组成为等数数组的最小代价 - 方法一：预处理 + 排序 + 二分查找
//
// 【题目描述】
// 给你一个整数数组 nums。
//
// 在一次 操作 中，你可以选择一个下标 i，并将 nums[i] 加 1 或减 1。
//
// 返回将 nums 中每个元素都变为 相同 的 正回文整数 所需的 最小 操作数。
//
// 示例 1：
//
// 输入：nums = [1,2,3,4,5]
// 输出：6
// 解释：增加 nums[0] 两次和 nums[1] 一次，然后减少 nums[3] 一次和 nums[4] 两次。经过 6 次操作，nums 变为 [3,3,3,3,3]，3 是一个正回文整数。
// 可以证明这是所需的最小操作次数。
//
// 示例 2：
//
// 输入：nums = [10,12,13,14,15]
// 输出：11
// 解释：增加 nums[0] 一次，然后分别减少 nums[1]、nums[2]、nums[3] 和 nums[4] 1、2、3 和 4 次。经过 11 次操作后，nums 变为 [11,11,11,11,11]，11 是一个正回文整数。
// 可以证明这是所需的最小操作次数。
//
// 示例 3 ：
//
// 输入：nums = [22,33,22,33,22]
// 输出：22
// 解释：减少 nums[1] 和 nums[3] 各 11 次。经过 22 次操作，nums 变为 [22,22,22,22,22]，22 是一个正回文整数。
// 可以证明这是所需的最小操作次数。
//
// 提示：
//
// - 1 <= n <= 10^5
//
// - 1 <= nums[i] <= 10^9
//
// 【算法思路】
// 将所有数变为同一个数 x 的总代价 sum(|nums[i] - x|) 在 x 取数组排序后的中位数时最小，且函数关于中位数单峰（凸函数）。
// 因此最优的目标回文数必在距离中位数最近的几个回文数之中。预先枚举半边 [1, 10^5] 构造所有奇偶长度回文数并排序存入数组 ps。
// 对 nums 排序取中位数 mid，在 ps 中二分定位 mid 附近位置 i，枚举 i - 1、i、i + 1 三个候选回文数计算代价取最小值。
//
// 【图示推演】
// 以 nums = [10, 12, 13, 14, 15] 为例：
//   排序后中位数 mid = nums[2] = 13
//   在回文表 ps 中二分查找 13 -> 邻近回文数为 11 和 22
//   代价 f(11) = |10-11|+|12-11|+|13-11|+|14-11|+|15-11| = 1+1+2+3+4 = 11
//   代价 f(22) = 12+10+9+8+7 = 46 -> 取较小值 11
//
// 【复杂度分析】
// 时间复杂度：O(n log n + log M)，排序 nums 需 O(n log n)，二分查找 O(log M)，计算邻近 3 个回文数代价 O(n)（预处理回文表均摊 O(1)）。
// 空间复杂度：O(M)，M = 2 * 10^5 为预处理回文数组 ps 的大小。
// ============================================================================
// clang-format on

public class Solution {
    private static long[] ps;
    private int[] nums;

    static {
        ps = new long[2 * (int) 1e5];
        for (int i = 1; i <= 1e5; i++) {
            String s = Integer.toString(i);
            String t1 = new StringBuilder(s).reverse().toString();
            String t2 = new StringBuilder(s.substring(0, s.length() - 1)).reverse().toString();
            // 由左半边 s 分别镜像构造偶数长度与奇数长度回文数
            ps[2 * i - 2] = Long.parseLong(s + t1);
            ps[2 * i - 1] = Long.parseLong(s + t2);
        }
        Arrays.sort(ps);
    }

    public long minimumCost(int[] nums) {
        this.nums = nums;
        Arrays.sort(nums);
        // 在有序回文表中二分定位中位数位置
        int i = Arrays.binarySearch(ps, nums[nums.length / 2]);
        i = i < 0 ? -i - 1 : i;
        long ans = 1L << 60;
        // 枚举中位数邻近的候选回文数，取最小操作代价
        for (int j = i - 1; j <= i + 1; j++) {
            if (0 <= j && j < ps.length) {
                ans = Math.min(ans, f(ps[j]));
            }
        }
        return ans;
    }

    private long f(long x) {
        long ans = 0;
        for (int v : nums) {
            ans += Math.abs(v - x);
        }
        return ans;
    }
}