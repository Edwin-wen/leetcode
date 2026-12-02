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

type Node struct {
	key, val   int
	prev, next *Node
}

type LRUCache struct {
	size, capacity int
	head, tail     *Node
	cache          map[int]*Node
}

func Constructor(capacity int) LRUCache {
	head := &Node{}
	tail := &Node{}
	head.next = tail
	tail.prev = head
	return LRUCache{
		capacity: capacity,
		head:     head,
		tail:     tail,
		cache:    make(map[int]*Node),
	}
}

func (this *LRUCache) Get(key int) int {
	// 命中缓存：把对应节点挪到链表最前端
	if node, exists := this.cache[key]; exists {
		this.removeNode(node)
		this.addToHead(node)
		return node.val
	}
	return -1
}

func (this *LRUCache) Put(key int, value int) {
	if node, exists := this.cache[key]; exists {
		this.removeNode(node)
		node.val = value
		this.addToHead(node)
	} else {
		node := &Node{key: key, val: value}
		this.cache[key] = node
		this.addToHead(node)
		// 容量溢出时淘汰尾哨兵的前驱节点，即最久未使用的键
		if this.size++; this.size > this.capacity {
			node = this.tail.prev
			delete(this.cache, node.key)
			this.removeNode(node)
			this.size--
		}
	}
}

// 从双向链表中原地移除指定节点
func (this *LRUCache) removeNode(node *Node) {
	node.prev.next = node.next
	node.next.prev = node.prev
}

// 将节点插到 head 之后作为最新访问节点
func (this *LRUCache) addToHead(node *Node) {
	node.next = this.head.next
	node.prev = this.head
	this.head.next = node
	node.next.prev = node
}

/**
 * Your LRUCache object will be instantiated and called as such:
 * obj := Constructor(capacity);
 * param_1 := obj.Get(key);
 * obj.Put(key,value);
 */

/**
 * Your LRUCache object will be instantiated and called as such:
 * obj := Constructor(capacity);
 * param_1 := obj.Get(key);
 * obj.Put(key,value);
 */
