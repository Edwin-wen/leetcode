# ============================================================================
# 146. LRU 缓存 - 方法一：哈希表 + 双向链表
#
# 【算法思路】
# 为了同时满足 O(1) 查找和 O(1) 调整最近使用顺序，结合哈希表与双向链表：
# 1. 哈希表 cache：存储 key -> 链表节点 Node 的映射，实现 O(1) 定位；
# 2. 双向链表：按访问时间由新到旧排列，靠近头节点 head 的为最近使用，靠近尾节点 tail 的为最久未使用；
# 3. get(key)：若存在则将该节点从原位置摘除并移至链表头部，返回其值；
# 4. put(key, value)：若已存在则更新值并移至头部；若不存在则新建节点插入头部，若超出容量则淘汰尾部节点并从哈希表删除。
#
# 【图示推演】
# capacity = 2, 哨兵 head <-> tail：
# put(1,1): head <-> (1,1) <-> tail
# put(2,2): head <-> (2,2) <-> (1,1) <-> tail
# get(1):   head <-> (1,1) <-> (2,2) <-> tail   (返回 1)
# put(3,3): 插入 (3,3) 到头，超容淘汰尾前驱 (2,2) -> head <-> (3,3) <-> (1,1) <-> tail
#
# 【复杂度分析】
# 时间复杂度：O(1)，get 和 put 仅涉及哈希表操作与常数次链表指针调整。
# 空间复杂度：O(capacity)，哈希表与双向链表最多存储 capacity 个有效节点。
# ============================================================================

class Node:
    def __init__(self, key: int = 0, val: int = 0):
        self.key = key
        self.val = val
        self.prev = None
        self.next = None


class LRUCache:
    def __init__(self, capacity: int):
        self.size = 0
        self.capacity = capacity
        self.cache = {}
        self.head = Node()
        self.tail = Node()
        self.head.next = self.tail
        self.tail.prev = self.head

    def get(self, key: int) -> int:
        if key not in self.cache:
            return -1
        # 命中键时移动节点至链表头部并返回其值
        node = self.cache[key]
        self.remove_node(node)
        self.add_to_head(node)
        return node.val

    def put(self, key: int, value: int) -> None:
        if key in self.cache:
            node = self.cache[key]
            self.remove_node(node)
            node.val = value
            self.add_to_head(node)
        else:
            node = Node(key, value)
            self.cache[key] = node
            self.add_to_head(node)
            self.size += 1
            # 新增节点超出容量限制，淘汰最久未使用的 tail.prev
            if self.size > self.capacity:
                node = self.tail.prev
                self.cache.pop(node.key)
                self.remove_node(node)
                self.size -= 1

    # 原地从双向链表中解绑 node
    def remove_node(self, node):
        node.prev.next = node.next
        node.next.prev = node.prev

    # 将 node 插入虚拟头节点 head 之后
    def add_to_head(self, node):
        node.next = self.head.next
        node.prev = self.head
        self.head.next = node
        node.next.prev = node


# Your LRUCache object will be instantiated and called as such:
# obj = LRUCache(capacity)
# param_1 = obj.get(key)
# obj.put(key,value)
