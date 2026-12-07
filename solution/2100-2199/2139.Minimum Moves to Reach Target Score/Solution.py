# ============================================================================
# 2139. 得到目标值的最少行动次数 - 方法一：倒推 + 贪心（递归）
# 【题目描述】
# 你正在玩一个整数游戏。从整数 1 开始，期望得到整数 target 。
#
# 在一次行动中，你可以做下述两种操作之一：
#
# - 递增，将当前整数的值加 1（即， x = x + 1）。
#
# - 加倍，使当前整数的值翻倍（即，x = 2 * x）。
#
# 在整个游戏过程中，你可以使用 递增 操作 任意 次数。但是只能使用 加倍 操作 至多 maxDoubles 次。
#
# 给你两个整数 target 和 maxDoubles ，返回从 1 开始得到 target 需要的最少行动次数。
#
# 示例 1：
#
# 输入：target = 5, maxDoubles = 0
# 输出：4
# 解释：一直递增 1 直到得到 target 。
#
# 示例 2：
#
# 输入：target = 19, maxDoubles = 2
# 输出：7
# 解释：最初，x = 1 。
# 递增 3 次，x = 4 。
# 加倍 1 次，x = 8 。
# 递增 1 次，x = 9 。
# 加倍 1 次，x = 18 。
# 递增 1 次，x = 19 。
#
# 示例 3：
#
# 输入：target = 10, maxDoubles = 4
# 输出：4
# 解释：
# 最初，x = 1 。
# 递增 1 次，x = 2 。
# 加倍 1 次，x = 4 。
# 递增 1 次，x = 5 。
# 加倍 1 次，x = 10 。
#
# 提示：
#
# - 1 <= target <= 10^9
#
# - 0 <= maxDoubles <= 100
#
# 【算法思路】
# 从 target 倒推回 1：正向的「加倍」对应倒推的「除以 2」，正向的「加 1」对应倒推的「减 1」。为了让加倍操作尽可能节省步数，应当在数值较大时优先执行折半。
# 递归处理：若 target == 1 返回 0；若 maxDoubles == 0 则只能逐次减 1，返回 target - 1；若 target 为偶数且还有加倍次数则折半并消耗一次加倍；否则减 1。
# 【图示推演】
# 以 target = 19, maxDoubles = 2 为例：
#   19 (奇) -> 18 (步+1) -> 9 (折半, 步+1, d=1)
#   9 (奇)  -> 8 (步+1)  -> 4 (折半, 步+1, d=0)
#   d = 0，剩余 4 - 1 = 3 步 -> 总计 4 + 3 = 7 步
# 【复杂度分析】
# 时间复杂度：O(min(log target, maxDoubles))，空间复杂度：O(min(log target, maxDoubles))。
# ============================================================================

class Solution:
    def minMoves(self, target: int, maxDoubles: int) -> int:
        if target == 1:
            return 0
        if maxDoubles == 0:
            # 无加倍次数可用时，只能执行 target - 1 次减一操作
            return target - 1
        if target % 2 == 0 and maxDoubles:
            # 偶数且有加倍次数时，贪心优先折半以最大化缩减幅度
            return 1 + self.minMoves(target >> 1, maxDoubles - 1)
        return 1 + self.minMoves(target - 1, maxDoubles)
