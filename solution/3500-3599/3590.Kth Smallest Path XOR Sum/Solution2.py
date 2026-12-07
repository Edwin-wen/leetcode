# ============================================================================
# 3590. 第 K 小的路径异或和 - 方法二：显式栈上的启发式合并
#
# 【算法思路】
# 当树退化为长度为 50000 的链时，递归 DFS 可能导致调用栈溢出，因此将两次树遍历均改写为显式栈迭代。
# 第一次迭代用栈保存 (node, acc) 计算各节点的路径异或和 pathXor[node]。
# 第二次迭代用 (node, state) 模拟后序遍历：state=0 时初始化当前节点的二进制字典树、压入 (node, 1) 并逆序压入所有子节点；state=1 时所有子树均已处理完毕，执行小树并入大树的启发式合并并回答当前节点的所有查询。
#
# 【图示推演】
# 显式栈后序遍历状态流转：
# 弹出 (u, 0) -> 初始化 pool[u] -> 压入 (u, 1) 与所有 (child, 0)
# 待所有 child 处理完并弹出后，弹出 (u, 1)
# 执行启发式合并 pool[child] -> pool[u]，再回答 nodeQueries[u]
#
# 【复杂度分析】
# 时间复杂度 O((n log n + q) * B)，空间复杂度 O(n * B)，其中 n 为节点数，q 为查询数，B = 18 为二进制位数。
# ============================================================================

class BinarySumTrie:
    def __init__(self):
        self.count = 0
        self.children = [None, None]

    def add(self, num: int, delta: int, bit=17):
        self.count += delta
        if bit < 0:
            return
        b = (num >> bit) & 1
        if not self.children[b]:
            self.children[b] = BinarySumTrie()
        self.children[b].add(num, delta, bit - 1)

    def collect(self, prefix=0, bit=17, output=None):
        if output is None:
            output = []
        if self.count == 0:
            return output
        if bit < 0:
            output.append(prefix)
            return output
        if self.children[0]:
            self.children[0].collect(prefix, bit - 1, output)
        if self.children[1]:
            self.children[1].collect(prefix | (1 << bit), bit - 1, output)
        return output

    def exists(self, num: int, bit=17):
        if self.count == 0:
            return False
        if bit < 0:
            return True
        b = (num >> bit) & 1
        return self.children[b].exists(num, bit - 1) if self.children[b] else False

    def find_kth(self, k: int, bit=17):
        if k > self.count:
            return -1
        if bit < 0:
            return 0
        left_count = self.children[0].count if self.children[0] else 0
        if k <= left_count:
            return self.children[0].find_kth(k, bit - 1)
        elif self.children[1]:
            return (1 << bit) + self.children[1].find_kth(k - left_count, bit - 1)
        else:
            return -1


class Solution:
    def kthSmallest(
        self, par: list[int], vals: list[int], queries: list[list[int]]
    ) -> list[int]:
        n = len(par)
        tree = [[] for _ in range(n)]
        for i in range(1, n):
            tree[par[i]].append(i)

        path_xor = vals[:]
        narvetholi = path_xor
        stk = [(0, 0)]
        while stk:
            node, acc = stk.pop()
            # 显式栈前序遍历计算每个节点到根的路径异或和
            path_xor[node] ^= acc
            for child in reversed(tree[node]):
                stk.append((child, path_xor[node]))

        node_queries = defaultdict(list)
        for idx, (u, k) in enumerate(queries):
            node_queries[u].append((k, idx))

        trie_pool = {}
        result = [0] * len(queries)
        stk = [(0, 0)]
        while stk:
            node, state = stk.pop()
            if state == 0:
                trie_pool[node] = BinarySumTrie()
                trie_pool[node].add(path_xor[node], 1)
                # 压入完成态 (node, 1) 并逆序压入子节点，模拟后序遍历
                stk.append((node, 1))
                for child in reversed(tree[node]):
                    stk.append((child, 0))
                continue
            for child in tree[node]:
                # 启发式合并：交换引用确保小树并入大树
                if trie_pool[node].count < trie_pool[child].count:
                    trie_pool[node], trie_pool[child] = (
                        trie_pool[child],
                        trie_pool[node],
                    )
                for val in trie_pool[child].collect():
                    if not trie_pool[node].exists(val):
                        trie_pool[node].add(val, 1)
            for k, idx in node_queries[node]:
                if trie_pool[node].count < k:
                    result[idx] = -1
                else:
                    # 在合并后的字典树中查询第 k 小的不同路径异或和
                    result[idx] = trie_pool[node].find_kth(k)
        return result
