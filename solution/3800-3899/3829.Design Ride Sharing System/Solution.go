// ============================================================================
// 3829. 设计共享出行系统 - 方法一：有序集合 + 哈希表
//
// 【算法思路】
// 为同时支持「按到达顺序匹配最早的司机与乘客」和「按 riderId 快速取消未匹配乘客」，引入全局自增时间戳 t，用两个有序集合 riders、drivers 分别存储 (t, id)，保证最小元素即为最早到达者。
// 另用哈希表 d 记录 riderId -> t 的映射：添加乘客时双写；匹配时弹出两个有序集合的最小元；取消乘客时通过 d 查到对应时间戳 t 并从 riders 中 O(log n) 移除。
//
// 【图示推演】
// 操作序列示意：
//   addRider(3)  -> t=0: riders={(0,3)}, d={3:0}
//   addDriver(2) -> t=1: drivers={(1,2)}
//   addRider(1)  -> t=2: riders={(0,3),(2,1)}, d={3:0,1:2}
//   match()      -> 弹出 drivers 最小元 (1,2) 与 riders 最小元 (0,3) -> 返回 [2, 3]
//
// 【复杂度分析】
// - 时间复杂度：addRider、addDriver、matchDriverWithRider、cancelRider 均为 O(log n)，其中 n 为当前系统中的乘客或司机数。
// - 空间复杂度：O(n)，用于存储有序集合与哈希表。
// ============================================================================

type RideSharingSystem struct {
	t       int
	riders  *redblacktree.Tree[int, int]
	drivers *redblacktree.Tree[int, int]
	d       map[int]int
}

func Constructor() RideSharingSystem {
	return RideSharingSystem{
		t:       0,
		riders:  redblacktree.New[int, int](),
		drivers: redblacktree.New[int, int](),
		d:       make(map[int]int),
	}
}

func (this *RideSharingSystem) AddRider(riderId int) {
	// 记录乘客到达时间戳并插入红黑树 riders
	this.d[riderId] = this.t
	this.riders.Put(this.t, riderId)
	this.t++
}

func (this *RideSharingSystem) AddDriver(driverId int) {
	this.drivers.Put(this.t, driverId)
	this.t++
}

func (this *RideSharingSystem) MatchDriverWithRider() []int {
	if this.riders.Empty() || this.drivers.Empty() {
		return []int{-1, -1}
	}

	// 取红黑树最左节点即最早到达的司机与乘客，随后移除
	driverTime, driverId := this.drivers.Left().Key, this.drivers.Left().Value
	riderTime, riderId := this.riders.Left().Key, this.riders.Left().Value

	this.drivers.Remove(driverTime)
	this.riders.Remove(riderTime)

	return []int{driverId, riderId}
}

func (this *RideSharingSystem) CancelRider(riderId int) {
	time, exists := this.d[riderId]
	if !exists {
		return
	}
	// 通过哈希表查到时间戳，从红黑树中删除该乘客
	this.riders.Remove(time)
}

/**
 * Your RideSharingSystem object will be instantiated and called as such:
 * obj := Constructor();
 * obj.AddRider(riderId);
 * obj.AddDriver(driverId);
 * param_3 := obj.MatchDriverWithRider();
 * obj.CancelRider(riderId);
 */
