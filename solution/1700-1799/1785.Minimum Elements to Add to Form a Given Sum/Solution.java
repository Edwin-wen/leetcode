// clang-format off
// ============================================================================
// 1785. 构成特定和需要添加的最少元素 - 方法一：贪心
//
// 【算法思路】
// 先用 64 位整数计算当前数组元素总和 s，则与目标值 goal 的绝对差值为 d = |s - goal|。
// 每次添加的元素绝对值不超过 limit，贪心策略是每次尽量添加 ±limit 以最大程度缩小差值。
// 因此最少需要添加的元素个数为 ceil(d / limit) = (d + limit - 1) / limit。
//
// 【图示推演】
// 以 nums = [1, -1, 1], limit = 3, goal = -4 为例：
//   当前总和 s = 1，差值 d = |1 - (-4)| = 5
//   每次最多缩小 limit = 3 -> 需 ceil(5 / 3) = (5 + 3 - 1) / 3 = 2 个元素
//   例如添加 -3 和 -2 即可使总和变为 -4
//
// 【复杂度分析】
// 时间复杂度：O(n)，遍历数组求和一次。
// 空间复杂度：O(1)，仅使用常数额外变量。
// ============================================================================
// clang-format on

class Solution {
    public int minElements(int[] nums, int limit, int goal) {
        // long s = Arrays.stream(nums).asLongStream().sum();
        long s = 0;
        for (int v : nums) {
            s += v;
        }
        // 计算总和与 goal 的绝对差（使用 long 防溢出）
        long d = Math.abs(s - goal);
        // 向上取整求最少添加元素个数
        return (int) ((d + limit - 1) / limit);
    }
}