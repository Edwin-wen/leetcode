// clang-format off
// ============================================================================
// 2344. 使数组可以被整除的最少删除次数 - 方法一：数学 + 排序
//
// 【题目描述】
// 给你两个正整数数组 nums 和 numsDivide 。你可以从 nums 中删除任意数目的元素。
//
// 请你返回使 nums 中 最小 元素可以整除 numsDivide 中所有元素的 最少 删除次数。如果无法得到这样的元素，返回 -1 。
//
// 如果 y % x == 0 ，那么我们说整数 x 整除 y 。
//
// 示例 1：
//
// 输入：nums = [2,3,2,4,3], numsDivide = [9,6,9,3,15]
// 输出：2
// 解释：
// [2,3,2,4,3] 中最小元素是 2 ，它无法整除 numsDivide 中所有元素。
// 我们从 nums 中删除 2 个大小为 2 的元素，得到 nums = [3,4,3] 。
// [3,4,3] 中最小元素为 3 ，它可以整除 numsDivide 中所有元素。
// 可以证明 2 是最少删除次数。
//
// 示例 2：
//
// 输入：nums = [4,3,6], numsDivide = [8,2,6,10]
// 输出：-1
// 解释：
// 我们想 nums 中的最小元素可以整除 numsDivide 中的所有元素。
// 没有任何办法可以达到这一目的。
//
// 提示：
//
// - 1 <= nums.length, numsDivide.length <= 10^5
//
// - 1 <= nums[i], numsDivide[i] <= 10^9
//
// 【算法思路】
// 若某整数能整除 numsDivide 中的所有元素，则它必然是 numsDivide 全体元素的最大公约数 x 的因子。
// 先求出 x = gcd(numsDivide)，再将 nums 升序排序并从左到右扫描：第一个能整除 x 的元素即为合法最小值，其下标即为需要删除的较小元素个数；若不存在则返回 -1。
//
// 【图示推演】
// 示例：nums = [2, 3, 2, 4, 3], numsDivide = [9, 6, 9, 3, 15]
// 1. 计算最大公约数：x = gcd(9, 6, 9, 3, 15) = 3
// 2. 排序 nums：[2, 2, 3, 3, 4]
// 3. 扫描：i=0(2 不整除 3) -> i=1(2 不整除 3) -> i=2(3 整除 3，返回下标 2)
//
// 【复杂度分析】
// 时间复杂度：O(m + log M + n log n)，其中 n、m 分别为 nums 与 numsDivide 长度，M 为 numsDivide 最大值。
// 空间复杂度：O(log n)（排序栈空间）。
// ============================================================================
// clang-format on

class Solution {
    public int minOperations(int[] nums, int[] numsDivide) {
        int x = 0;
        for (int v : numsDivide) {
            // 累求 numsDivide 全体元素的最大公约数 x
            x = gcd(x, v);
        }
        // 升序排序 nums，确保首次命中即为最小合法因子
        Arrays.sort(nums);
        for (int i = 0; i < nums.length; ++i) {
            // 若 nums[i] 整除 x，删除前面 i 个较小元素即可
            if (x % nums[i] == 0) {
                return i;
            }
        }
        return -1;
    }

    private int gcd(int a, int b) {
        return b == 0 ? a : gcd(b, a % b);
    }
}