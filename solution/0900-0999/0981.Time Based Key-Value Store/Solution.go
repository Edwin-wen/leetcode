// ============================================================================
// 981. 基于时间的键值存储 - 方法一：哈希表 + 二分查找 / 有序映射
//
// 【算法思路】
// 题目保证每次 set 操作的时间戳严格递增，因此同一个 key 对应的 (timestamp, value) 历史记录列表天然按时间戳升序排列。
// set(key, value, timestamp)：直接以 O(1) 均摊时间将 (timestamp, value) 追加到 ktv[key] 末尾。
// get(key, timestamp)：在 ktv[key] 中二分查找最后一个时间戳 <= timestamp 的记录（等价于查找第一个时间戳 > timestamp 的上界位置 i，取其前驱 i - 1）；若 i == 0 或 key 不存在则返回空串。
//
// 【图示推演】
// 操作序列：set(foo, bar, 1) -> get(foo, 1) -> get(foo, 3) -> set(foo, bar2, 4) -> get(foo, 4)：
//   set(foo, bar, 1):   ktv[foo] = [(1, bar)]
//   get(foo, 1):        upper_bound(>1) 下标 i=1 -> 取 i-1=(1, bar) -> 返回 bar
//   get(foo, 3):        upper_bound(>3) 下标 i=1 -> 取 i-1=(1, bar) -> 返回 bar
//   set(foo, bar2, 4):  ktv[foo] = [(1, bar), (4, bar2)]
//   get(foo, 4):        upper_bound(>4) 下标 i=2 -> 取 i-1=(4, bar2) -> 返回 bar2。
//
// 【复杂度分析】
// set 时间复杂度 O(1)（使用有序树映射则为 O(log n)）；get 时间复杂度 O(log n)；总空间复杂度 O(n)，n 为 set 调用次数。
// ============================================================================

type TimeMap struct {
	ktv map[string][]pair
}

func Constructor() TimeMap {
	return TimeMap{map[string][]pair{}}
}

func (this *TimeMap) Set(key string, value string, timestamp int) {
	// 按时间戳递增顺序追加 (t, v) 到对应 key 的切片中
	this.ktv[key] = append(this.ktv[key], pair{timestamp, value})
}

func (this *TimeMap) Get(key string, timestamp int) string {
	pairs := this.ktv[key]
	// 二分定位第一个时间戳严格大于 timestamp 的下标 i
	i := sort.Search(len(pairs), func(i int) bool { return pairs[i].t > timestamp })
	// 若存在前驱下标 i-1，即为不超过 timestamp 的最大时间戳对应值
	if i > 0 {
		return pairs[i-1].v
	}
	return ""
}

type pair struct {
	t int
	v string
}

/**
 * Your TimeMap object will be instantiated and called as such:
 * obj := Constructor();
 * obj.Set(key,value,timestamp);
 * param_2 := obj.Get(key,timestamp);
 */