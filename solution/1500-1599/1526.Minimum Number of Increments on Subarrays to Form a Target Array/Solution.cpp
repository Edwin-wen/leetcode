// clang-format off
// ============================================================================
// 1526. 形成目标数组的子数组最少增加次数 - 方法一：动态规划
// 【算法思路】
// 设 f[i] 为构造前缀 target[0..i] 所需的最少操作次数，初始 f[0] = target[0]。
// 当考察 target[i] 时：若 target[i] <= target[i-1]，则构造 target[i-1] 时的操作可顺带覆盖位置 i，无需新增操作；若 target[i] > target[i-1]，则必须额外增加 target[i] - target[i-1] 次操作。
// 由于 f[i] 仅依赖 f[i-1]，可用单个变量滚动累加相邻正差值。
// 【图示推演】
// 以 target = [3, 1, 5, 4, 2] 为例：
//   i=0: f = 3
//   i=1: 1 <= 3 -> f = 3
//   i=2: 5 >  1 -> f = 3 + (5 - 1) = 7
//   i=3: 4 <= 5 -> f = 7
//   i=4: 2 <= 4 -> f = 7 -> 返回 7。
// 【复杂度分析】
// 时间复杂度：O(n)，n 为数组长度，单次线性遍历。
// 空间复杂度：O(1)，仅使用常数级变量。
// ============================================================================
// clang-format on

class Solution {
public:
    int minNumberOperations(vector<int>& target) {
        // 初始构造 target[0] 至少需要 target[0] 次操作
        int f = target[0];
        for (int i = 1; i < target.size(); ++i) {
            if (target[i] > target[i - 1]) {
                // 当前高度超过前一项时，累加额外的高度差操作数
                f += target[i] - target[i - 1];
            }
        }
        return f;
    }
};