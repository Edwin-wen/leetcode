// clang-format off
// ============================================================================
// 4062. 成对操作转化数组 - 方法一：判断数组和
// 【算法思路】
// 每次操作将 source[i] 变为 source[i] + source[j] - delta，source[j] 变为 delta，两元素之和不变，故整个数组的总和为不变量。
// 当数组总和相等时，可固定末位下标 n - 1 作为配合位，依次将前 n - 1 个位置调整为 target[i]，总和守恒会自动保证末位也等于 target[n - 1]。因此充要条件为两数组元素和相等（需用 64 位整数或大整数防溢出）。
// 【图示推演】
// 示例: source = [1, 2, 3] (和=6), target = [0, 2, 4] (和=6)
// 操作 (i=0, j=2, delta=4): source[0] = 1+3-4 = 0, source[2] = 4 -> [0, 2, 4]
// 因为 sum(source) == sum(target)，总和守恒且可逐位构造 -> 返回 true
// 【复杂度分析】
// 时间复杂度：O(n)，空间复杂度：O(1)，其中 n 为数组长度。
// ============================================================================
// clang-format on

class Solution {
    public boolean canTransform(int[] source, int[] target) {
        // 用 long 累计两数组对应位置差值之和防溢出
        long d = 0;
        for (int i = 0; i < source.length; ++i) {
            d += source[i] - target[i];
        }
        // 差值总和为 0 等价于两数组元素和相等
        return d == 0;
    }
}