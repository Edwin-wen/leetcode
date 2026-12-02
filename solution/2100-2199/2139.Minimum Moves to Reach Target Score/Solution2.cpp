// clang-format off
// ============================================================================
// 2139. 得到目标值的最少行动次数 - 方法二：倒推 + 贪心（迭代）
// 【算法思路】
// 与方法一贪心策略相同，将递归改为迭代循环以消除递归调用栈开销。
// 当 maxDoubles > 0 且 target > 1 时循环：若 target 为奇数则减 1，若为偶数则右移一位并减少一次加倍次数；循环结束后将剩余的 target - 1 一次性累加到答案。
// 【图示推演】
// 以 target = 10, maxDoubles = 4 为例：
//   10 -> 5 (折半, ans=1, d=3) -> 4 (减1, ans=2)
//   4  -> 2 (折半, ans=3, d=2) -> 1 (折半, ans=4, d=1)
//   target == 1 结束循环，ans += 0 -> 返回 4
// 【复杂度分析】
// 时间复杂度：O(min(log target, maxDoubles))，空间复杂度：O(1)。
// ============================================================================
// clang-format on

class Solution {
public:
    int minMoves(int target, int maxDoubles) {
        int ans = 0;
        while (maxDoubles > 0 && target > 1) {
            ++ans;
            if (target % 2 == 1) {
                // 当前为奇数，先减 1 变为偶数
                --target;
            } else {
                --maxDoubles;
                // 当前为偶数，贪心折半并消耗一次加倍次数
                target >>= 1;
            }
        }
        // 加倍次数用尽或到达 1 后，一次性加上剩余减一操作
        ans += target - 1;
        return ans;
    }
};