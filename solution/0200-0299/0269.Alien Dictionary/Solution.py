# ============================================================================
# 269. 火星词典 - 方法一：邻接矩阵建图 + BFS 拓扑排序
#
# 【题目描述】
# 现有一种使用英语字母的火星语言，这门语言的字母顺序对你来说是未知的。
#
# 给你一个来自这种外星语言字典的字符串列表 words ，words 中的字符串已经 按这门新语言的字典序进行了排序 。
#
# 如果这种说法是错误的，并且给出的 words 不能对应任何字母的顺序，则返回 "" 。
#
# 否则，返回一个按新语言规则的 字典递增顺序 排序的独特字符串。如果有多个解决方案，则返回其中 任意一个 。
#
# 示例 1：
#
# 输入：words = ["wrt","wrf","er","ett","rftt"]
# 输出："wertf"
#
# 示例 2：
#
# 输入：words = ["z","x"]
# 输出："zx"
#
# 示例 3：
#
# 输入：words = ["z","x","z"]
# 输出：""
# 解释：不存在合法字母顺序，因此返回 "" 。
#
# 提示：
#
# - 1 <= words.length <= 100
#
# - 1 <= words[i].length <= 100
#
# - words[i] 仅由小写英文字母组成
#
# 【算法思路】
# 外星词典中的单词已按字典序排好，比较每对相邻单词 words[i] 和 words[i+1] 找到第一个不同字符 c1 != c2，即可确立有向边 c1 -> c2（表示 c1 排在 c2 之前）。
# 建图过程中需检测两类明显矛盾：1）words[i+1] 是 words[i] 的真前缀（长词排在短词前非法）；2）存在双向冲突边 g[c2][c1] == true。同时记录所有出现过的字符集合 s 与字符总数 cnt。
# 最后计算各出现字符的入度，将入度为 0 的字符入队做 Kahn 拓扑排序（BFS）；若输出长度小于 cnt 说明有环，返回空串，否则返回拓扑序。
#
# 【图示推演】
# 以 words = [「wrt」, 「wrf」, 「er」, 「ett」, 「rftt」] 为例（出现字母集合 {w,r,t,f,e}，cnt=5）：
#   相邻比较得有向边：
#     「wrt」 vs 「wrf」 -> t -> f
#     「wrf」 vs 「er」  -> w -> e
#     「er」  vs 「ett」 -> r -> t
#     「ett」 vs 「rftt」-> e -> r
#   入度：w:0, e:1, r:1, t:1, f:1
#   BFS 拓扑排序出队顺序：w -> e -> r -> t -> f => 输出 「wertf」
#
# 【复杂度分析】
# 时间复杂度：O(L + |Σ|^2)，其中 L 为所有单词总长度，|Σ| = 26 为字符集大小。
# 空间复杂度：O(|Σ|^2)，邻接矩阵 g 与入度数组均为常数级 26x26 / 26 空间。
# ============================================================================

class Solution:
    def alienOrder(self, words: list[str]) -> str:
        g = [[False] * 26 for _ in range(26)]
        s = [False] * 26
        cnt = 0
        n = len(words)
        for i in range(n - 1):
            for c in words[i]:
                if cnt == 26:
                    break
                o = ord(c) - ord('a')
                # 记录出现过的字符及总字符数 cnt
                if not s[o]:
                    cnt += 1
                    s[o] = True
            m = len(words[i])
            for j in range(m):
                # 前词包含后词作为前缀，不符合字典序
                if j >= len(words[i + 1]):
                    return ''
                c1, c2 = words[i][j], words[i + 1][j]
                if c1 == c2:
                    continue
                o1, o2 = ord(c1) - ord('a'), ord(c2) - ord('a')
                # 发现反向边冲突返回空串，否则记录第一处差异字符的偏序边
                if g[o2][o1]:
                    return ''
                g[o1][o2] = True
                break
        for c in words[n - 1]:
            if cnt == 26:
                break
            o = ord(c) - ord('a')
            if not s[o]:
                cnt += 1
                s[o] = True

        indegree = [0] * 26
        for i in range(26):
            for j in range(26):
                if i != j and s[i] and s[j] and g[i][j]:
                    indegree[j] += 1
        q = deque()
        ans = []
        # 初始化入度为 0 的队列并运行 BFS 拓扑排序
        for i in range(26):
            if s[i] and indegree[i] == 0:
                q.append(i)
        while q:
            t = q.popleft()
            ans.append(chr(t + ord('a')))
            for i in range(26):
                if s[i] and i != t and g[t][i]:
                    indegree[i] -= 1
                    if indegree[i] == 0:
                        q.append(i)
        # 若存在环导致部分字母未能出队则返回空串
        return '' if len(ans) < cnt else ''.join(ans)
