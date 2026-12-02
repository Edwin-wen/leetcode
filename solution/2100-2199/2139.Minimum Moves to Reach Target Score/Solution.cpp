// clang-format off
// ============================================================================
// 2139. 得到目标值的最少行动次数 - 方法一：倒推 + 贪心（递归）
// 【算法思路】
// 从 target 倒推回 1：正向的「加倍」对应倒推的「除以 2」，正向的「加 1」对应倒推的「减 1」。为了让加倍操作尽可能节省步数，应当在数值较大时优先执行折半。
// 递归处理：若 target == 1 返回 0；若 maxDoubles == 0 则只能逐次减 1，返回 target - 1；若 target 为偶数且还有加倍次数则折半并消耗一次加倍；否则减 1。
// 【图示推演】
// 以 target = 19, maxDoubles = 2 为例：
//   19 (奇) -> 18 (步+1) -> 9 (折半, 步+1, d=1)
//   9 (奇)  -> 8 (步+1)  -> 4 (折半, 步+1, d=0)
//   d = 0，剩余 4 - 1 = 3 步 -> 总计 4 + 3 = 7 步
// 【复杂度分析】
// 时间复杂度：O(min(log target, maxDoubles))，空间复杂度：O(min(log target, maxDoubles))。
// ============================================================================
// clang-format on

class Solution {
public:
    int minMoves(int target, int maxDoubles) {
        if (target == 1) {
            return 0;
        }
        if (maxDoubles == 0) {
            // 无加倍次数可用时，只能执行 target - 1 次减一操作
            return target - 1;
        }
        if (target % 2 == 0 && maxDoubles > 0) {
            // 偶数且有加倍次数时，贪心优先折半以最大化缩减幅度
            return 1 + minMoves(target >> 1, maxDoubles - 1);
        }
        return 1 + minMoves(target - 1, maxDoubles);
    }
};