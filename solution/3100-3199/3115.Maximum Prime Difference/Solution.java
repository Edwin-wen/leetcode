// clang-format off
// ============================================================================
// 3115. 质数的最大距离 - 方法一：双端遍历 + 试除法判质数
// 【算法思路】
// 两个质数下标的最大距离等价于最右侧质数下标 j 与最左侧质数下标 i 之差。
// 先从左向右扫描找到第一个质数的下标 i，再从右向左扫描找到最后一个质数的下标 j，直接返回 j - i。
// 质数判定采用试除法：小于 2 直接返回 false，否则枚举 2 到 sqrt(x) 检查整除性。
// 【图示推演】
// 示例：nums = [4, 2, 9, 5, 3]
// 从左找首个质数：i=0(4 非质) -> i=1(2 是质数)，确定 i = 1
// 从右找末个质数：j=4(3 是质数)，确定 j = 4
// 最大距离 = j - i = 4 - 1 = 3。
// 【复杂度分析】
// 时间复杂度：O(n * sqrt(M))，其中 n 为数组长度，M 为数组中的最大值。
// 空间复杂度：O(1)，仅使用常数额外空间。
// ============================================================================
// clang-format on

class Solution {
    public int maximumPrimeDifference(int[] nums) {
        for (int i = 0;; ++i) {
            // 从左向右定位第一个质数下标 i
            if (isPrime(nums[i])) {
                for (int j = nums.length - 1;; --j) {
                    // 从右向左定位最后一个质数下标 j
                    if (isPrime(nums[j])) {
                        return j - i;
                    }
                }
            }
        }
    }

    private boolean isPrime(int x) {
        if (x < 2) {
            return false;
        }
        // 试除法检查 2..sqrt(x) 之间是否存在因子
        for (int v = 2; v * v <= x; ++v) {
            if (x % v == 0) {
                return false;
            }
        }
        return true;
    }
}