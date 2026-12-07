// ============================================================================
// 460. LFU 缓存 - 方法一：双哈希表 + 双向链表
//
// 【题目描述】
// 请你为 最不经常使用（LFU）缓存算法设计并实现数据结构。
//
// 实现 LFUCache 类：
//
// - LFUCache(int capacity) - 用数据结构的容量 capacity 初始化对象
//
// - int get(int key) - 如果键 key 存在于缓存中，则获取键的值，否则返回 -1 。
//
// - void put(int key, int value) - 如果键 key 已存在，则变更其值；如果键不存在，请插入键值对。当缓存达到其容量 capacity 时，则应该在插入新项之前，移除最不经常使用的项。在此问题中，当存在平局（即两个或更多个键具有相同使用频率）时，应该去除 最久未使用 的键。
//
// 为了确定最不常使用的键，可以为缓存中的每个键维护一个 使用计数器 。使用计数最小的键是最久未使用的键。
//
// 当一个键首次插入到缓存中时，它的使用计数器被设置为 1 (由于 put 操作)。对缓存中的键执行 get 或 put 操作，使用计数器的值将会递增。
//
// 函数 get 和 put 必须以 O(1) 的平均时间复杂度运行。
//
// 示例：
//
// 输入：
// ["LFUCache", "put", "put", "get", "put", "get", "get", "put", "get", "get", "get"]
// [[2], [1, 1], [2, 2], [1], [3, 3], [2], [3], [4, 4], [1], [3], [4]]
// 输出：
// [null, null, null, 1, null, -1, 3, null, -1, 3, 4]
//
// 解释：
//  // cnt(x) = 键 x 的使用计数
//  // cache=[] 将显示最后一次使用的顺序（最左边的元素是最近的）
// LFUCache lfu = new LFUCache(2);
// lfu.put(1, 1); // cache=[1,_], cnt(1)=1
// lfu.put(2, 2); // cache=[2,1], cnt(2)=1, cnt(1)=1
// lfu.get(1); // 返回 1
//  // cache=[1,2], cnt(2)=1, cnt(1)=2
// lfu.put(3, 3); // 去除键 2 ，因为 cnt(2)=1 ，使用计数最小
//  // cache=[3,1], cnt(3)=1, cnt(1)=2
// lfu.get(2); // 返回 -1（未找到）
// lfu.get(3); // 返回 3
//  // cache=[3,1], cnt(3)=2, cnt(1)=2
// lfu.put(4, 4); // 去除键 1 ，1 和 3 的 cnt 相同，但 1 最久未使用
//  // cache=[4,3], cnt(4)=1, cnt(3)=2
// lfu.get(1); // 返回 -1（未找到）
// lfu.get(3); // 返回 3
//  // cache=[3,4], cnt(4)=1, cnt(3)=3
// lfu.get(4); // 返回 4
//  // cache=[3,4], cnt(4)=2, cnt(3)=3
//
// 提示：
//
// - 1 <= capacity <= 10^4
//
// - 0 <= key <= 10^5
//
// - 0 <= value <= 10^9
//
// - 最多调用 2 * 10^5 次 get 和 put 方法
//
// 【算法思路】
// 为实现 O(1) 的 get 与 put，需要同时追踪每个键的「访问频率」以及「同频率下的最近使用顺序」：
// 1) 键哈希表 map：保存 key 到节点 Node 的映射，支持 O(1) 定位节点；
// 2) 频率哈希表 freqMap：保存频率 freq 到双向链表的映射，同一频率的节点按最近使用时间排列（新用节点插在链表头，最久未用节点在链表尾）；
// 3) 最小频率变量 minFreq：随时记录当前缓存中的最低频率。当缓存满需淘汰时，直接从 freqMap[minFreq] 链表尾部移除节点；每次访问或更新节点时将其从原频率链表摘除并移入 freq + 1 链表头部，若原链表变空且原频率恰好等于 minFreq，则递增 minFreq；插入全新键时将 minFreq 重置为 1。
//
// 【图示推演】
// 以 capacity = 2 为例：
// put(1,1): minFreq=1, freqMap[1]: [1(v=1)]
// put(2,2): minFreq=1, freqMap[1]: [2(v=2) <-> 1(v=1)]
// get(1)  : 1 移至 freq=2, minFreq 仍为 1, freqMap[1]: [2], freqMap[2]: [1]
// put(3,3): 容量满，淘汰 minFreq=1 链尾的键 2；插入 3 到 freqMap[1]，minFreq=1。
//
// 【复杂度分析】
// 时间复杂度：O(1)，get 和 put 仅涉及哈希表查询及双向链表头尾/指定节点的常数时间指针修改。
// 空间复杂度：O(capacity)，哈希表与双向链表中最多同时保存 capacity 个节点。
// ============================================================================

type LFUCache struct {
	cache    map[int]*node
	freqMap  map[int]*list
	minFreq  int
	capacity int
}

func Constructor(capacity int) LFUCache {
	return LFUCache{
		cache:    make(map[int]*node),
		freqMap:  make(map[int]*list),
		capacity: capacity,
	}
}

func (this *LFUCache) Get(key int) int {
	if this.capacity == 0 {
		return -1
	}

	n, ok := this.cache[key]
	if !ok {
		return -1
	}

	// 命中缓存后将该节点频率加一并调整其所在频率链表位置
	this.incrFreq(n)
	return n.val
}

func (this *LFUCache) Put(key int, value int) {
	if this.capacity == 0 {
		return
	}

	n, ok := this.cache[key]
	if ok {
		n.val = value
		this.incrFreq(n)
		return
	}

	// 容量达到上限时，从 minFreq 对应的双向链表尾部移除最久未用键
	if len(this.cache) == this.capacity {
		l := this.freqMap[this.minFreq]
		delete(this.cache, l.removeBack().key)
	}
	n = &node{key: key, val: value, freq: 1}
	this.addNode(n)
	this.cache[key] = n
	this.minFreq = 1
}

func (this *LFUCache) incrFreq(n *node) {
	l := this.freqMap[n.freq]
	l.remove(n)
	if l.empty() {
		delete(this.freqMap, n.freq)
		// 原频率链表清空且恰好为最小频率时，将 minFreq 加 1
		if n.freq == this.minFreq {
			this.minFreq++
		}
	}
	n.freq++
	this.addNode(n)
}

func (this *LFUCache) addNode(n *node) {
	l, ok := this.freqMap[n.freq]
	if !ok {
		l = newList()
		this.freqMap[n.freq] = l
	}
	l.pushFront(n)
}

type node struct {
	key  int
	val  int
	freq int
	prev *node
	next *node
}

type list struct {
	head *node
	tail *node
}

func newList() *list {
	head := new(node)
	tail := new(node)
	head.next = tail
	tail.prev = head
	return &list{
		head: head,
		tail: tail,
	}
}

func (l *list) pushFront(n *node) {
	n.prev = l.head
	n.next = l.head.next
	l.head.next.prev = n
	l.head.next = n
}

func (l *list) remove(n *node) {
	n.prev.next = n.next
	n.next.prev = n.prev
	n.next = nil
	n.prev = nil
}

func (l *list) removeBack() *node {
	n := l.tail.prev
	l.remove(n)
	return n
}

func (l *list) empty() bool {
	return l.head.next == l.tail
}