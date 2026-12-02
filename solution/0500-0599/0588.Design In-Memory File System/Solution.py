# ============================================================================
# 588. 设计内存文件系统 - 方法一：前缀树（目录树）
#
# 【算法思路】
# 以目录路径的每一级名称作为边权构建前缀树（Trie）：每个节点记录子节点映射 children、是否为文件 isFile、文件名及文本内容。
# mkdir 与 addContentToFile 沿路径分割的分量向下创建或定位节点；ls 与 readContentFromFile 沿路径检索节点并按要求返回文件名或排序后的子目录/文件列表。
#
# 【图示推演】
#   root('/') -> 「a」 -> 「b」 -> 「c」 -> 「d」(isFile=true, content=「hello」)
#   ls(「/」)               -> [「a」]
#   ls(「/a/b/c/d」)       -> [「d」] (文件只返回自身名)
#   readContentFromFile    -> 「hello」
#
# 【复杂度分析】
# 单次 mkdir/add/read 时间复杂度 O(L)，ls 时间复杂度 O(L + K log K)，空间复杂度 O(总路径字符与文件内容长度)，L 为路径长度，K 为目录下子项数。
#
# 【语言实现说明】
# 文件节点的 content 采用 list[str] 分段追加，读取时 ''.join() 合并，避免频繁字符串拼接开销。
# ============================================================================

class Trie:
    def __init__(self):
        self.name = None
        self.isFile = False
        self.content = []
        self.children = {}

    def insert(self, path, isFile):
        node = self
        ps = path.split('/')
        # 沿路径各级名称向下走，不存在的子目录即时创建
        for p in ps[1:]:
            if p not in node.children:
                node.children[p] = Trie()
            node = node.children[p]
        node.isFile = isFile
        if isFile:
            node.name = ps[-1]
        return node

    def search(self, path):
        node = self
        if path == '/':
            return node
        ps = path.split('/')
        # 逐级检索路径节点，未命中时返回 None
        for p in ps[1:]:
            if p not in node.children:
                return None
            node = node.children[p]
        return node


class FileSystem:
    def __init__(self):
        self.root = Trie()

    def ls(self, path: str) -> list[str]:
        node = self.root.search(path)
        if node is None:
            return []
        # 文件返回单元素文件名列表，目录返回排序后的子项列表
        if node.isFile:
            return [node.name]
        return sorted(node.children.keys())

    def mkdir(self, path: str) -> None:
        self.root.insert(path, False)

    def addContentToFile(self, filePath: str, content: str) -> None:
        node = self.root.insert(filePath, True)
        node.content.append(content)

    def readContentFromFile(self, filePath: str) -> str:
        node = self.root.search(filePath)
        return ''.join(node.content)


# Your FileSystem object will be instantiated and called as such:
# obj = FileSystem()
# param_1 = obj.ls(path)
# obj.mkdir(path)
# obj.addContentToFile(filePath,content)
# param_4 = obj.readContentFromFile(filePath)
