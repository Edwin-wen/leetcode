// clang-format off
// ============================================================================
// 3134. 找出唯一性数组的中位数 - 方法一：二分查找 + 双指针
//
// 【算法思路】
// 长度为 n 的数组共有 m = n*(n+1)/2 个非空子数组，唯一性数组的中位数是第 (m+1)/2 小的值。
// 不同元素个数不超过 mx 的子数组数量随 mx 单调递增，因此可对答案 mx 进行二分查找。判定函数 check(mx) 使用滑动窗口与哈希表，统计不同元素种类 <= mx 的子数组总数，一旦达到 (m+1)/2 即返回 true。
//
// 【图示推演】
// 示例：nums = [1, 2, 3], n = 3, m = 6, 中位数位置 = (6+1)/2 = 3
//   二分范围 [0, 3]：
//     mid = 1：滑动窗口统计不同元素 <= 1 的子数组
//       r=0:[1] (+1), r=1:[2] (+1), r=2:[3] (+1) -> 总计 k = 3 >= 3 -> check(1)=true，收缩 r=1
//     mid = 0：check(0)=false -> 收缩 l=1
//   循环结束，返回 l = 1
//
// 【复杂度分析】
// 时间复杂度：O(n log n)，二分查找 O(log n) 次，每次双指针滑动窗口 O(n)。
// 空间复杂度：O(n)，哈希表 cnt 最多存储 n 个不同元素。
// ============================================================================
// clang-format on

class Solution {
    private long m;
    private int[] nums;

    public int medianOfUniquenessArray(int[] nums) {
        int n = nums.length;
        this.nums = nums;
        m = (1L + n) * n / 2;
        int l = 0, r = n;
        // 二分查找唯一性数组的中位数
        while (l < r) {
            int mid = (l + r) >> 1;
            if (check(mid)) {
                r = mid;
            } else {
                l = mid + 1;
            }
        }
        return l;
    }

    private boolean check(int mx) {
        Map<Integer, Integer> cnt = new HashMap<>();
        long k = 0;
        for (int l = 0, r = 0; r < nums.length; ++r) {
            int x = nums[r];
            cnt.merge(x, 1, Integer::sum);
            // 窗口内元素种类超过 mx 时收缩左边界
            while (cnt.size() > mx) {
                int y = nums[l++];
                if (cnt.merge(y, -1, Integer::sum) == 0) {
                    cnt.remove(y);
                }
            }
            // 累加右端点为 r 的合法子数组数，达到中位数位置提前返回
            k += r - l + 1;
            if (k >= (m + 1) / 2) {
                return true;
            }
        }
        return false;
    }
}