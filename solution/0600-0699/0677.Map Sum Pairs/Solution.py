# ============================================================================
# 677. 键值映射 - 方法一：哈希表记录旧值 + 前缀树维护子树和
#
# 【算法思路】
# 使用哈希表 d 记录每个已插入键 key 当前对应的最新值，使用前缀树 Trie 的每个节点维护字段 val，表示「所有经过该节点的键的值的总和」。
# 1) insert(key, val)：因为重复插入相同 key 时需要覆盖旧值而非累加，先从哈希表查出旧值 old（不存在则为 0），计算增量 x = val - old，更新 d[key] = val，再沿 key 在前缀树中的路径把每个经过节点的 val 都加上增量 x；
# 2) sum(prefix)：从前缀树根出发沿 prefix 逐字符向下走，若中途路径断开则说明没有任何键以此为前缀，返回 0；走到 prefix 末尾节点后，直接返回该节点的 val 即可。
#
# 【图示推演】
# 示例：insert(「apple」, 3) -> 路径 a->p->p->l->e 各节点 val += 3，d[「apple」] = 3
# sum(「ap」) -> 走到 a->p，返回 val = 3
# insert(「app」, 2) -> x = 2 - 0 = 2，路径 a->p->p 各节点 val += 2 (a,p,p 变为 5)
# sum(「ap」) -> 走到 a->p，返回 val = 5
#
# 【复杂度分析】
# - 时间复杂度：insert 操作 O(K)，sum 操作 O(P)，其中 K 和 P 分别为插入键与查询前缀的长度。
# - 空间复杂度：O(N * K * |Σ|)，其中 N 为插入的键数量，|Σ| = 26 为字符集大小。
# ============================================================================

class Trie:
    def __init__(self):
        self.children: list[Trie | None] = [None] * 26
        self.val: int = 0

    def insert(self, w: str, x: int):
        node = self
        for c in w:
            idx = ord(c) - ord('a')
            if node.children[idx] is None:
                node.children[idx] = Trie()
            node = node.children[idx]
            # 沿键的路径为所有前缀节点加上差值增量 x
            node.val += x

    def search(self, w: str) -> int:
        node = self
        for c in w:
            idx = ord(c) - ord('a')
            if node.children[idx] is None:
                return 0
            node = node.children[idx]
        # 沿着前缀走到底，返回该节点记录的子树值总和
        return node.val


class MapSum:
    def __init__(self):
        self.d = defaultdict(int)
        self.tree = Trie()

    def insert(self, key: str, val: int) -> None:
        # 计算增量 x = val - 旧值，再覆盖字典并更新前缀树
        x = val - self.d[key]
        self.d[key] = val
        self.tree.insert(key, x)

    def sum(self, prefix: str) -> int:
        return self.tree.search(prefix)


# Your MapSum object will be instantiated and called as such:
# obj = MapSum()
# obj.insert(key,val)
# param_2 = obj.sum(prefix)
