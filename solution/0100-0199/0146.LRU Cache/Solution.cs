// ============================================================================
// 146. LRU 缓存 - 方法一：哈希表 + 双向链表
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

public class LRUCache {
    private int size;
    private int capacity;
    private Dictionary<int, Node> cache = new Dictionary<int, Node>();
    private Node head = new Node();
    private Node tail = new Node();

    public LRUCache(int capacity) {
        this.capacity = capacity;
        head.Next = tail;
        tail.Prev = head;
    }

    public int Get(int key) {
        if (!cache.ContainsKey(key)) {
            return -1;
        }
        // 命中键时将节点移至链表头部以更新活跃度
        Node node = cache[key];
        RemoveNode(node);
        AddToHead(node);
        return node.Val;
    }

    public void Put(int key, int value) {
        if (cache.ContainsKey(key)) {
            Node node = cache[key];
            RemoveNode(node);
            node.Val = value;
            AddToHead(node);
        } else {
            Node node = new Node(key, value);
            cache[key] = node;
            AddToHead(node);
            // 插入新节点后若超容，定位 tail.Prev 并同时从字典和链表移除
            if (++size > capacity) {
                node = tail.Prev;
                cache.Remove(node.Key);
                RemoveNode(node);
                --size;
            }
        }
    }

    // 双向链表断链辅助方法，保证前后节点指针互相接续
    private void RemoveNode(Node node) {
        node.Prev.Next = node.Next;
        node.Next.Prev = node.Prev;
    }

    // 将节点挂载到虚拟头节点 head 紧邻的位置
    private void AddToHead(Node node) {
        node.Next = head.Next;
        node.Prev = head;
        head.Next = node;
        node.Next.Prev = node;
    }

    // Node class to represent each entry in the cache.
    private class Node {
        public int Key;
        public int Val;
        public Node Prev;
        public Node Next;

        public Node() {}

        public Node(int key, int val) {
            Key = key;
            Val = val;
        }
    }
}

/**
 * Your LRUCache object will be instantiated and called as such:
 * LRUCache obj = new LRUCache(capacity);
 * int param_1 = obj.Get(key);
 * obj.Put(key,value);
 */
