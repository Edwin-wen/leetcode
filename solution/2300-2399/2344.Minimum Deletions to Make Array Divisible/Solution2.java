// clang-format off
// ============================================================================
// 2344. 使数组可以被整除的最少删除次数 - 方法二：数学 + 枚举（无需排序）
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
// 求出 numsDivide 的最大公约数 x 后，无需对 nums 排序。
// 先线性扫描 nums 找出能整除 x 的最小元素 y（若不存在直接返回 -1），再统计 nums 中严格小于 y 的元素个数，即为最少删除次数。
//
// 【图示推演】
// 示例：nums = [2, 3, 2, 4, 3], numsDivide = [9, 6, 9, 3, 15]
// 1. 计算 x = gcd(9, 6, 9, 3, 15) = 3
// 2. 扫描 nums 找最小合法因子：满足 3 % v == 0 的最小值为 y = 3
// 3. 统计 nums 中小于 3 的元素：[2, 2] 共 2 个 -> 返回 2
//
// 【复杂度分析】
// 时间复杂度：O(m + log M + n)，其中 n、m 分别为两数组长度，M 为 numsDivide 最大值。
// 空间复杂度：O(1)。
// ============================================================================
// clang-format on

class Solution {
    public int minOperations(int[] nums, int[] numsDivide) {
        int x = 0;
        for (int v : numsDivide) {
            // 累求 numsDivide 的最大公约数 x
            x = gcd(x, v);
        }
        int y = 1 << 30;
        for (int v : nums) {
            if (x % v == 0) {
                // 找出能整除 x 的最小元素 y
                y = Math.min(y, v);
            }
        }
        if (y == 1 << 30) {
            return -1;
        }
        int ans = 0;
        for (int v : nums) {
            // 统计小于 y 的元素总数作为最少删除次数
            if (v < y) {
                ++ans;
            }
        }
        return ans;
    }

    private int gcd(int a, int b) {
        return b == 0 ? a : gcd(b, a % b);
    }
}