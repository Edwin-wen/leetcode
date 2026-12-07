// clang-format off
// ============================================================================
// 4062. 成对操作转化数组 - 方法一：判断数组和
// 【题目描述】
// 给你两个整数数组 source 和 target。
//
// 在一次 操作 中，你可以选择 source 中两个 不同 的下标 i 和 j，以及任何整数 delta。然后按如下方式更新 source：
//
// - source[i] = source[i] + source[j] - delta
//
// - source[j] = delta
//
// 如果在执行该操作 任意 次（包括零次）后能够使 source 等于 target，则返回 true。否则，返回 false。
//
// 示例 1：
//
// 输入： source = [1,2,3], target = [0,2,4]
//
// 输出： true
//
// 解释：
//
// - 选择下标 i = 0 和 j = 2，并设置 delta = 4。
//
// - 操作前，source[0] = 1 且 source[2] = 3。
//
// - 操作后，
//
// - source[0] = 1 + 3 - 4 = 0
//
// - source[2] = 4
//
// - 因此，source 变为 [0, 2, 4]，这与 target 相等。
//
// - 因此，答案为 true。
//
// 示例 2：
//
// 输入： source = [-5,-5], target = [-15,5]
//
// 输出： true
//
// 解释：
//
// - 选择下标 i = 1 和 j = 0，并设置 delta = -15。
//
// - 操作前，source[1] = -5 且 source[0] = -5。
//
// - 操作后，
//
// - source[1] = -5 + (-5) - (-15) = 5
//
// - source[0] = -15
//
// - 因此，source 变为 [-15, 5]，这与 target 相等。
//
// - 因此，答案为 true。
//
// 示例 3：
//
// 输入： source = [1,2,1], target = [0,2,5]
//
// 输出： false
//
// 解释：
//
// 可以证明，无论执行什么操作，都无法使 source 等于 target。因此，答案为 false。
//
// 提示：
//
// - 2 <= source.length == target.length <= 10^5
//
// - -10^9 <= source[i], target[i] <= 10^9
//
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
public:
    // 使用 64 位整数累计 source 与 target 的元素和之差
    bool canTransform(vector<int>& source, vector<int>& target) {
        long long s = 0;
        for (int x : source) {
            s += x;
        }
        for (int x : target) {
            s -= x;
        }
        // 两数组总和相等即为可转化的充要条件
        return s == 0;
    }
};
