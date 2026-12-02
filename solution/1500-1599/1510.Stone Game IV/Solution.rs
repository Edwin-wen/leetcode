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

impl Solution {
    pub fn winner_square_game(n: i32) -> bool {
        let mut f = vec![-1; (n + 1) as usize];

        fn dfs(i: i32, f: &mut Vec<i8>) -> bool {
            if i <= 0 {
                return false;
            }

            let idx = i as usize;
            // 命中记忆化数组直接返回胜负结果
            if f[idx] != -1 {
                return f[idx] == 1;
            }

            let k = (i as f64).sqrt() as i32;
            for j in 1..=k {
                // 若取走 j*j 后对手必败，则当前玩家必胜
                if !dfs(i - j * j, f) {
                    f[idx] = 1;
                    return true;
                }
            }

            // 所有转移均无法令对手必败，记录为必败态
            f[idx] = 0;
            false
        }

        dfs(n, &mut f)
    }
}
