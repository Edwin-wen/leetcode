// ============================================================================
// 170. 两数之和 III - 数据结构设计 - 方法一：哈希表
//
// 【算法思路】
// 数据结构需支持动态插入（add）和两数之和查询（find）。使用哈希表 cnt 记录每个加入整数的出现频次。
// add(number)：直接将 cnt[number] 自增 1，保证插入为 O(1) 时间。
// find(value)：枚举哈希表中每个去重后的键 x（频次为 v），计算补数 y = value - x。
// 若 y 存在于 cnt 中，还需区分「两数不同（x != y）」与「两数相同（x == y 且 v > 1）」两种情况，防止同一元素被重复使用。
//
// 【图示推演】
// 操作序列: add(1), add(3), add(5), find(4), find(7)
//   三次 add 后 cnt = {1:1, 3:1, 5:1}
//   find(4): 遍历到 x=1, y=4-1=3, 3 in cnt 且 1 != 3 -> 返回 true
//   find(7): x=1->y=6(无), x=3->y=4(无), x=5->y=2(无) -> 返回 false
//
// 【复杂度分析】
// 时间复杂度：add 为 O(1)，find 为 O(n)，其中 n 为当前已添加的不同数字个数。
// 空间复杂度：O(n)，哈希表存储所有出现过的数字及其频次。
// ============================================================================

type TwoSum struct {
	cnt map[int]int
}

func Constructor() TwoSum {
	return TwoSum{map[int]int{}}
}

func (this *TwoSum) Add(number int) {
	// 记录输入流中每个数字的出现次数
	this.cnt[number] += 1
}

func (this *TwoSum) Find(value int) bool {
	for x, v := range this.cnt {
		// 枚举已存键 x，求解目标配对值 y
		y := value - x
		// 若 y 存在，需避免 x == y 时单个元素被自己配对
		if _, ok := this.cnt[y]; ok && (x != y || v > 1) {
			return true
		}
	}
	return false
}

/**
 * Your TwoSum object will be instantiated and called as such:
 * obj := Constructor();
 * obj.Add(number);
 * param_2 := obj.Find(value);
 */