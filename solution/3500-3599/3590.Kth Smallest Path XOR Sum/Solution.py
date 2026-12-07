# ============================================================================
# 3590. 第 K 小的路径异或和 - 方法一：二进制字典树 + 启发式合并
#
# 【算法思路】
# 先通过一次 DFS 计算从根 0 到每个节点的路径异或和 pathXor[u]，并将所有查询按查询节点离线分组。
# 再自底向上 DFS：每个节点维护一棵存储子树内不同路径异或和的二进制字典树 BinarySumTrie，节点记录子树不同元素个数 count 以支持 O(B) 查询第 k 小。
# 合并父子节点字典树时采用启发式合并（小树并入大树）：若父节点树较小则交换指针，仅收集较小树中的元素并去重插入大树，随后回答挂在当前节点的全部查询。
#
# 【图示推演】
# 以 par = [-1, 0, 0], vals = [1, 1, 1] 为例：
# 路径异或和：pathXor[0]=1, pathXor[1]=0, pathXor[2]=0
# 子树 1 Trie: {0}, 子树 2 Trie: {0}
# 节点 0 合并子树 1、2 后去重得 Trie: {0, 1} (count=2)
# 查询 [0,1]->0, [0,2]->1, [0,3]->count<3 返回 -1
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
        # 根据 0 分支计数决定向 0 分支还是 1 分支查找第 k 小值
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

        def compute_xor(node, acc):
            path_xor[node] ^= acc
            for child in tree[node]:
                compute_xor(child, path_xor[node])

        compute_xor(0, 0)

        node_queries = defaultdict(list)
        for idx, (u, k) in enumerate(queries):
            node_queries[u].append((k, idx))

        trie_pool = {}
        result = [0] * len(queries)

        def dfs(node):
            trie_pool[node] = BinarySumTrie()
            trie_pool[node].add(path_xor[node], 1)
            for child in tree[node]:
                dfs(child)
                # 启发式合并：若当前字典树较小则与子节点字典树交换
                if trie_pool[node].count < trie_pool[child].count:
                    trie_pool[node], trie_pool[child] = (
                        trie_pool[child],
                        trie_pool[node],
                    )
                for val in trie_pool[child].collect():
                    # 收集较小子树中的元素并去重插入大树
                    if not trie_pool[node].exists(val):
                        trie_pool[node].add(val, 1)
            for k, idx in node_queries[node]:
                if trie_pool[node].count < k:
                    result[idx] = -1
                else:
                    # 在合并后的字典树中查询第 k 小的不同路径异或和
                    result[idx] = trie_pool[node].find_kth(k)

        dfs(0)
        return result
