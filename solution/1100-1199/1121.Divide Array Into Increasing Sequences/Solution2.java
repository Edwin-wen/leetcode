// clang-format off
// ============================================================================
// 1121. 将数组分成几个递增序列 - 方法二：单次线性扫描提前返回
// 【算法思路】
// 利用数组非递减的特性，相同元素必然连续出现；一次遍历维护当前连续相同元素的长度 cnt。
// 遍历过程中一旦发现 cnt * k > n，即可立即提前返回 false；若全程未触发则返回 true。
// 【图示推演】
// 示例：nums = [5,6,6,7,8], k = 3, n = 5
// b=5: cnt=1, 1*3=3 <= 5
// b=6: cnt=1, 1*3=3 <= 5
// b=6: cnt=2, 2*3=6 > 5 -> 立即返回 false
// 【复杂度分析】
// 时间复杂度：O(n)，其中 n 为数组长度，最坏遍历一次。
// 空间复杂度：O(1)，仅使用常数个变量。
// ============================================================================
// clang-format on

class Solution {
    public boolean canDivideIntoSubsequences(int[] nums, int k) {
        int cnt = 0;
        int a = 0;
        for (int b : nums) {
            // 维护当前连续相同元素的个数 cnt
            cnt = a == b ? cnt + 1 : 1;
            // 一旦 cnt * k > n 立即提前返回 false
            if (cnt * k > nums.length) {
                return false;
            }
            a = b;
        }
        return true;
    }
}