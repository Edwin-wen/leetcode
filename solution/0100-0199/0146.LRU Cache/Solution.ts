// ============================================================================
// 146. LRU 缓存 - 方法一：哈希表 + 双向链表
//
// 【题目描述】
// 请你设计并实现一个满足 LRU (最近最少使用) 缓存 约束的数据结构。
//
// 实现 LRUCache 类：
//
// - LRUCache(int capacity) 以 正整数 作为容量 capacity 初始化 LRU 缓存
//
// - int get(int key) 如果关键字 key 存在于缓存中，则返回关键字的值，否则返回 -1 。
//
// - void put(int key, int value) 如果关键字 key 已经存在，则变更其数据值 value ；如果不存在，则向缓存中插入该组 key-value 。如果插入操作导致关键字数量超过 capacity ，则应该 逐出 最久未使用的关键字。
//
// 函数 get 和 put 必须以 O(1) 的平均时间复杂度运行。
//
// 示例：
//
// 输入
// ["LRUCache", "put", "put", "get", "put", "get", "put", "get", "get", "get"]
// [[2], [1, 1], [2, 2], [1], [3, 3], [2], [4, 4], [1], [3], [4]]
// 输出
// [null, null, null, 1, null, -1, null, -1, 3, 4]
//
// 解释
// LRUCache lRUCache = new LRUCache(2);
// lRUCache.put(1, 1); // 缓存是 {1=1}
// lRUCache.put(2, 2); // 缓存是 {1=1, 2=2}
// lRUCache.get(1); // 返回 1
// lRUCache.put(3, 3); // 该操作会使得关键字 2 作废，缓存是 {1=1, 3=3}
// lRUCache.get(2); // 返回 -1 (未找到)
// lRUCache.put(4, 4); // 该操作会使得关键字 1 作废，缓存是 {4=4, 3=3}
// lRUCache.get(1); // 返回 -1 (未找到)
// lRUCache.get(3); // 返回 3
// lRUCache.get(4); // 返回 4
//
// 提示：
//
// - 1 <= capacity <= 3000
//
// - 0 <= key <= 10000
//
// - 0 <= value <= 10^5
//
// - 最多调用 2 * 10^5 次 get 和 put
//
// 【算法思路】
// 为了同时满足 O(1) 查找和 O(1) 调整最近使用顺序，结合哈希表与双向链表：
// 1. 哈希表 cache：存储 key -> 链表节点 Node 的映射，实现 O(1) 定位；
// 2. 双向链表：按访问时间由新到旧排列，靠近头节点 head 的为最近使用，靠近尾节点 tail 的为最久未使用；
// 3. get(key)：若存在则将该节点从原位置摘除并移至链表头部，返回其值；
// 4. put(key, value)：若已存在则更新值并移至头部；若不存在则新建节点插入头部，若超出容量则淘汰尾部节点并从哈希表删除。
//
// 【图示推演】
// capacity = 2, 哨兵 head <-> tail：
// put(1,1): head <-> (1,1) <-> tail
// put(2,2): head <-> (2,2) <-> (1,1) <-> tail
// get(1):   head <-> (1,1) <-> (2,2) <-> tail   (返回 1)
// put(3,3): 插入 (3,3) 到头，超容淘汰尾前驱 (2,2) -> head <-> (3,3) <-> (1,1) <-> tail
//
// 【复杂度分析】
// 时间复杂度：O(1)，get 和 put 仅涉及哈希表操作与常数次链表指针调整。
// 空间复杂度：O(capacity)，哈希表与双向链表最多存储 capacity 个有效节点。
// ============================================================================

class Node {
    key: number;
    val: number;
    prev: Node | null;
    next: Node | null;

    constructor(key: number, val: number) {
        this.key = key;
        this.val = val;
        this.prev = null;
        this.next = null;
    }
}

class LRUCache {
    private size: number;
    private capacity: number;
    private head: Node;
    private tail: Node;
    private cache: Map<number, Node>;

    constructor(capacity: number) {
        this.size = 0;
        this.capacity = capacity;
        this.head = new Node(0, 0);
        this.tail = new Node(0, 0);
        this.head.next = this.tail;
        this.tail.prev = this.head;
        this.cache = new Map();
    }

    get(key: number): number {
        if (!this.cache.has(key)) {
            return -1;
        }
        // 命中时通过先删后头插将节点刷新为最新
        const node = this.cache.get(key)!;
        this.removeNode(node);
        this.addToHead(node);
        return node.val;
    }

    put(key: number, value: number): void {
        if (this.cache.has(key)) {
            const node = this.cache.get(key)!;
            this.removeNode(node);
            node.val = value;
            this.addToHead(node);
        } else {
            const node = new Node(key, value);
            this.cache.set(key, node);
            this.addToHead(node);
            // 超出容量则驱逐尾哨兵前一个节点
            if (++this.size > this.capacity) {
                const nodeToRemove = this.tail.prev!;
                this.cache.delete(nodeToRemove.key);
                this.removeNode(nodeToRemove);
                --this.size;
            }
        }
    }

    // 将节点从当前位置脱链
    private removeNode(node: Node): void {
        if (!node) return;
        node.prev!.next = node.next;
        node.next!.prev = node.prev;
    }

    // 将节点插到头哨兵之后
    private addToHead(node: Node): void {
        node.next = this.head.next;
        node.prev = this.head;
        this.head.next!.prev = node;
        this.head.next = node;
    }
}

/**
 * Your LRUCache object will be instantiated and called as such:
 * var obj = new LRUCache(capacity)
 * var param_1 = obj.get(key)
 * obj.put(key,value)
 */
