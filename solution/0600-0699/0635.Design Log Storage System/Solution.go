// ============================================================================
// 635. 设计日志存储系统 - 方法一：字符串比较
//
// 【题目描述】
// 你将获得多条日志，每条日志都有唯一的 id 和 timestamp ，timestamp 是形如 Year:Month:Day:Hour:Minute:Second 的字符串，2017:01:01:23:59:59 ，所有值域都是零填充的十进制数。
//
// 实现 LogSystem 类：
//
// - LogSystem() 初始化 LogSystem 对象
//
// - void put(int id, string timestamp) 给定日志的 id 和 timestamp ，将这个日志存入你的存储系统中。
//
// - int[] retrieve(string start, string end, string granularity) 返回在给定时间区间 [start, end] （包含两端）内的所有日志的 id 。start 、end 和 timestamp 的格式相同，granularity 表示考虑的时间粒度（例如，精确到 Day、Minute 等）。例如 start = "2017:01:01:23:59:59"、end = "2017:01:02:23:59:59" 且 granularity = "Day" 意味着需要查找从 Jan. 1st 2017 到 Jan. 2nd 2017 范围内的日志，可以忽略日志的 Hour、Minute 和 Second 。
//
// 示例：
//
// 输入：
// ["LogSystem", "put", "put", "put", "retrieve", "retrieve"]
// [[], [1, "2017:01:01:23:59:59"], [2, "2017:01:01:22:59:59"], [3, "2016:01:01:00:00:00"], ["2016:01:01:01:01:01", "2017:01:01:23:00:00", "Year"], ["2016:01:01:01:01:01", "2017:01:01:23:00:00", "Hour"]]
// 输出：
// [null, null, null, null, [3, 2, 1], [2, 1]]
//
// 解释：
// LogSystem logSystem = new LogSystem();
// logSystem.put(1, "2017:01:01:23:59:59");
// logSystem.put(2, "2017:01:01:22:59:59");
// logSystem.put(3, "2016:01:01:00:00:00");
//
//  // 返回 [3,2,1]，返回从 2016 年到 2017 年所有的日志。
// logSystem.retrieve("2016:01:01:01:01:01", "2017:01:01:23:00:00", "Year");
//
//  // 返回 [2,1]，返回从 Jan. 1, 2016 01:XX:XX 到 Jan. 1, 2017 23:XX:XX 之间的所有日志
//  // 不返回日志 3 因为记录时间 Jan. 1, 2016 00:00:00 超过范围的起始时间
// logSystem.retrieve("2016:01:01:01:01:01", "2017:01:01:23:00:00", "Hour");
//
// 提示：
//
// - 1
//
// - 2000
//
// - 1
//
// - 1
//
// - 0
//
// - 0
//
// - granularity 是这些值 ["Year", "Month", "Day", "Hour", "Minute", "Second"] 之一
//
// - 最多调用 500 次 put 和 retrieve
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