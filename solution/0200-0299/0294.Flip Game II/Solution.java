// clang-format off
// ============================================================================
// 294. 翻转游戏 II - 方法一：状态压缩 + 记忆化博弈搜索
//
// 【题目描述】
// 你和朋友玩一个叫做「翻转游戏」的游戏。游戏规则如下：
//
// 给你一个字符串 currentState ，其中只含 '+' 和 '-' 。你和朋友轮流将 连续 的两个 "++" 反转成 "--" 。当一方无法进行有效的翻转时便意味着游戏结束，则另一方获胜。默认每个人都会采取最优策略。
//
// 请你写出一个函数来判定起始玩家 是否存在必胜的方案 ：如果存在，返回 true ；否则，返回 false 。
//
// 示例 1：
//
// 输入：currentState = "++++"
// 输出：true
// 解释：起始玩家可将中间的 "++" 翻转变为 "+--+" 从而得胜。
//
// 示例 2：
//
// 输入：currentState = "+"
// 输出：false
//
// 提示：
//
// - 1 <= currentState.length <= 60
//
// - currentState[i] 不是 '+' 就是 '-'
//
// - 不能有超过 20 个连续的 '+'。
//
// 进阶：请推导你算法的时间复杂度。
//
// 【算法思路】
// 题目中 n <= 60，仅关心每个位置是 '+' 还是 '-'，可用一个 64 位整数位掩码 mask 表示当前局面（第 i 位为 1 表示 '+'，0 表示 '-'）。
// 定义 dfs(mask) 表示当前行动方在局面 mask 下是否必胜：枚举所有满足第 i 位与第 i + 1 位均为 1 的位置，翻转这两位（与 (1<<i)^(1<<(i+1)) 异或）转移到后继局面 next_mask。
// 只要存在至少一个后继局面使得对手必败（即 dfs(next_mask) == false），当前玩家即可通过该步获胜；若所有合法走法都会让对手获胜（或无路可走），则当前玩家必败。使用 memo 哈希表缓存已搜索过的 mask 状态。
//
// 【图示推演】
// 示例：currentState = 「++++」(mask = 0b1111)
// i=0: 翻前两位 -> 0b1100 (「--++」), 对手可再翻得 0b0000 -> 对手胜 -> 放弃
// i=1: 翻中两位 -> 0b1001 (「+--+」), 对手无连续「++」可翻 -> dfs(0b1001)=false
// 存在使对手必败的后继状态 -> 当前先手返回 true
//
// 【复杂度分析】
// - 时间复杂度：最坏情况受限于可达状态数，约为 O(n * 2^n)（实际有大量剪枝与状态重合）。
// - 空间复杂度：O(2^n)，记忆化表与递归调用栈占用空间。
// ============================================================================
// clang-format on

class Solution {
    private int n;
    private Map<Long, Boolean> memo = new HashMap<>();

    public boolean canWin(String currentState) {
        long mask = 0;
        n = currentState.length();
        for (int i = 0; i < n; ++i) {
            // 用 long 位掩码记录每个位置是否为 '+'
            if (currentState.charAt(i) == '+') {
                mask |= 1 << i;
            }
        }
        return dfs(mask);
    }

    private boolean dfs(long mask) {
        // 若状态已缓存则直接返回结果
        if (memo.containsKey(mask)) {
            return memo.get(mask);
        }
        for (int i = 0; i < n - 1; ++i) {
            if ((mask & (1 << i)) == 0 || (mask & (1 << (i + 1))) == 0) {
                continue;
            }
            // 枚举所有连续两个 '+' 并翻转，只要有一步让对手输即可获胜
            if (dfs(mask ^ (1 << i) ^ (1 << (i + 1)))) {
                continue;
            }
            memo.put(mask, true);
            return true;
        }
        memo.put(mask, false);
        return false;
    }
}