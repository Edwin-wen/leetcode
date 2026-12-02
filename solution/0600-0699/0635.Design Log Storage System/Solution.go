// ============================================================================
// 635. 设计日志存储系统 - 方法一：字符串比较
//
// 【算法思路】
// 日志时间戳固定为 YYYY:MM:DD:HH:MM:SS（共 19 位定长、补零对齐），其字典序与时间先后顺序完全一致。
// 预先将各时间粒度映射到对应的前缀截断长度（Year->4, Month->7, Day->10, Hour->13, Minute->16, Second->19）。put 直接追加记录；retrieve 时只需按粒度截取 start、end 及每条日志的前缀，判断 start[:i] <= ts[:i] <= end[:i] 即可。
//
// 【图示推演】
// 日志: id=1 「2017:01:01:23:59:59」, id=2 「2017:01:02:00:00:00」
// retrieve(「2017:01:01:00:00:00」, 「2017:01:01:23:59:59」, 「Day」):
//   granularity=「Day」 -> 截断长度 i = 10
//   区间前缀: [「2017:01:01」, 「2017:01:01」]
//   id=1 前缀 「2017:01:01」 命中; id=2 前缀 「2017:01:02」 越界 => 返回 [1]
//
// 【复杂度分析】
// 时间复杂度：put 为 O(1)，retrieve 为 O(n)；空间复杂度 O(n)，其中 n 为日志条数。
// ============================================================================

type LogSystem struct {
	logs []pair
	d    map[string]int
}

func Constructor() LogSystem {
	// 初始化各时间粒度对应的字符串前缀长度
	d := map[string]int{
		"Year":   4,
		"Month":  7,
		"Day":    10,
		"Hour":   13,
		"Minute": 16,
		"Second": 19,
	}
	return LogSystem{[]pair{}, d}
}

func (this *LogSystem) Put(id int, timestamp string) {
	// O(1) 追加保存日志记录
	this.logs = append(this.logs, pair{id, timestamp})
}

func (this *LogSystem) Retrieve(start string, end string, granularity string) (ans []int) {
	i := this.d[granularity]
	// 按粒度截断起止边界，利用字典序闭区间筛选匹配日志
	s, e := start[:i], end[:i]
	for _, log := range this.logs {
		t := log.ts[:i]
		if s <= t && t <= e {
			ans = append(ans, log.id)
		}
	}
	return
}

type pair struct {
	id int
	ts string
}

/**
 * Your LogSystem object will be instantiated and called as such:
 * obj := Constructor();
 * obj.Put(id,timestamp);
 * param_2 := obj.Retrieve(start,end,granularity);
 */