// clang-format off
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
// clang-format on

class LRUCache {
private:
    struct Node {
        int key, val;
        Node* prev;
        Node* next;
        Node(int key, int val)
            : key(key)
            , val(val)
            , prev(nullptr)
            , next(nullptr) {}
    };

    int size;
    int capacity;
    Node* head;
    Node* tail;
    unordered_map<int, Node*> cache;

    // O(1) 将任意已知节点从双向链表中摘除
    void removeNode(Node* node) {
        node->prev->next = node->next;
        node->next->prev = node->prev;
    }

    // 将节点插入哨兵 head 之后，标记为最近使用
    void addToHead(Node* node) {
        node->next = head->next;
        node->prev = head;
        head->next->prev = node;
        head->next = node;
    }

public:
    LRUCache(int capacity)
        : size(0)
        , capacity(capacity) {
        head = new Node(0, 0);
        tail = new Node(0, 0);
        head->next = tail;
        tail->prev = head;
    }

    int get(int key) {
        if (!cache.contains(key)) {
            return -1;
        }
        // 命中缓存时刷新节点位置到链表头部
        Node* node = cache[key];
        removeNode(node);
        addToHead(node);
        return node->val;
    }

    void put(int key, int value) {
        if (cache.contains(key)) {
            Node* node = cache[key];
            removeNode(node);
            node->val = value;
            addToHead(node);
        } else {
            Node* node = new Node(key, value);
            cache[key] = node;
            addToHead(node);
            // 超出容量时淘汰 tail->prev（最久未使用节点）并同步清理哈希表
            if (++size > capacity) {
                node = tail->prev;
                cache.erase(node->key);
                removeNode(node);
                --size;
            }
        }
    }
};

/**
 * Your LRUCache object will be instantiated and called as such:
 * LRUCache* obj = new LRUCache(capacity);
 * int param_1 = obj->get(key);
 * obj->put(key,value);
 */
