# ============================================================================
# 127. 单词接龙 - 方法一：BFS
#
# 【算法思路】
# 将每个单词看作无向无权图中的节点，若两个单词仅有一个字母不同则连边，问题转化为求 beginWord 到 endWord 的最短路径节点数。
# 使用队列按层进行广度优先搜索（BFS），初始 ans = 1（包含 beginWord 本身）；每进入新的一层扩展时 ans 加 1。
# 对当前队头单词依次尝试替换每一位为 'a'~'z'：若命中词表且等于 endWord 则立即返回 ans；否则入队并从词表中删除，防止后续重复访问导致环路或冗余搜索。
#
# 【图示推演】
# 示例：beginWord=「hit」, endWord=「cog」, wordList=[hot,dot,dog,lot,log,cog]
# 层 1 (ans=1): [hit]
# 层 2 (ans=2): [hot]  (hit 改第 2 位)
# 层 3 (ans=3): [dot, lot]
# 层 4 (ans=4): [dog, log]
# 层 5 (ans=5): 命中 cog == endWord -> 立即返回 5
#
# 【复杂度分析】
# - 时间复杂度：O(N * L^2)，其中 N 为 wordList 长度，L 为单词长度；每个单词最多入队一次，枚举 L 个位置 * 26 个字母并构造长度为 L 的新串。
# - 空间复杂度：O(N * L)，哈希集合与 BFS 队列需存储最多 N 个长度为 L 的单词。
# ============================================================================

class Solution:
    def ladderLength(self, beginWord: str, endWord: str, wordList: list[str]) -> int:
        # 用集合存储未访问单词，确保后续 O(1) 查询与删除
        words = set(wordList)
        q = deque([beginWord])
        ans = 1
        while q:
            # 每向下一层推进，转换序列长度 ans 加 1
            ans += 1
            for _ in range(len(q)):
                s = q.popleft()
                s = list(s)
                for i in range(len(s)):
                    ch = s[i]
                    for j in range(26):
                        s[i] = chr(ord('a') + j)
                        t = ''.join(s)
                        if t not in words:
                            continue
                        # 一旦变换出 endWord 立即返回当前最短长度
                        if t == endWord:
                            return ans
                        # 新词入队并立刻从集合移除，避免同层或跨层重复搜索
                        q.append(t)
                        words.remove(t)
                    s[i] = ch
        return 0
