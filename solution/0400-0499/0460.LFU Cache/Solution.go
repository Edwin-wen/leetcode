// ============================================================================
// 460. LFU 缓存 - 方法一：双哈希表 + 双向链表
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