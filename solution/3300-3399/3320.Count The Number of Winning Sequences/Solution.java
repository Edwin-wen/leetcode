// clang-format off
// ============================================================================
// 3320. 统计能获胜的出招序列数 - 方法一：记忆化搜索
//
// 【题目描述】
// Alice 和 Bob 正在玩一个幻想战斗游戏，游戏共有 n 回合，每回合双方各自都会召唤一个魔法生物：火龙（F）、水蛇（W）或地精（E）。每回合中，双方 同时 召唤魔法生物，并根据以下规则得分：
//
// - 如果一方召唤火龙而另一方召唤地精，召唤 火龙 的玩家将获得一分。
//
// - 如果一方召唤水蛇而另一方召唤火龙，召唤 水蛇 的玩家将获得一分。
//
// - 如果一方召唤地精而另一方召唤水蛇，召唤 地精 的玩家将获得一分。
//
// - 如果双方召唤相同的生物，那么两个玩家都不会获得分数。
//
// 给你一个字符串 s，包含 n 个字符 'F'、'W' 和 'E'，代表 Alice 每回合召唤的生物序列：
//
// - 如果 s[i] == 'F'，Alice 召唤火龙。
//
// - 如果 s[i] == 'W'，Alice 召唤水蛇。
//
// - 如果 s[i] == 'E'，Alice 召唤地精。
//
// Bob 的出招序列未知，但保证 Bob 不会在连续两个回合中召唤相同的生物。如果在 n 轮后 Bob 获得的总分 严格大于 Alice 的总分，则 Bob 战胜 Alice。
//
// 返回 Bob 可以用来战胜 Alice 的不同出招序列的数量。
//
// 由于答案可能非常大，请返回答案对 10^9 + 7 取余 后的结果。
//
// 示例 1：
//
// 输入： s = "FFF"
//
// 输出： 3
//
// 解释：
//
// Bob 可以通过以下 3 种出招序列战胜 Alice："WFW"、"FWF" 或 "WEW"。注意，其他如 "WWE" 或 "EWW" 的出招序列是无效的，因为 Bob 不能在连续两个回合中使用相同的生物。
//
// 示例 2：
//
// 输入： s = "FWEFW"
//
// 输出： 18
//
// 解释：
//
// Bob 可以通过以下出招序列战胜 Alice："FWFWF"、"FWFWE"、"FWEFE"、"FWEWE"、"FEFWF"、"FEFWE"、"FEFEW"、"FEWFE"、"WFEFE"、"WFEWE"、"WEFWF"、"WEFWE"、"WEFEF"、"WEFEW"、"WEWFW"、"WEWFE"、"EWFWE" 或 "EWEWE"。
//
// 提示：
//
// - 1 <= s.length <= 1000
//
// - s[i] 是 'F'、'W' 或 'E' 中的一个。
//
// 【算法思路】
// 将 'F'、'W'、'E' 分别映射为 0、1、2，定义 calc(x, y) 表示 Alice 出 x、Bob 出 y 时 (Alice得分 - Bob得分) 的增量（+1/0/-1）。
// 设计记忆化搜索 dfs(i, j, k)：表示当前进行到第 i 回合、此前 Alice 与 Bob 的分差为 j（非 Python 语言中平移 +n 保证下标非负）、且 Bob 上一回合召唤的生物为 k 时，能使 Bob 最终严格获胜（总分差 < 0）的方案数。
// 剪枝：若剩余回合数 n - i <= 当前分差，则即便 Bob 后续全胜也无法反超，直接返回 0；每回合枚举与 k 不同的生物 l 进行状态转移并取模 10^9 + 7。
//
// 【图示推演】
// 以 s = 「FFF」 为例（F=0, W=1, E=2，W 克 F 得 -1，E 负 F 得 +1）：
//   初始 dfs(0, 分差=0, 上次=无)
//   ├─ 回合0选 W(分差-1) -> 回合1选 F(分差-1) -> 回合2选 W(分差-2<0) ✓ 「WFW」
//   ├─ 回合0选 W(分差-1) -> 回合1选 E(分差0)  -> 回合2选 W(分差-1<0) ✓ 「WEW」
//   └─ 回合0选 F(分差0)  -> 回合1选 W(分差-1) -> 回合2选 F(分差-1<0) ✓ 「FWF」
//   共 3 种获胜序列。
//
// 【复杂度分析】
// 时间复杂度：O(n^2)，状态数为 n * (2n + 1) * 4，每个状态枚举常数次转移。
// 空间复杂度：O(n^2)，记忆化表存储全部状态结果。
// ============================================================================
// clang-format on

class Solution {
    private int n;
    private char[] s;
    private int[] d = new int[26];
    private Integer[][][] f;
    private final int mod = (int) 1e9 + 7;

    public int countWinningSequences(String s) {
        d['W' - 'A'] = 1;
        d['E' - 'A'] = 2;
        this.s = s.toCharArray();
        n = this.s.length;
        // 分差平移 +n，第三维 0..2 表示上次出招，3 表示尚未出招
        f = new Integer[n][n + n + 1][4];
        return dfs(0, n, 3);
    }

    private int dfs(int i, int j, int k) {
        // 剪枝：剩余回合数不足以反超 Alice 时直接返回 0
        if (n - i <= j - n) {
            return 0;
        }
        if (i >= n) {
            // 全部回合结束，分差严格小于 0 表示 Bob 获胜
            return j - n < 0 ? 1 : 0;
        }
        if (f[i][j][k] != null) {
            return f[i][j][k];
        }

        int ans = 0;
        for (int l = 0; l < 3; ++l) {
            if (l == k) {
                continue;
            }
            // 枚举本回合与上次不同的生物 l，更新分差并累加方案数
            ans = (ans + dfs(i + 1, j + calc(d[s[i] - 'A'], l), l)) % mod;
        }
        return f[i][j][k] = ans;
    }

    private int calc(int x, int y) {
        if (x == y) {
            return 0;
        }
        if (x < y) {
            return x == 0 && y == 2 ? 1 : -1;
        }
        return x == 2 && y == 0 ? -1 : 1;
    }
}
