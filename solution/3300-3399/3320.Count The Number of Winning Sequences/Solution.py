# ============================================================================
# 3320. 统计能获胜的出招序列数 - 方法一：记忆化搜索
#
# 【算法思路】
# 将 'F'、'W'、'E' 分别映射为 0、1、2，定义 calc(x, y) 表示 Alice 出 x、Bob 出 y 时 (Alice得分 - Bob得分) 的增量（+1/0/-1）。
# 设计记忆化搜索 dfs(i, j, k)：表示当前进行到第 i 回合、此前 Alice 与 Bob 的分差为 j（非 Python 语言中平移 +n 保证下标非负）、且 Bob 上一回合召唤的生物为 k 时，能使 Bob 最终严格获胜（总分差 < 0）的方案数。
# 剪枝：若剩余回合数 n - i <= 当前分差，则即便 Bob 后续全胜也无法反超，直接返回 0；每回合枚举与 k 不同的生物 l 进行状态转移并取模 10^9 + 7。
#
# 【图示推演】
# 以 s = 「FFF」 为例（F=0, W=1, E=2，W 克 F 得 -1，E 负 F 得 +1）：
#   初始 dfs(0, 分差=0, 上次=无)
#   ├─ 回合0选 W(分差-1) -> 回合1选 F(分差-1) -> 回合2选 W(分差-2<0) ✓ 「WFW」
#   ├─ 回合0选 W(分差-1) -> 回合1选 E(分差0)  -> 回合2选 W(分差-1<0) ✓ 「WEW」
#   └─ 回合0选 F(分差0)  -> 回合1选 W(分差-1) -> 回合2选 F(分差-1<0) ✓ 「FWF」
#   共 3 种获胜序列。
#
# 【复杂度分析】
# 时间复杂度：O(n^2)，状态数为 n * (2n + 1) * 4，每个状态枚举常数次转移。
# 空间复杂度：O(n^2)，记忆化表存储全部状态结果。
# ============================================================================

class Solution:
    def countWinningSequences(self, s: str) -> int:
        def calc(x: int, y: int) -> int:
            if x == y:
                return 0
            if x < y:
                return 1 if x == 0 and y == 2 else -1
            return -1 if x == 2 and y == 0 else 1

        @cache
        def dfs(i: int, j: int, k: int) -> int:
            # 剪枝：剩余回合数不足以反超 Alice 时直接返回 0
            if len(s) - i <= j:
                return 0
            if i >= len(s):
                # 全部回合结束，分差严格小于 0 表示 Bob 获胜
                return int(j < 0)
            res = 0
            for l in range(3):
                if l == k:
                    continue
                # 枚举本回合与上次不同的生物 l，更新分差并累加方案数
                res = (res + dfs(i + 1, j + calc(d[s[i]], l), l)) % mod
            return res

        mod = 10**9 + 7
        d = {"F": 0, "W": 1, "E": 2}
        ans = dfs(0, 0, -1)
        # 及时释放记忆化缓存，避免多组测试用例间内存累积
        dfs.cache_clear()
        return ans
