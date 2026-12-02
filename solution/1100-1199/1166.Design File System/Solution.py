# ============================================================================
# 1166. 设计文件系统 - 方法一：前缀树
# 【算法思路】
# 将文件路径按 「/」 切分为若干段，使用前缀树（Trie）存储层级目录结构，每个节点用哈希表 children 映射子目录名到子节点，并保存当前路径对应的值 v。
# createPath 时沿父路径逐段下行，若任一父段不存在或末段已存在则返回 false，否则新建节点并存值；get 时沿路径逐段查找，任一段缺失即返回 -1。
# 【图示推演】
# 依次执行 createPath(「/leet」, 1), createPath(「/leet/code」, 2), get(「/leet/code」)：
#   root(-1) --「leet」--> node(1) --「code」--> node(2)
#   createPath(「/c/d」, 1): 父段 「c」 不存在 -> 返回 false
#   get(「/leet/code」): 沿 「leet」->「code」 到达节点 -> 返回 2。
# 【复杂度分析】
# 时间复杂度：单次 createPath/get 为 O(|path|)；空间复杂度：O(Σ|path|)，为所有已创建路径的总长度。
# ============================================================================

class Trie:
    def __init__(self, v: int = -1):
        self.children = {}
        self.v = v

    def insert(self, w: str, v: int) -> bool:
        node = self
        ps = w.split("/")
        for p in ps[1:-1]:
            # 校验所有父目录段是否已存在
            if p not in node.children:
                return False
            node = node.children[p]
        # 若目标路径已存在则创建失败
        if ps[-1] in node.children:
            return False
        node.children[ps[-1]] = Trie(v)
        return True

    def search(self, w: str) -> int:
        node = self
        for p in w.split("/")[1:]:
            # 逐段下行查找，任一段缺失返回 -1
            if p not in node.children:
                return -1
            node = node.children[p]
        return node.v


class FileSystem:
    def __init__(self):
        self.trie = Trie()

    def createPath(self, path: str, value: int) -> bool:
        return self.trie.insert(path, value)

    def get(self, path: str) -> int:
        return self.trie.search(path)


# Your FileSystem object will be instantiated and called as such:
# obj = FileSystem()
# param_1 = obj.createPath(path,value)
# param_2 = obj.get(path)
