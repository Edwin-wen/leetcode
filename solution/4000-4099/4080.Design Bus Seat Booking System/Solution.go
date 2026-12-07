// ============================================================================
// 4080. 设计公交车座位预订系统 - 方法一：记录预订开销
// 【算法思路】
// 每个座位的预订时间开销在 toggle 预订的那一刻就固定下来，后续其他座位的变动不会影响它。因此用 n×4 的数组记录每个座位的当前开销（0 表示空闲，1 或 3 表示已预订的开销）。
// 同时维护总开销 tot 和已预订座位数 minTot。由于重排顺序时总可以先订靠窗再订中间座位，避免额外 2 秒延迟，因此 getMinTime 恒等于当前已预订座位数。
// 【图示推演】
// 第 1 排初始 [0, 0, 0, 0]，tot=0, minTot=0：
// toggle(「B1」): 中间座开销=1 -> [0, 1, 0, 0], tot=1, minTot=1
// toggle(「A1」): 靠窗且相邻 B1 已占，开销=3 -> [3, 1, 0, 0], tot=4, minTot=2
// toggle(「B1」): 释放 B1，减去原开销 1 -> [3, 0, 0, 0], tot=3, minTot=1
// 【复杂度分析】
// 时间复杂度：toggle、getTotalTime、getMinTime 均为 O(1)（解析座位号长度不超过常数）。
// 空间复杂度：O(n)，用于记录 n 排座位的预订开销。
// ============================================================================

type BusBooking struct {
	tot      int
	minTot   int
	costData [][]int
}

func Constructor(n int) BusBooking {
	costData := make([][]int, n)
	for i := range costData {
		costData[i] = make([]int, 4)
	}
	return BusBooking{
		tot:      0,
		minTot:   0,
		costData: costData,
	}
}

func (this *BusBooking) Toggle(seat string) {
	i := 0
	// 解析排号并转为 0-based 下标
	for k := 1; k < len(seat); k++ {
		i = i*10 + int(seat[k]-'0')
	}
	i -= 1
	j := int(seat[0] - 'A')

	// 已预订则释放座位，扣除原开销与已预订计数
	if this.costData[i][j] > 0 {
		this.minTot -= 1
		this.tot -= this.costData[i][j]
		this.costData[i][j] = 0
		return
	}

	cost := 1
	// 靠窗座位相邻中间座已被占用时，开销增加至 3 秒
	if (j == 0 && this.costData[i][1] > 0) || (j == 3 && this.costData[i][2] > 0) {
		cost = 3
	}
	this.minTot += 1
	this.tot += cost
	this.costData[i][j] = cost
}

func (this *BusBooking) GetTotalTime() int {
	return this.tot
}

func (this *BusBooking) GetMinTime() int {
	return this.minTot
}

/**
 * Your BusBooking object will be instantiated and called as such:
 * obj := Constructor(n);
 * obj.Toggle(seat);
 * param_2 := obj.GetTotalTime();
 * param_3 := obj.GetMinTime();
 */
