# ============================================================================
# 1258. 近义词句子 - 方法一：并查集 + DFS
#
# 【题目描述】
# 给你一个近义词表 synonyms 和一个句子 text ， synonyms 表中是一些近义词对 ，你可以将句子 text 中每个单词用它的近义词来替换。
#
# 请你找出所有用近义词替换后的句子，按 字典序排序 后返回。
#
# 示例 1：
#
# 输入：
# synonyms = [["happy","joy"],["sad","sorrow"],["joy","cheerful"]],
# text = "I am happy today but was sad yesterday"
# 输出：
# ["I am cheerful today but was sad yesterday",
# "I am cheerful today but was sorrow yesterday",
# "I am happy today but was sad yesterday",
# "I am happy today but was sorrow yesterday",
# "I am joy today but was sad yesterday",
# "I am joy today but was sorrow yesterday"]
#
# 提示：
#
# - 0 <= synonyms.length <= 10
#
# - synonyms[i].length == 2
#
# - synonyms[0] != synonyms[1]
#
# - 所有单词仅包含英文字母，且长度最多为 10 。
#
# - text 最多包含 10 个单词，且单词间用单个空格分隔开。
#
# 【算法思路】
# 近义关系具有传递性，因此所有近义词构成若干个等价类（连通分量）。先收集 synonyms 中出现的所有不重复单词并编号，用并查集将每一对近义词合并。
# 按并查集根节点将同义词分组到 g[root] 中，并将每个连通分量内的单词按字典序升序排序，这样后续 DFS 生成的句子天然有序。
# 将 text 按空格拆分为单词数组 sentence，使用 DFS 逐词位回溯：若当前词不在近义词表中则原样保留，否则依次枚举其所在同义词组的所有单词递归下一位置。
#
# 【图示推演】
# synonyms = [[happy,joy],[sad,sorrow],[joy,cheerful]]
# 并查集分组并排序: {cheerful, happy, joy}, {sad, sorrow}
# text = 「I am happy ... sad」 -> DFS 逐位展开 3 x 2 = 6 个按字典序排列的句子
#
# 【复杂度分析】
# 时间复杂度：O(M log M + K * L)，其中 M 为近义词总数，K 为生成句子总数，L 为句子长度。
# 空间复杂度：O(M + L)，用于并查集、分组表与回溯路径（不含返回值）。
# ============================================================================

class UnionFind:
    def __init__(self, n):
        self.p = list(range(n))
        self.size = [1] * n

    def find(self, x):
        if self.p[x] != x:
            self.p[x] = self.find(self.p[x])
        return self.p[x]

    def union(self, a, b):
        pa, pb = self.find(a), self.find(b)
        if pa != pb:
            if self.size[pa] > self.size[pb]:
                self.p[pb] = pa
                self.size[pa] += self.size[pb]
            else:
                self.p[pa] = pb
                self.size[pb] += self.size[pa]


class Solution:
    def generateSentences(self, synonyms: list[list[str]], text: str) -> list[str]:
        def dfs(i):
            if i >= len(sentence):
                ans.append(' '.join(t))
                return
            if sentence[i] not in d:
                t.append(sentence[i])
                dfs(i + 1)
                t.pop()
            else:
                root = uf.find(d[sentence[i]])
                # 枚举当前单词所在同义词组的所有词并递归回溯
                for j in g[root]:
                    t.append(words[j])
                    dfs(i + 1)
                    t.pop()

        words = list(set(chain.from_iterable(synonyms)))
        d = {w: i for i, w in enumerate(words)}
        uf = UnionFind(len(d))
        for a, b in synonyms:
            # 用并查集合并每对近义词
            uf.union(d[a], d[b])
        g = defaultdict(list)
        for i in range(len(words)):
            g[uf.find(i)].append(i)
        for k in g.keys():
            # 将每个同义词分组按字典序排序，确保生成句子天然有序
            g[k].sort(key=lambda i: words[i])
        sentence = text.split()
        ans = []
        t = []
        dfs(0)
        return ans
