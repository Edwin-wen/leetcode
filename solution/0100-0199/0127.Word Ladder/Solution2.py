# ============================================================================
# 127. 单词接龙 - 方法二：双向 BFS
#
# 【算法思路】
# 当词表规模较大时，单向 BFS 的搜索树按分支因子指数膨胀。双向 BFS 同时从起点 beginWord 和终点 endWord 向中间推进。
# 分别维护队列 q1、q2 及已访问步数哈希表 m1、m2（初值分别为 0）。每次优先选择节点数更少的队列扩展整整一层，可显著控制搜索树宽度。
# 若扩展出的合法词 t 已在对方哈希表 m2 中出现，则说明两端相遇，总边数为 step + 1 + m2[t]，总单词数目为该值再加 1。
#
# 【图示推演】
# 示例：beginWord=「hit」, endWord=「cog」
# q1=[hit](m1={hit:0}), q2=[cog](m2={cog:0})
# 扩展 q1 一层: hot 入 q1, m1[hot]=1 (len(q1)=1 <= len(q2)=1)
# 扩展 q2 一层: dog, log 入 q2, m2[dog]=1, m2[log]=1
# 再扩展较小队列 q1: dot, lot 入 q1, m1[dot]=2 -> 下一轮扩展或检查相邻时在 m2 中命中 -> 返回步数和 + 1 = 5
#
# 【复杂度分析】
# - 时间复杂度：O(N * L^2)，N 为词表长度，L 为单词长度，双向交替扩展较小前沿大幅减少实际访问节点数。
# - 空间复杂度：O(N * L)，两个队列与两个步数映射表最多存储所有词表单词。
# ============================================================================

class Solution:
    def ladderLength(self, beginWord: str, endWord: str, wordList: list[str]) -> int:
        def extend(m1, m2, q):
            for _ in range(len(q)):
                s = q.popleft()
                step = m1[s]
                s = list(s)
                for i in range(len(s)):
                    ch = s[i]
                    for j in range(26):
                        s[i] = chr(ord('a') + j)
                        t = ''.join(s)
                        # 跳过本侧已访问或不在词表中的单词
                        if t in m1 or t not in words:
                            continue
                        # 在另一侧已访问表中命中，返回两侧步数与当前一步之和
                        if t in m2:
                            return step + 1 + m2[t]
                        m1[t] = step + 1
                        q.append(t)
                    s[i] = ch
            return -1

        words = set(wordList)
        if endWord not in words:
            return 0
        q1, q2 = deque([beginWord]), deque([endWord])
        m1, m2 = {beginWord: 0}, {endWord: 0}
        while q1 and q2:
            # 每次选择较短队列扩展一层，降低搜索分支数
            t = extend(m1, m2, q1) if len(q1) <= len(q2) else extend(m2, m1, q2)
            if t != -1:
                return t + 1
        return 0
