// clang-format off
// ============================================================================
// 4098. 最小化 GCD 连通数组的最大值 - 方法一：数学 + 贪心
// 【算法思路】
// 若 value == 1 则无解。否则求出 value 的最小质因子 p：由于相邻两项严格递增且 gcd > 1，与 value 相邻的项与 value 之差至少为 p，其余相邻项之差至少为 2。
// 因为 value 与其最小质因子 p 同奇偶，所以 value ± p 必为偶数，此后每次增减 2 均可保持为偶数且 gcd >= 2。检查左侧能否保证 nums[0] > 0，若可行则返回右侧最小末尾值。
// 【图示推演】
// 以 n = 4, index = 2, value = 8 为例：最小质因子 p = 2
// 向左紧贴构造：nums[1] = 8 - 2 = 6, nums[0] = 6 - 2 = 4 > 0 (合法)
// 向右紧贴构造：nums[3] = 8 + 2 = 10 -> 最小最大值为 10
// 【复杂度分析】
// 时间复杂度：O(sqrt(value))，用于试除法求 value 的最小质因子。
// 空间复杂度：O(1)，仅使用常数级额外变量。
// ============================================================================
// clang-format on

class Solution {
    public long minimumMaxValue(int n, int index, int value) {
        if (value == 1) {
            return -1;
        }

        long p = value;
        // 试除法求出 value 的最小质因子 p
        for (long x = 2; x * x <= value; x++) {
            if (value % x == 0) {
                p = x;
                break;
            }
        }

        // 若左侧紧贴构造后 nums[0] <= 0 则无合法数组
        if ((long) value - p - ((long) index - 1) * 2 <= 0) {
            return -1;
        }
        if (index == n - 1) {
            return value;
        }
        // 计算右侧紧贴构造时的最小末尾元素 nums[n - 1]
        return (long) value + p + ((long) n - 2 - index) * 2;
    }
}