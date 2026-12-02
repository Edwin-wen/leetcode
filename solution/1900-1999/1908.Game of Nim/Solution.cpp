// clang-format off
// ============================================================================
// 1908. Nim 游戏 II - 方法一：状态编码 + 记忆化搜索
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
// clang-format on

class Solution {
public:
    bool nimGame(vector<int>& piles) {
        unordered_map<int, int> memo;
        int p[8] = {1};
        for (int i = 1; i < 8; ++i) {
            p[i] = p[i - 1] * 8;
        }
        // 将各堆石子数按八进制编码为唯一整数作为记忆化键
        auto f = [&](vector<int>& piles) {
            int st = 0;
            for (int i = 0; i < piles.size(); ++i) {
                st += piles[i] * p[i];
            }
            return st;
        };
        function<bool(vector<int>&)> dfs = [&](vector<int>& piles) {
            int st = f(piles);
            if (memo.count(st)) {
                return memo[st];
            }
            for (int i = 0; i < piles.size(); ++i) {
                for (int j = 1; j <= piles[i]; ++j) {
                    piles[i] -= j;
                    // 若存在一步操作使对手必败，则当前玩家必胜（回溯恢复现场）
                    if (!dfs(piles)) {
                        piles[i] += j;
                        return memo[st] = true;
                    }
                    piles[i] += j;
                }
            }
            // 所有操作均无法让对手必败，当前状态为必败态
            return memo[st] = false;
        };
        return dfs(piles);
    }
};