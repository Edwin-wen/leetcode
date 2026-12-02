// ============================================================================
// 1912. 设计电影租借系统 - 方法一：哈希表 + 有序集合
//
// 【算法思路】
// 维护三个数据结构：available[movie] 为按 (price, shop) 升序排列的有序集合，存未借出该电影的商店；rented 为按 (price, shop, movie) 升序排列的有序集合，存所有已借出电影；priceMap 将 (shop, movie) 映射为 price，支持 O(1) 获取排序键。
// rent(shop, movie) 查出 price 后，从 available[movie] 删除 (price, shop) 并插入 rented；drop(shop, movie) 执行完全相反的操作。
// search(movie) 与 report() 只需分别取 available[movie] 与 rented 的前 5 个元素即可。
//
// 【图示推演】
// 初始化 entries -> 填充 available[movie] 与 priceMap[(shop,movie)]
// search(m) -> 取 available[m] 前 5 个 shop
// rent(s,m) -> available[m].erase((p,s)), rented.insert((p,s,m))
// drop(s,m) -> rented.erase((p,s,m)), available[m].insert((p,s))
// report()  -> 取 rented 前 5 个 [shop, movie]
//
// 【复杂度分析】
// - 时间复杂度：初始化 O(m log m)，rent/drop 为 O(log m)，search/report 为 O(1)（至多取 5 项），m 为 entries 长度。
// - 空间复杂度：O(m)，存储全部电影拷贝的索引与价格映射。
// ============================================================================

type MovieRentingSystem struct {
	available map[int]*treeset.Set // movie -> (price, shop)
	priceMap  map[int64]int
	rented    *treeset.Set // (price, shop, movie)
}

func Constructor(n int, entries [][]int) MovieRentingSystem {
	// comparator for (price, shop)
	cmpAvail := func(a, b any) int {
		x := a.([2]int)
		y := b.([2]int)
		if x[0] != y[0] {
			return x[0] - y[0]
		}
		return x[1] - y[1]
	}
	// comparator for (price, shop, movie)
	cmpRented := func(a, b any) int {
		x := a.([3]int)
		y := b.([3]int)
		if x[0] != y[0] {
			return x[0] - y[0]
		}
		if x[1] != y[1] {
			return x[1] - y[1]
		}
		return x[2] - y[2]
	}

	mrs := MovieRentingSystem{
		available: make(map[int]*treeset.Set),
		priceMap:  make(map[int64]int),
		rented:    treeset.NewWith(cmpRented),
	}

	for _, e := range entries {
		shop, movie, price := e[0], e[1], e[2]
		if _, ok := mrs.available[movie]; !ok {
			mrs.available[movie] = treeset.NewWith(cmpAvail)
		}
		mrs.available[movie].Add([2]int{price, shop})
		mrs.priceMap[f(shop, movie)] = price
	}

	return mrs
}

func (this *MovieRentingSystem) Search(movie int) []int {
	res := []int{}
	if _, ok := this.available[movie]; !ok {
		return res
	}
	it := this.available[movie].Iterator()
	it.Begin()
	cnt := 0
	// 迭代有序集合 available[movie] 收集前 5 家最便宜商店
	for it.Next() && cnt < 5 {
		pair := it.Value().([2]int)
		res = append(res, pair[1])
		cnt++
	}
	return res
}

func (this *MovieRentingSystem) Rent(shop int, movie int) {
	price := this.priceMap[f(shop, movie)]
	// 借出：从可借集合移除并加入已借出有序集合 rented
	this.available[movie].Remove([2]int{price, shop})
	this.rented.Add([3]int{price, shop, movie})
}

func (this *MovieRentingSystem) Drop(shop int, movie int) {
	price := this.priceMap[f(shop, movie)]
	// 归还：从 rented 移除并放回可借集合 available[movie]
	this.rented.Remove([3]int{price, shop, movie})
	this.available[movie].Add([2]int{price, shop})
}

func (this *MovieRentingSystem) Report() [][]int {
	res := [][]int{}
	it := this.rented.Iterator()
	it.Begin()
	cnt := 0
	for it.Next() && cnt < 5 {
		t := it.Value().([3]int)
		res = append(res, []int{t[1], t[2]})
		cnt++
	}
	return res
}

func f(shop, movie int) int64 {
	return (int64(shop) << 30) | int64(movie)
}

/**
 * Your MovieRentingSystem object will be instantiated and called as such:
 * obj := Constructor(n, entries);
 * param_1 := obj.Search(movie);
 * obj.Rent(shop,movie);
 * obj.Drop(shop,movie);
 * param_4 := obj.Report();
 */
