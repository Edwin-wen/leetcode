// ============================================================================
// 1396. 设计地铁系统 - 方法一：哈希表
// 【算法思路】
// 维护两张哈希表：ts 记录每位乘客 id 最近一次进站的 (站名, 进站时间)；d 以 (起点站, 终点站) 为键，记录该路线累计总耗时与出行次数。
// 进站时写入 ts[id]；出站时根据 ts[id] 计算本次耗时 t - t0，并累加到 d[(start, end)] 中；查询平均时间时直接用总耗时除以次数，三项操作均为 O(1)。
// 【图示推演】
// checkIn(45, 「Leyton」, 3)  -> ts[45] = (「Leyton」, 3)
// checkOut(45, 「Waterloo」, 15) -> 耗时 15-3=12，d[「Leyton-Waterloo」] = (12, 1)
// checkIn(32, 「Leyton」, 10) -> checkOut(32, 「Waterloo」, 22) -> d 更新为 (24, 2)
// getAverageTime(「Leyton」, 「Waterloo」) -> 24 / 2 = 12.0
// 【复杂度分析】
// 时间复杂度：单次操作均为 O(1)；空间复杂度：O(P + S^2)，P 为乘客数，S 为站点数。
// ============================================================================

type UndergroundSystem struct {
	ts map[int]pair
	d  map[station][2]int
}

func Constructor() UndergroundSystem {
	return UndergroundSystem{
		ts: make(map[int]pair),
		d:  make(map[station][2]int),
	}
}

func (this *UndergroundSystem) CheckIn(id int, stationName string, t int) {
	// 记录乘客进站时刻与进站站点
	this.ts[id] = pair{t, stationName}
}

func (this *UndergroundSystem) CheckOut(id int, stationName string, t int) {
	p := this.ts[id]
	// 构造起终点站结构体作为路线键
	s := station{p.a, stationName}
	if _, ok := this.d[s]; !ok {
		this.d[s] = [2]int{t - p.t, 1}
	} else {
		// 累加该路线的总耗时与出行次数
		this.d[s] = [2]int{this.d[s][0] + t - p.t, this.d[s][1] + 1}
	}

}

func (this *UndergroundSystem) GetAverageTime(startStation string, endStation string) float64 {
	s := station{startStation, endStation}
	// 返回累计总耗时除以出行次数
	return float64(this.d[s][0]) / float64(this.d[s][1])
}

type station struct {
	a string
	b string
}

type pair struct {
	t int
	a string
}

/**
 * Your UndergroundSystem object will be instantiated and called as such:
 * obj := Constructor();
 * obj.CheckIn(id,stationName,t);
 * obj.CheckOut(id,stationName,t);
 * param_3 := obj.GetAverageTime(startStation,endStation);
 */