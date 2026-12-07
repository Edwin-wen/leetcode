# ============================================================================
# 3045. 统计前后缀下标对 II - 方法一：字典树
#
# 【算法思路】
# 本题与 3042 题题意相同，但数据范围扩大到 n <= 10^5，必须使用线性时间复杂度的字典树。
# 字符串 s 同时是 t 的前缀和后缀，等价于对所有 0 <= i < |s|，字符对 (s[i], s[|s|-1-i])
# 与 (t[i], t[|t|-1-i]) 完全一致。
# 按输入顺序将每个字符串的前后字符对序列插入字典树：遍历路径时将途经结点的 cnt 累加到 64 位答案 ans 中，
# 最后将末尾结点的 cnt 加一，从而恰好只统计满足 i < j 的下标对。
#
# 【图示推演】
# 以 words = [「a」, 「aba」, 「ababa」] 为例：
#   「a」    -> 边 ('a','a') -> 累加 0，末尾 cnt = 1
#   「aba」  -> 边 ('a','a')[+1] -> ('b','b') -> ('a','a')，末尾 cnt = 1
#   「ababa」-> 边 ('a','a')[+1] -> ('b','b') -> ('a','a')[+1] -> ...，末尾 cnt = 1
# 累计答案 3。
#
# 【复杂度分析】
# 时间复杂度：O(L)，其中 L 为所有字符串的总长度。
# 空间复杂度：O(L)，字典树最多包含 O(L) 个结点。
# ============================================================================

class Node:
    __slots__ = ["children", "cnt"]

    def __init__(self):
        self.children = {}
        self.cnt = 0


class Solution:
    def countPrefixSuffixPairs(self, words: list[str]) -> int:
        ans = 0
        trie = Node()
        for s in words:
            node = trie
            # 同时遍历字符串前缀字符与后缀字符组成字符对 p
            for p in zip(s, reversed(s)):
                if p not in node.children:
                    node.children[p] = Node()
                node = node.children[p]
                # 累加路径上已有结点的计数，对应满足 i < j 的前后缀对
                ans += node.cnt
            # 当前字符串插入完毕，末尾结点计数加一
            node.cnt += 1
        return ans
