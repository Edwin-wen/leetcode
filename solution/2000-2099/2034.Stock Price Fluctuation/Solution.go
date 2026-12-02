// ============================================================================
// 2034. 股票价格波动 - 方法一：哈希表 + 有序集合
//
// 【算法思路】
// 使用哈希表 d 记录每个时间戳 timestamp 对应的最新价格，变量 last 维护出现过的最大时间戳，有序多重集合（或红黑树/TreeMap）ls 维护当前所有有效价格。
// update(timestamp, price) 时，若 timestamp 已存在则先从 ls 中移除其旧价格，再写入新价格并更新 last = max(last, timestamp)。
// current() 直接返回 d[last]；maximum() 与 minimum() 直接取 ls 的最大值与最小值。
//
// 【图示推演】
// 操作序列：update(1,10), update(2,5), update(1,3)：
//   (1,10) -> d={1:10}, ls=[10], last=1
//   (2,5)  -> d={1:10, 2:5}, ls=[5,10], last=2 (current=5, max=10)
//   (1,3)  -> 删旧价10, 插新价3 -> ls=[3,5] (max=5, min=3)
//
// 【复杂度分析】
// 时间复杂度：update 为 O(log n)，current 为 O(1)，maximum/minimum 为 O(1) 或 O(log n)。
// 空间复杂度：O(n)，其中 n 为 update 次数。
// ============================================================================

type StockPrice struct {
	d    map[int]int
	ls   *redblacktree.Tree
	last int
}

func Constructor() StockPrice {
	return StockPrice{
		d:    make(map[int]int),
		ls:   redblacktree.NewWithIntComparator(),
		last: 0,
	}
}

func (this *StockPrice) Update(timestamp int, price int) {
	merge := func(rbt *redblacktree.Tree, key, value int) {
		if v, ok := rbt.Get(key); ok {
			nxt := v.(int) + value
			if nxt == 0 {
				rbt.Remove(key)
			} else {
				rbt.Put(key, nxt)
			}
		} else {
			rbt.Put(key, value)
		}
	}
	if v, ok := this.d[timestamp]; ok {
		// 时间戳已存在时，将红黑树中旧价格计数减 1（归零则删除）
		merge(this.ls, v, -1)
	}
	this.d[timestamp] = price
	merge(this.ls, price, 1)
	// 维护最新时间戳 last
	this.last = max(this.last, timestamp)
}

func (this *StockPrice) Current() int {
	return this.d[this.last]
}

func (this *StockPrice) Maximum() int {
	// 红黑树最右节点为最高价，最左节点为最低价
	return this.ls.Right().Key.(int)
}

func (this *StockPrice) Minimum() int {
	return this.ls.Left().Key.(int)
}

/**
 * Your StockPrice object will be instantiated and called as such:
 * obj := Constructor();
 * obj.Update(timestamp,price);
 * param_2 := obj.Current();
 * param_3 := obj.Maximum();
 * param_4 := obj.Minimum();
 */