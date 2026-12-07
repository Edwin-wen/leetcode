// ============================================================================
// 2034. 股票价格波动 - 方法一：哈希表 + 有序集合
//
// 【题目描述】
// 给你一支股票价格的数据流。数据流中每一条记录包含一个 时间戳 和该时间点股票对应的 价格 。
//
// 不巧的是，由于股票市场内在的波动性，股票价格记录可能不是按时间顺序到来的。某些情况下，有的记录可能是错的。如果两个有相同时间戳的记录出现在数据流中，前一条记录视为错误记录，后出现的记录 更正 前一条错误的记录。
//
// 请你设计一个算法，实现：
//
// - 更新 股票在某一时间戳的股票价格，如果有之前同一时间戳的价格，这一操作将 更正 之前的错误价格。
//
// - 找到当前记录里 最新股票价格 。最新股票价格 定义为时间戳最晚的股票价格。
//
// - 找到当前记录里股票的 最高价格 。
//
// - 找到当前记录里股票的 最低价格 。
//
// 请你实现 StockPrice 类：
//
// - StockPrice() 初始化对象，当前无股票价格记录。
//
// - void update(int timestamp, int price) 在时间点 timestamp 更新股票价格为 price 。
//
// - int current() 返回股票 最新价格 。
//
// - int maximum() 返回股票 最高价格 。
//
// - int minimum() 返回股票 最低价格 。
//
// 示例 1：
//
// 输入：
// ["StockPrice", "update", "update", "current", "maximum", "update", "maximum", "update", "minimum"]
// [[], [1, 10], [2, 5], [], [], [1, 3], [], [4, 2], []]
// 输出：
// [null, null, null, 5, 10, null, 5, null, 2]
//
// 解释：
// StockPrice stockPrice = new StockPrice();
// stockPrice.update(1, 10); // 时间戳为 [1] ，对应的股票价格为 [10] 。
// stockPrice.update(2, 5); // 时间戳为 [1,2] ，对应的股票价格为 [10,5] 。
// stockPrice.current(); // 返回 5 ，最新时间戳为 2 ，对应价格为 5 。
// stockPrice.maximum(); // 返回 10 ，最高价格的时间戳为 1 ，价格为 10 。
// stockPrice.update(1, 3); // 之前时间戳为 1 的价格错误，价格更新为 3 。
//  // 时间戳为 [1,2] ，对应股票价格为 [3,5] 。
// stockPrice.maximum(); // 返回 5 ，更正后最高价格为 5 。
// stockPrice.update(4, 2); // 时间戳为 [1,2,4] ，对应价格为 [3,5,2] 。
// stockPrice.minimum(); // 返回 2 ，最低价格时间戳为 4 ，价格为 2 。
//
// 提示：
//
// - 1 <= timestamp, price <= 10^9
//
// - update，current，maximum 和 minimum 总 调用次数不超过 10^5 。
//
// - current，maximum 和 minimum 被调用时，update 操作 至少 已经被调用过 一次 。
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