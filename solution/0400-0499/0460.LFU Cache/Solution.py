# ============================================================================
# 460. LFU 缓存 - 方法一：双哈希表 + 双向链表
#
# 【题目描述】
# 请你为 最不经常使用（LFU）缓存算法设计并实现数据结构。
#
# 实现 LFUCache 类：
#
# - LFUCache(int capacity) - 用数据结构的容量 capacity 初始化对象
#
# - int get(int key) - 如果键 key 存在于缓存中，则获取键的值，否则返回 -1 。
#
# - void put(int key, int value) - 如果键 key 已存在，则变更其值；如果键不存在，请插入键值对。当缓存达到其容量 capacity 时，则应该在插入新项之前，移除最不经常使用的项。在此问题中，当存在平局（即两个或更多个键具有相同使用频率）时，应该去除 最久未使用 的键。
#
# 为了确定最不常使用的键，可以为缓存中的每个键维护一个 使用计数器 。使用计数最小的键是最久未使用的键。
#
# 当一个键首次插入到缓存中时，它的使用计数器被设置为 1 (由于 put 操作)。对缓存中的键执行 get 或 put 操作，使用计数器的值将会递增。
#
# 函数 get 和 put 必须以 O(1) 的平均时间复杂度运行。
#
# 示例：
#
# 输入：
# ["LFUCache", "put", "put", "get", "put", "get", "get", "put", "get", "get", "get"]
# [[2], [1, 1], [2, 2], [1], [3, 3], [2], [3], [4, 4], [1], [3], [4]]
# 输出：
# [null, null, null, 1, null, -1, 3, null, -1, 3, 4]
#
# 解释：
# // cnt(x) = 键 x 的使用计数
# // cache=[] 将显示最后一次使用的顺序（最左边的元素是最近的）
# LFUCache lfu = new LFUCache(2);
# lfu.put(1, 1); // cache=[1,_], cnt(1)=1
# lfu.put(2, 2); // cache=[2,1], cnt(2)=1, cnt(1)=1
# lfu.get(1); // 返回 1
# // cache=[1,2], cnt(2)=1, cnt(1)=2
# lfu.put(3, 3); // 去除键 2 ，因为 cnt(2)=1 ，使用计数最小
# // cache=[3,1], cnt(3)=1, cnt(1)=2
# lfu.get(2); // 返回 -1（未找到）
# lfu.get(3); // 返回 3
# // cache=[3,1], cnt(3)=2, cnt(1)=2
# lfu.put(4, 4); // 去除键 1 ，1 和 3 的 cnt 相同，但 1 最久未使用
# // cache=[4,3], cnt(4)=1, cnt(3)=2
# lfu.get(1); // 返回 -1（未找到）
# lfu.get(3); // 返回 3
# // cache=[3,4], cnt(4)=1, cnt(3)=3
# lfu.get(4); // 返回 4
# // cache=[3,4], cnt(4)=2, cnt(3)=3
#
# 提示：
#
# - 1 <= capacity <= 10^4
#
# - 0 <= key <= 10^5
#
# - 0 <= value <= 10^9
#
# - 最多调用 2 * 10^5 次 get 和 put 方法
#
# 【算法思路】
# 为实现 O(1) 的 get 与 put，需要同时追踪每个键的「访问频率」以及「同频率下的最近使用顺序」：
# 1) 键哈希表 map：保存 key 到节点 Node 的映射，支持 O(1) 定位节点；
# 2) 频率哈希表 freqMap：保存频率 freq 到双向链表的映射，同一频率的节点按最近使用时间排列（新用节点插在链表头，最久未用节点在链表尾）；
# 3) 最小频率变量 minFreq：随时记录当前缓存中的最低频率。当缓存满需淘汰时，直接从 freqMap[minFreq] 链表尾部移除节点；每次访问或更新节点时将其从原频率链表摘除并移入 freq + 1 链表头部，若原链表变空且原频率恰好等于 minFreq，则递增 minFreq；插入全新键时将 minFreq 重置为 1。
#
# 【图示推演】
# 以 capacity = 2 为例：
# put(1,1): minFreq=1, freqMap[1]: [1(v=1)]
# put(2,2): minFreq=1, freqMap[1]: [2(v=2) <-> 1(v=1)]
# get(1)  : 1 移至 freq=2, minFreq 仍为 1, freqMap[1]: [2], freqMap[2]: [1]
# put(3,3): 容量满，淘汰 minFreq=1 链尾的键 2；插入 3 到 freqMap[1]，minFreq=1。
#
# 【复杂度分析】
# 时间复杂度：O(1)，get 和 put 仅涉及哈希表查询及双向链表头尾/指定节点的常数时间指针修改。
# 空间复杂度：O(capacity)，哈希表与双向链表中最多同时保存 capacity 个节点。
# ============================================================================

class Node:
    def __init__(self, key: int, value: int) -> None:
        self.key = key
        self.value = value
        self.freq = 1
        self.prev = None
        self.next = None


class DoublyLinkedList:
    def __init__(self) -> None:
        self.head = Node(-1, -1)
        self.tail = Node(-1, -1)
        self.head.next = self.tail
        self.tail.prev = self.head

    def add_first(self, node: Node) -> None:
        node.prev = self.head
        node.next = self.head.next
        self.head.next.prev = node
        self.head.next = node

    def remove(self, node: Node) -> Node:
        node.next.prev = node.prev
        node.prev.next = node.next
        node.next, node.prev = None, None
        return node

    def remove_last(self) -> Node:
        return self.remove(self.tail.prev)

    def is_empty(self) -> bool:
        return self.head.next == self.tail


class LFUCache:
    def __init__(self, capacity: int):
        self.capacity = capacity
        self.min_freq = 0
        self.map = defaultdict(Node)
        self.freq_map = defaultdict(DoublyLinkedList)

    def get(self, key: int) -> int:
        if self.capacity == 0 or key not in self.map:
            return -1
        # 命中键时取出节点，调用 incr_freq 更新频率及链表位置
        node = self.map[key]
        self.incr_freq(node)
        return node.value

    def put(self, key: int, value: int) -> None:
        if self.capacity == 0:
            return
        if key in self.map:
            node = self.map[key]
            node.value = value
            self.incr_freq(node)
            return
        # 缓存满时淘汰 min_freq 对应双向链表尾部节点，并从主映射删除
        if len(self.map) == self.capacity:
            ls = self.freq_map[self.min_freq]
            node = ls.remove_last()
            self.map.pop(node.key)
        node = Node(key, value)
        self.add_node(node)
        self.map[key] = node
        self.min_freq = 1

    def incr_freq(self, node: Node) -> None:
        freq = node.freq
        ls = self.freq_map[freq]
        ls.remove(node)
        # 原频率链表为空时弹出该频率键，若等于 min_freq 则递增 min_freq
        if ls.is_empty():
            self.freq_map.pop(freq)
            if freq == self.min_freq:
                self.min_freq += 1
        node.freq += 1
        self.add_node(node)

    def add_node(self, node: Node) -> None:
        freq = node.freq
        ls = self.freq_map[freq]
        ls.add_first(node)
        self.freq_map[freq] = ls


# Your LFUCache object will be instantiated and called as such:
# obj = LFUCache(capacity)
# param_1 = obj.get(key)
# obj.put(key,value)
