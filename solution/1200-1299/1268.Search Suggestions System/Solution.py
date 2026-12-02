# ============================================================================
# 1268. 搜索推荐系统 - 方法一：排序 + 前缀树
#
# 【算法思路】
# 先将 products 按字典序升序排序，再依次将每个产品名及其下标 i 插入前缀树（Trie）。
# 前缀树每个节点维护一个最多存 3 个下标的列表 v：由于产品已按字典序排序，插入过程中途经的每个前缀节点只需在 v.size() < 3 时追加当前下标 i，即可保证 v 中恰好保存该前缀下字典序最小的至多 3 个产品。
# 查询时沿 searchWord 逐字符在前缀树中向下走，收集每个前缀节点保存的下标列表并映射回商品名；若中途失配则后续前缀均为空列表。
#
# 【图示推演】
# 排序后: 0:mobile, 1:moneypot, 2:monitor, 3:mouse, 4:mousepad
# 插入 Trie: 节点 「m」->[0,1,2], 「mo」->[0,1,2], 「mou」->[3,4], 「mous」->[3,4], 「mouse」->[3,4]
# 沿 searchWord = 「mouse」 走树，依次映射各节点下标即得推荐列表
#
# 【复杂度分析】
# 时间复杂度：O(L log n + m)，其中 L 为 products 总字符数，n 为产品数，m 为 searchWord 长度。
# 空间复杂度：O(L)，用于存储前缀树节点。
# ============================================================================

class Trie:
    def __init__(self):
        self.children: list[Union[Trie, None]] = [None] * 26
        self.v: list[int] = []

    def insert(self, w, i):
        node = self
        for c in w:
            idx = ord(c) - ord('a')
            if node.children[idx] is None:
                node.children[idx] = Trie()
            node = node.children[idx]
            # 已按字典序插入，每个节点最多保留 3 个最小下标
            if len(node.v) < 3:
                node.v.append(i)

    def search(self, w):
        node = self
        ans = [[] for _ in range(len(w))]
        for i, c in enumerate(w):
            idx = ord(c) - ord('a')
            # 前缀失配时提前结束，其余前缀返回空列表
            if node.children[idx] is None:
                break
            node = node.children[idx]
            ans[i] = node.v
        return ans


class Solution:
    def suggestedProducts(
        self, products: list[str], searchWord: str
    ) -> list[list[str]]:
        # 先对 products 排序再逐个插入前缀树
        products.sort()
        trie = Trie()
        for i, w in enumerate(products):
            trie.insert(w, i)
        return [[products[i] for i in v] for v in trie.search(searchWord)]
