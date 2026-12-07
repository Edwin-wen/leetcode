# ============================================================================
# 432. 全 O(1) 的数据结构 - 方法一：哈希表 + 双向循环链表桶
#
# 【题目描述】
# 请你设计一个用于存储字符串计数的数据结构，并能够返回计数最小和最大的字符串。
#
# 实现 AllOne 类：
#
# - AllOne() 初始化数据结构的对象。
#
# - inc(String key) 字符串 key 的计数增加 1 。如果数据结构中尚不存在 key ，那么插入计数为 1 的 key 。
#
# - dec(String key) 字符串 key 的计数减少 1 。如果 key 的计数在减少后为 0 ，那么需要将这个 key 从数据结构中删除。测试用例保证：在减少计数前，key 存在于数据结构中。
#
# - getMaxKey() 返回任意一个计数最大的字符串。如果没有元素存在，返回一个空字符串 "" 。
#
# - getMinKey() 返回任意一个计数最小的字符串。如果没有元素存在，返回一个空字符串 "" 。
#
# 注意：每个函数都应当满足 O(1) 平均时间复杂度。
#
# 示例：
#
# 输入
# ["AllOne", "inc", "inc", "getMaxKey", "getMinKey", "inc", "getMaxKey", "getMinKey"]
# [[], ["hello"], ["hello"], [], [], ["leet"], [], []]
# 输出
# [null, null, null, "hello", "hello", null, "hello", "leet"]
#
# 解释
# AllOne allOne = new AllOne();
# allOne.inc("hello");
# allOne.inc("hello");
# allOne.getMaxKey(); // 返回 "hello"
# allOne.getMinKey(); // 返回 "hello"
# allOne.inc("leet");
# allOne.getMaxKey(); // 返回 "hello"
# allOne.getMinKey(); // 返回 "leet"
#
# 提示：
#
# - 1 <= key.length <= 10
#
# - key 由小写英文字母组成
#
# - 测试用例保证：在每次调用 dec 时，数据结构中总存在 key
#
# - 最多调用 inc、dec、getMaxKey 和 getMinKey 方法 5 * 10^4 次
#
# 【算法思路】
# 要求 inc、dec、getMaxKey、getMinKey 均在 O(1) 平均时间内完成。
# 构建带哨兵节点 root 的双向循环链表，链表中每个节点 Node 代表一个出现次数桶（cnt 及该次数下的字符串集合 keys），并按 cnt 严格递增排成环：root.next 始终指向最小计数桶，root.prev 始终指向最大计数桶。
# 辅以哈希表 nodes 映射 key -> 所在链表桶节点。每次 inc 或 dec 只会让 key 的计数加 1 或减 1，因此只需在当前桶的相邻前驱/后继移动 key（若目标计数桶不存在则 O(1) 插入新桶，原桶空了则 O(1) 删除）。
#
# 【图示推演】
# 双向循环链表结构：
#   root(哨兵) <-> Node(cnt=1, keys={「leet」}) <-> Node(cnt=2, keys={「hello」}) <-> (回 root)
#   getMinKey(): 取 root.next.keys 中任意元素 -> 「leet」
#   getMaxKey(): 取 root.prev.keys 中任意元素 -> 「hello」
#   inc(「leet」): 「leet」从 cnt=1 桶移至相邻 cnt=2 桶；原 cnt=1 桶变空后从链表摘除。
#
# 【复杂度分析】
# 时间复杂度：所有操作（inc、dec、getMaxKey、getMinKey）均摊时间复杂度为 O(1)。
# 空间复杂度：O(k)，k 为当前存储的不同字符串数量。
# ============================================================================

class Node:
    def __init__(self, key='', cnt=0):
        self.prev = None
        self.next = None
        self.cnt = cnt
        self.keys = {key}

    def insert(self, node):
        node.prev = self
        node.next = self.next
        node.prev.next = node
        node.next.prev = node
        return node

    def remove(self):
        self.prev.next = self.next
        self.next.prev = self.prev


class AllOne:
    def __init__(self):
        self.root = Node()
        self.root.next = self.root
        self.root.prev = self.root
        self.nodes = {}

    def inc(self, key: str) -> None:
        root, nodes = self.root, self.nodes
        if key not in nodes:
            # 首次插入 key 时接入或创建计数为 1 的桶
            if root.next == root or root.next.cnt > 1:
                nodes[key] = root.insert(Node(key, 1))
            else:
                root.next.keys.add(key)
                nodes[key] = root.next
        else:
            curr = nodes[key]
            next = curr.next
            # 将 key 从 curr 桶移至计数为 curr.cnt + 1 的后继桶（必要时新建）
            if next == root or next.cnt > curr.cnt + 1:
                nodes[key] = curr.insert(Node(key, curr.cnt + 1))
            else:
                next.keys.add(key)
                nodes[key] = next
            curr.keys.discard(key)
            # 原计数桶无剩余 key 时立即从链表移除
            if not curr.keys:
                curr.remove()

    def dec(self, key: str) -> None:
        root, nodes = self.root, self.nodes
        curr = nodes[key]
        if curr.cnt == 1:
            nodes.pop(key)
        else:
            prev = curr.prev
            # dec 时若新计数仍大于 0，将 key 移至前驱 cnt - 1 桶
            if prev == root or prev.cnt < curr.cnt - 1:
                nodes[key] = prev.insert(Node(key, curr.cnt - 1))
            else:
                prev.keys.add(key)
                nodes[key] = prev
        curr.keys.discard(key)
        if not curr.keys:
            curr.remove()

    def getMaxKey(self) -> str:
        # 循环哨兵 root 的前驱与后继分别对应最大和最小计数桶
        return next(iter(self.root.prev.keys))

    def getMinKey(self) -> str:
        return next(iter(self.root.next.keys))


# Your AllOne object will be instantiated and called as such:
# obj = AllOne()
# obj.inc(key)
# obj.dec(key)
# param_3 = obj.getMaxKey()
# param_4 = obj.getMinKey()
