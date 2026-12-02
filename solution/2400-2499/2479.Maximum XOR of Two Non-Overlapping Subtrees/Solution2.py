# ============================================================================
# 2479. 两个不重叠子树的最大异或值 - 方法二：显式栈 + 0-1 前缀树
# 【算法思路】
# 当树退化为长度为 5 * 10^4 的链时，递归 DFS 可能导致栈溢出，因此将两趟遍历均改写为显式栈。
# 第一趟用显式栈做后序遍历（state=0 进入压入离开标记与子节点，state=1 离开时汇总子节点子树和 s[j]）求出所有 s[i]。
# 第二趟用显式栈实现「先查后插」：state=0 进入节点 i 时用 48 位 0-1 前缀树查询 s[i] 的最大异或值并展开子节点；state=1 离开节点 i 时再将 s[i] 插入前缀树，严格保证两棵子树不相交。
# 【图示推演】
# 第一趟显式栈 (后序算子树和):
#   (i, fa, 0) -> 压入 (i, fa, 1) 与子节点 (j, i, 0)
#   (i, fa, 1) -> s[i] = values[i] + sum(s[j])
# 第二趟显式栈 (先查后插):
#   (i, fa, 0) -> ans = max(ans, trie.search(s[i])), 压入 (i, fa, 1) 与子节点
#   (i, fa, 1) -> trie.insert(s[i]) (此时子树 i 已全部访问完毕)
# 【复杂度分析】
# 时间复杂度：O(n log M)，其中 n 为节点数，M 为最大子树和（log M <= 48）。
# 空间复杂度：O(n log M)，显式栈占 O(n)，0-1 前缀树占 O(n log M)。
# ============================================================================

class Trie:
    def __init__(self):
        self.children = [None] * 2

    def insert(self, x):
        node = self
        for i in range(47, -1, -1):
            v = (x >> i) & 1
            if node.children[v] is None:
                node.children[v] = Trie()
            node = node.children[v]

    def search(self, x):
        node = self
        res = 0
        for i in range(47, -1, -1):
            v = (x >> i) & 1
            if node is None:
                return res
            if node.children[v ^ 1]:
                res = res << 1 | 1
                node = node.children[v ^ 1]
            else:
                res <<= 1
                node = node.children[v]
        return res


class Solution:
    def maxXor(self, n: int, edges: list[list[int]], values: list[int]) -> int:
        g = defaultdict(list)
        for a, b in edges:
            g[a].append(b)
            g[b].append(a)
        s = [0] * n
        stk = [(0, -1, 0)]
        while stk:
            i, fa, state = stk.pop()
            if state == 0:
                stk.append((i, fa, 1))
                for j in reversed(g[i]):
                    if j != fa:
                        stk.append((j, i, 0))
            else:
                t = values[i]
                for j in g[i]:
                    if j != fa:
                        # 第一趟显式栈后序汇总子树和 s[i]
                        t += s[j]
                s[i] = t
        ans = 0
        tree = Trie()
        stk = [(0, -1, 0)]
        while stk:
            i, fa, state = stk.pop()
            if state == 0:
                # 第二趟进入节点时先查询最大异或值
                ans = max(ans, tree.search(s[i]))
                stk.append((i, fa, 1))
                for j in reversed(g[i]):
                    if j != fa:
                        stk.append((j, i, 0))
            else:
                # 第二趟离开节点时再插入 s[i] 保证子树不重叠
                tree.insert(s[i])
        return ans
