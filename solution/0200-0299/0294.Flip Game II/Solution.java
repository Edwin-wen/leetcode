// clang-format off
// ============================================================================
// 294. 翻转游戏 II - 方法一：状态压缩 + 记忆化博弈搜索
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