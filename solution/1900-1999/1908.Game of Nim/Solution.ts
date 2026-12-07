// ============================================================================
// 1908. Nim 游戏 II - 方法一：状态编码 + 记忆化搜索
//
// 【题目描述】
// Alice 和 Bob 交替进行一个游戏，由 Alice 先手。
//
// 在游戏中，共有 n 堆石头。在每个玩家的回合中，玩家需要 选择 任一非空石头堆，从中移除任意 非零 数量的石头。如果不能移除任意的石头，就输掉游戏，同时另一人获胜。
//
// 给定一个整数数组 piles ，piles[i] 为 第 i 堆石头的数量，如果 Alice 能获胜返回 true ，反之返回 false 。
//
// Alice 和 Bob 都会采取 最优策略 。
//
// 示例 1：
//
// 输入：piles = [1]
// 输出：true
// 解释：只有一种可能的情况：
// - 第一回合，Alice 移除了第 1 堆中 1 块石头。piles = [0]。
// - 第二回合，Bob 没有任何石头可以移除。Alice 获胜。
//
// 示例 2：
//
// 输入：piles = [1,1]
// 输出：false
// 解释：可以证明，Bob一定能获胜。一种可能的情况：
// - 第一回合，Alice 移除了第 1 堆中 1 块石头。 piles = [0,1]。
// - 第二回合，Bob 移除了第 2 堆中 1 块石头。 piles = [0,0]。
// - 第三回合，Alice 没有任何石头可以移除。Bob 获胜。
//
// 示例 3：
//
// 输入：piles = [1,2,3]
// 输出：false
// 解释：可以证明，Bob一定能获胜。一种可能的情况：
// - 第一回合，Alice 移除了第 3 堆中 3 块石头。 piles = [1,2,0]。
// - 第二回合，Bob 移除了第 2 堆中 1 块石头。 piles = [1,1,0]。
// - 第三回合，Alice 移除了第 1 堆中 1 块石头。piles = [0,1,0]。
// - 第四回合，Bob 移除了第 2 堆中 1 块石头。 piles = [0,0,0]。
// - 第三回合，Alice 没有任何石头可以移除。Bob 获胜。
//
// 提示：
//
// - n == piles.length
//
// - 1 <= n <= 7
//
// - 1 <= piles[i] <= 7
//
// 进阶：你能想出一个 线性时间 的解决方案吗？虽然这一答案可能超出了面试所需的范围，但了解它可能会很有趣。
//
// 【算法思路】
// 堆数 n <= 7 且每堆石子数 <= 7，总状态数至多 8^7，可用八进制整数（或 Python 元组）唯一编码当前各堆石子数。
// 定义 dfs(piles) 表示当前轮到行动的玩家能否必胜：枚举选择第 i 堆并移走 j 颗石子（1 <= j <= piles[i]），只要存在一种操作使后手进入必败态（!dfs(next)），当前状态即为必胜态；若所有后继均为必胜态，则当前为必败态。
// 用哈希表 memo 缓存已计算的状态，避免重复搜索。
//
// 【图示推演】
// 示例: piles = [1, 1]
// Alice 只能取第 0 堆得 [0, 1] 或第 1 堆得 [1, 0]
// 子状态 [0, 1] -> Bob 取完得 [0, 0](必败) -> [0, 1] 为必胜态
// Alice 的所有后继均为必胜态 -> [1, 1] 为必败态，返回 false
//
// 【复杂度分析】
// - 时间复杂度：O(n * M * (M + 1)^n)，其中 n <= 7 为堆数，M <= 7 为单堆最大石子数。
// - 空间复杂度：O((M + 1)^n)，用于记忆化缓存状态结果。
// ============================================================================

function nimGame(piles: number[]): boolean {
    const p: number[] = Array(8).fill(1);
    for (let i = 1; i < 8; ++i) {
        p[i] = p[i - 1] * 8;
    }
    // 将各堆石子数编码为八进制整数作为状态键
    const f = (piles: number[]): number => {
        let st = 0;
        for (let i = 0; i < piles.length; ++i) {
            st += piles[i] * p[i];
        }
        return st;
    };
    const memo: Map<number, boolean> = new Map();
    const dfs = (piles: number[]): boolean => {
        const st = f(piles);
        if (memo.has(st)) {
            return memo.get(st)!;
        }
        for (let i = 0; i < piles.length; ++i) {
            for (let j = 1; j <= piles[i]; ++j) {
                piles[i] -= j;
                // 存在使对手必败的后继状态时，当前状态为必胜态
                if (!dfs(piles)) {
                    piles[i] += j;
                    memo.set(st, true);
                    return true;
                }
                piles[i] += j;
            }
        }
        // 所有后继均无法致胜，缓存并返回 false
        memo.set(st, false);
        return false;
    };
    return dfs(piles);
}
