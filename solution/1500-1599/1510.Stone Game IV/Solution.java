// clang-format off
// ============================================================================
// 1510. 石子游戏 IV - 方法一：记忆化搜索
// 【算法思路】
// 博弈局面仅由当前剩余石子数 i 决定：定义 dfs(i) 表示剩余 i 个石子时先手是否必胜，i <= 0 时无法操作为必败态 false。
// 枚举所有合法平方数取法 j^2 <= i，只要存在某个后继状态 dfs(i - j^2) 为 false（对手必败），当前状态即为必胜态 true；用数组或缓存记忆化避免重复计算。
// 【图示推演】
// n = 4: dfs(0)=F, dfs(1): 取1->dfs(0)=F => T
// dfs(2): 取1->dfs(1)=T => F; dfs(3): 取1->dfs(2)=F => T
// dfs(4): 取4->dfs(0)=F => T (Alice 必胜)
// 【复杂度分析】
// 时间复杂度：O(n * sqrt(n))，空间复杂度：O(n)。
// ============================================================================
// clang-format on

class Solution {
    private Boolean[] f;

    public boolean winnerSquareGame(int n) {
        f = new Boolean[n + 1];
        return dfs(n);
    }

    private boolean dfs(int i) {
        if (i <= 0) {
            return false;
        }
        // 已计算过的状态直接从记忆化数组返回
        if (f[i] != null) {
            return f[i];
        }
        int k = (int) Math.sqrt(i);
        for (int j = 1; j <= k; j++) {
            // 只要有一种取法让对手面对必败态，先手即必胜
            if (!dfs(i - j * j)) {
                return f[i] = true;
            }
        }
        // 所有取法都导向对手必胜，标记当前必败
        return f[i] = false;
    }
}
