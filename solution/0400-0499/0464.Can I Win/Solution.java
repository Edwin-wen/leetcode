// clang-format off
// ============================================================================
// 464. 我能赢吗 - 方法一：状态压缩 + 记忆化搜索
//
// 【算法思路】
// 特判：若可选整数 1..maxChoosableInteger 的总和仍小于 desiredTotal，则双方都无法达到目标，先手必败返回 false。
// 由于 maxChoosableInteger <= 20，可用二进制整数 mask 表示已经选过的数字集合，定义 dfs(mask, s) 返回「当前已选集合为 mask、当前累计和为 s 时，当前轮到的玩家是否必胜」。
// 枚举每一个尚未被选择的数字 i：若选择 i 后立即达到目标（s + i >= desiredTotal），或者对手在新状态 dfs(mask | (1 << i), s + i) 下必败，则当前玩家必胜；并用哈希表对 mask 记忆化搜索避免重复状态计算。
//
// 【图示推演】
// 以 maxChoosableInteger = 10, desiredTotal = 11 为例：
// 总和 55 >= 11。dfs(mask=0, s=0) 中先手尝试选任意 i in [1, 10]：
// 由于 i <= 10 < 11 无法一步胜；轮到后手时，剩 11 - i <= 10 必存在未选大数（例如先手选 1，后手选 10 即达 11 >= 11）。
// 因此对先手所有选择，后手状态均为 true，故 dfs(0, 0) 返回 false。
//
// 【复杂度分析】
// 时间复杂度：O(n * 2^n)，其中 n = maxChoosableInteger，最多有 2^n 个状态，每个状态遍历最多 n 个可选数字。
// 空间复杂度：O(2^n)，记忆化哈希表最多存储 2^n 个掩码状态。
// ============================================================================
// clang-format on

class Solution {
    private Map<Integer, Boolean> f = new HashMap<>();
    private int maxChoosableInteger;
    private int desiredTotal;

    public boolean canIWin(int maxChoosableInteger, int desiredTotal) {
        // 所有可用整数之和不足目标和时，先手必输
        if ((1 + maxChoosableInteger) * maxChoosableInteger / 2 < desiredTotal) {
            return false;
        }
        this.maxChoosableInteger = maxChoosableInteger;
        this.desiredTotal = desiredTotal;
        return dfs(0, 0);
    }

    private boolean dfs(int mask, int s) {
        // 查询当前位掩码状态是否已有缓存结论
        if (f.containsKey(mask)) {
            return f.get(mask);
        }
        for (int i = 0; i < maxChoosableInteger; ++i) {
            if ((mask >> i & 1) == 0) {
                // 选数 i+1 后累计和达标或对手返回 false，即代表当前策略必胜
                if (s + i + 1 >= desiredTotal || !dfs(mask | 1 << i, s + i + 1)) {
                    f.put(mask, true);
                    return true;
                }
            }
        }
        f.put(mask, false);
        return false;
    }
}