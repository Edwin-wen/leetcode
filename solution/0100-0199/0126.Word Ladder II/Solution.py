# ============================================================================
# 126. 单词接龙 II - 方法一：BFS 建前驱图 + DFS 回溯
#
# 【题目描述】
# 按字典 wordList 完成从单词 beginWord 到单词 endWord 转化，一个表示此过程的 转换序列 是形式上像 beginWord -> s_1 -> s_2 -> ... -> s_k 这样的单词序列，并满足：
#
# - 每对相邻的单词之间仅有单个字母不同。
#
# - 转换过程中的每个单词 s_i（1 <= i <= k）必须是字典 wordList 中的单词。注意，beginWord 不必是字典 wordList 中的单词。
#
# - s_k == endWord
#
# 给你两个单词 beginWord 和 endWord ，以及一个字典 wordList 。请你找出并返回所有从 beginWord 到 endWord 的 最短转换序列 ，如果不存在这样的转换序列，返回一个空列表。每个序列都应该以单词列表 [beginWord, s_1, s_2, ..., s_k] 的形式返回。
#
# 示例 1：
#
# 输入：beginWord = "hit", endWord = "cog", wordList = ["hot","dot","dog","lot","log","cog"]
# 输出：[["hit","hot","dot","dog","cog"],["hit","hot","lot","log","cog"]]
# 解释：存在 2 种最短的转换序列：
# "hit" -> "hot" -> "dot" -> "dog" -> "cog"
# "hit" -> "hot" -> "lot" -> "log" -> "cog"
#
# 示例 2：
#
# 输入：beginWord = "hit", endWord = "cog", wordList = ["hot","dot","dog","lot","log"]
# 输出：[]
# 解释：endWord "cog" 不在字典 wordList 中，所以不存在符合要求的转换序列。
#
# 提示：
#
# - 1 <= beginWord.length <= 5
#
# - endWord.length == beginWord.length
#
# - 1 <= wordList.length <= 500
#
# - wordList[i].length == beginWord.length
#
# - beginWord、endWord 和 wordList[i] 由小写英文字母组成
#
# - beginWord != endWord
#
# - wordList 中的所有单词 互不相同
#
# 【算法思路】
# 题目要求输出所有从 beginWord 到 endWord 的最短转换序列，且同层可能存在多个父词通往同一个子词。
# 先使用单向按层 BFS：维护 dist 记录每个词首次到达的最短步数，prev 记录构成最短路径的所有前驱词集合。扩展词 t 时，若 t 尚未访问则从可用词集 words 中移除并入队；若 t 已在当前同一层 step 访问过（dist[t] == step），则仅将当前父词 p 补充进 prev[t]，既不漏掉多条最短路径也不重复入队。
# 当某层首次触达 endWord 后终止 BFS，再从 endWord 沿着 prev 逆向 DFS 回溯至 beginWord 还原出所有最短序列。
#
# 【图示推演】
# 示例：beginWord=「hit」, endWord=「cog」, wordList=[hot,dot,dog,lot,log,cog]
# BFS 按层建立前驱图 prev（步数 dist）：
# step=0: hit
# step=1: hot  <- prev={hit}
# step=2: dot  <- {hot},  lot <- {hot}
# step=3: dog  <- {dot},  log <- {lot}
# step=4: cog  <- {dog, log} (首次命中 endWord, found=true)
# 从 cog 沿 prev 逆向 DFS 回溯得出 [hit,hot,dot,dog,cog] 与 [hit,hot,lot,log,cog]
#
# 【复杂度分析】
# - 时间复杂度：O(N * L * 26 + K * N)，N 为字典大小，L 为单词长度，K 为最短路径条数；BFS 枚举每位替换 26 字母建图，DFS 输出全部 K 条路径。
# - 空间复杂度：O(N * L + N * P)，用于存储词集、距离表与前驱邻接表及回溯栈。
# ============================================================================

class Solution:
    def findLadders(
        self, beginWord: str, endWord: str, wordList: list[str]
    ) -> list[list[str]]:
        # 沿着 prev 从终点逆向深搜至起点，反转 path 即为正序转换序列
        def dfs(path, cur):
            if cur == beginWord:
                ans.append(path[::-1])
                return
            for precursor in prev[cur]:
                path.append(precursor)
                dfs(path, precursor)
                path.pop()

        ans = []
        words = set(wordList)
        if endWord not in words:
            return ans
        words.discard(beginWord)
        # dist 记录每个词的最短步数，prev 记录所有同层最短前驱
        dist = {beginWord: 0}
        prev = defaultdict(set)
        q = deque([beginWord])
        found = False
        step = 0
        while q and not found:
            step += 1
            for i in range(len(q), 0, -1):
                p = q.popleft()
                s = list(p)
                for i in range(len(s)):
                    ch = s[i]
                    for j in range(26):
                        s[i] = chr(ord('a') + j)
                        t = ''.join(s)
                        # 若 t 在当前同一层已被访问过，补充前驱 p 以不遗漏多条最短路径
                        if dist.get(t, 0) == step:
                            prev[t].add(p)
                        if t not in words:
                            continue
                        # 首次访问词表中的 t：记录前驱并移除出 words，再入队等待下一层扩展
                        prev[t].add(p)
                        words.discard(t)
                        q.append(t)
                        dist[t] = step
                        if endWord == t:
                            found = True
                    s[i] = ch
        if found:
            path = [endWord]
            dfs(path, endWord)
        return ans
