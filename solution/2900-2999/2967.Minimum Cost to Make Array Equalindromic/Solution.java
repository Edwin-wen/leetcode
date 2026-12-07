// clang-format off
// ============================================================================
// 2967. 使数组成为等数数组的最小代价 - 方法一：预处理 + 排序 + 二分查找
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