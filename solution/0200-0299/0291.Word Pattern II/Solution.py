# ============================================================================
# 291. 单词规律 II - 方法一：DFS 回溯枚举子串与双射剪枝
#
# 【算法思路】
# 由于字符串 s 中没有空格分隔，每个模式字符对应的非空子串长度未知，需要通过回溯搜索所有可能的切分方案。
# 定义 dfs(i, j) 表示 pattern[i..] 能否与 s[j..] 匹配。在当前状态中，枚举 s[j..k) 作为 pattern[i] 的候选子串 t，并用哈希表 d 记录「字符 -> 子串」、集合 vis 记录「已被其他字符占用的子串」以维护双射：
# 1. 若 c = pattern[i] 已有映射 d[c]，仅当 d[c] == t 时才继续递归 dfs(i + 1, k)；
# 2. 若 c 尚未映射且 t 未在 vis 中出现，则临时建立绑定并递归，失败后撤销状态回溯。
# 剪枝：若剩余模式字符数 (m - i) 大于剩余字符串长度 (n - j)，由于每个字符至少匹配 1 个字符，直接返回 false。
#
# 【图示推演】
# 示例：pattern = 「abab」, s = 「redblueredblue」
# dfs(0,0): 'a' 试 「r」 -> ... 无法匹配完 -> 回溯
# dfs(0,0): 'a' 试 「red」 (d={'a':'red'}, vis={'red'})
#   dfs(1,3): 'b' 试 「blue」 (d={'a':'red','b':'blue'})
#     dfs(2,7): 'a' 命中 d['a']=='red' -> dfs(3,10): 'b' 命中 d['b']=='blue' -> dfs(4,14) 返回 true
#
# 【复杂度分析】
# - 时间复杂度：O(n^m)，最坏情况下对每个模式字符需要枚举切分点，m、n 分别为 pattern 与 s 的长度。
# - 空间复杂度：O(m + n)，递归栈深度为 O(m)，哈希表与集合保存映射子串总长不超过 O(n)。
# ============================================================================

class Solution:
    def wordPatternMatch(self, pattern: str, s: str) -> bool:
        def dfs(i, j):
            # 边界与剪枝：同步结束成功，任一先结束或剩余长度不够均失败
            if i == m and j == n:
                return True
            if i == m or j == n or n - j < m - i:
                return False
            for k in range(j, n):
                t = s[j : k + 1]
                # pattern[i] 已绑定子串且恰好等于当前切片 t，继续向后匹配
                if d.get(pattern[i]) == t:
                    if dfs(i + 1, k + 1):
                        return True
                # 建立新双射关系并递归探索，不成立则弹出 d 与 vis 恢复状态
                if pattern[i] not in d and t not in vis:
                    d[pattern[i]] = t
                    vis.add(t)
                    if dfs(i + 1, k + 1):
                        return True
                    d.pop(pattern[i])
                    vis.remove(t)
            return False

        m, n = len(pattern), len(s)
        d = {}
        vis = set()
        return dfs(0, 0)
