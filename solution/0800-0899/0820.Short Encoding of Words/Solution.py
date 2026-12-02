# ============================================================================
# 820. 单词的压缩编码 - 方法一：前缀树（建树后 DFS 统计叶子）
# 【算法思路】
# 如果一个单词是另一个单词的后缀（如「me」是「time」的后缀），那么它可以直接复用更长单词末尾的编码，无需单独占一段长度。
# 为了把后缀匹配转化为前缀匹配，我们将每个单词倒序插入字典树（Trie）。插入完成后，只有位于字典树叶子节点的单词不被其他单词所包含，需要独立编码，其贡献长度为节点深度（单词长度 + 1 个「#」）。
# 通过 DFS 遍历整棵字典树，累加所有叶子节点对应的深度值即可。
# 【图示推演】
# 示例：words = [「time」, 「me」, 「bell」]，倒序插入为 [「emit」, 「em」, 「lleb」]
#         root
#        ╱    ╲
#       e      l
#       │      │
#       m      l -> e -> b (叶子, 深度 4+1 = 5)
#       │
#       i -> t (叶子, 深度 4+1 = 5)  [「em」非叶子被忽略]
#   总编码长度 = 5 + 5 = 10
# 【复杂度分析】
# 时间复杂度：O(sum(len(w)))，构建字典树与 DFS 遍历均与所有单词的总字符数呈线性关系。
# 空间复杂度：O(sum(len(w)) * 26)，最坏情况下字典树节点数与总字符数同阶。
# ============================================================================

class Trie:
    def __init__(self) -> None:
        self.children = [None] * 26


class Solution:
    def minimumLengthEncoding(self, words: list[str]) -> int:
        root = Trie()
        for w in words:
            cur = root
            # 切片 w[::-1] 倒序插入字典树以合并公共后缀
            for c in w[::-1]:
                idx = ord(c) - ord("a")
                if cur.children[idx] == None:
                    cur.children[idx] = Trie()
                cur = cur.children[idx]
        # 通过 DFS 遍历统计所有叶子节点的编码长度
        return self.dfs(root, 1)

    def dfs(self, cur: Trie, l: int) -> int:
        isLeaf, ans = True, 0
        for i in range(26):
            if cur.children[i] != None:
                isLeaf = False
                ans += self.dfs(cur.children[i], l + 1)
        # 叶子节点贡献其单词长度加上「#」字符的总长 l
        if isLeaf:
            ans += l
        return ans
