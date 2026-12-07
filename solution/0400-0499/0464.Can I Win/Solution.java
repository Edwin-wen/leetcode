// clang-format off
// ============================================================================
// 464. 我能赢吗 - 方法一：状态压缩 + 记忆化搜索
//
// 【题目描述】
// 在 "100 game" 这个游戏中，两名玩家轮流选择从 1 到 10 的任意整数，累计整数和，先使得累计整数和 达到或超过 100 的玩家，即为胜者。
//
// 如果我们将游戏规则改为 “玩家 不能 重复使用整数” 呢？
//
// 例如，两个玩家可以轮流从公共整数池中抽取从 1 到 15 的整数（不放回），直到累计整数和 >= 100。
//
// 给定两个整数 maxChoosableInteger （整数池中可选择的最大数）和 desiredTotal（累计和），若先出手的玩家能稳赢则返回 true ，否则返回 false 。假设两位玩家游戏时都表现 最佳 。
//
// 示例 1：
//
// 输入：maxChoosableInteger = 10, desiredTotal = 11
// 输出：false
// 解释：
// 无论第一个玩家选择哪个整数，他都会失败。
// 第一个玩家可以选择从 1 到 10 的整数。
// 如果第一个玩家选择 1，那么第二个玩家只能选择从 2 到 10 的整数。
// 第二个玩家可以通过选择整数 10（那么累积和为 11 >= desiredTotal），从而取得胜利.
// 同样地，第一个玩家选择任意其他整数，第二个玩家都会赢。
//
// 示例 2:
//
// 输入：maxChoosableInteger = 10, desiredTotal = 0
// 输出：true
//
// 示例 3:
//
// 输入：maxChoosableInteger = 10, desiredTotal = 1
// 输出：true
//
// 提示:
//
// - 1 <= maxChoosableInteger <= 20
//
// - 0 <= desiredTotal <= 300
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