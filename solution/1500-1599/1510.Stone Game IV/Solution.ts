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

function winnerSquareGame(n: number): boolean {
    const f = new Array<number>(n + 1).fill(-1);

    const dfs = (i: number): boolean => {
        if (i <= 0) {
            return false;
        }
        // 已记忆化则直接返回胜负状态
        if (f[i] !== -1) {
            return f[i] === 1;
        }

        const k = Math.floor(Math.sqrt(i));
        for (let j = 1; j <= k; j++) {
            // 发现可转移至对手必败态的平方数取法，标记必胜
            if (!dfs(i - j * j)) {
                f[i] = 1;
                return true;
            }
        }

        // 无必胜策略，标记当前状态为必败
        f[i] = 0;
        return false;
    };

    return dfs(n);
}
