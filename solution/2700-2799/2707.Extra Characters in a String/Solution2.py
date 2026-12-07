# ============================================================================
# 2707. 字符串中的额外字符 - 方法二：字典树 + 动态规划
#
# 【算法思路】
# 将字典中所有单词逆序插入字典树（Trie），从而避免方法一中重复构造子串的开销。
# 计算 f[i] 时，先置 f[i] = f[i - 1] + 1，再让指针 j 从 i - 1 向左扫描并沿字典树向下走；一旦失配立即提前结束，若遇到单词结尾节点则用 f[j] 更新 f[i]。
#
# 【图示推演】
# 逆序 Trie 存入 「teel」(leet) 与 「edoc」(code)：
#   i=4 (s[0..4)=「leet」): j=3(t)->2(e)->1(e)->0(l, isEnd=true)
#     命中单词，更新 f[4] = min(f[4], f[0]) = 0
#   i=5 (s[4]=「s」): 根节点无「s」子节点，直接 break，f[5] = 1
#
# 【复杂度分析】
# 时间复杂度：O(n^2 + L)，消除了子串切片拷贝。
# 空间复杂度：O(n + L * 26)，字典树节点与 DP 数组空间。
# ============================================================================

class Node:
    __slots__ = ['children', 'is_end']

    def __init__(self):
        self.children: list[Node | None] = [None] * 26
        self.is_end = False


class Solution:
    def minExtraChar(self, s: str, dictionary: list[str]) -> int:
        root = Node()
        for w in dictionary:
            node = root
            # 将字典中的单词逆序插入字典树
            for c in w[::-1]:
                i = ord(c) - ord('a')
                if node.children[i] is None:
                    node.children[i] = Node()
                node = node.children[i]
            node.is_end = True

        n = len(s)
        f = [0] * (n + 1)
        for i in range(1, n + 1):
            f[i] = f[i - 1] + 1
            node = root
            for j in range(i - 1, -1, -1):
                # 从 i-1 向左沿字典树匹配后缀
                node = node.children[ord(s[j]) - ord('a')]
                if node is None:
                    break
                # 匹配到完整单词时尝试更新 f[i]
                if node.is_end and f[j] < f[i]:
                    f[i] = f[j]
        return f[n]
