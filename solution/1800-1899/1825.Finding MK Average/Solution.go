// ============================================================================
// 1825. 求出 MK 平均值 - 方法一：三有序集合 + 队列
//
// 【题目描述】
// 给你两个整数 m 和 k ，以及数据流形式的若干整数。你需要实现一个数据结构，计算这个数据流的 MK 平均值 。
//
// MK 平均值 按照如下步骤计算：
//
// - 如果数据流中的整数少于 m 个，MK 平均值 为 -1 ，否则将数据流中最后 m 个元素拷贝到一个独立的容器中。
//
// - 从这个容器中删除最小的 k 个数和最大的 k 个数。
//
// - 计算剩余元素的平均值，并 向下取整到最近的整数 。
//
// 请你实现 MKAverage 类：
//
// - MKAverage(int m, int k) 用一个空的数据流和两个整数 m 和 k 初始化 MKAverage 对象。
//
// - void addElement(int num) 往数据流中插入一个新的元素 num 。
//
// - int calculateMKAverage() 对当前的数据流计算并返回 MK 平均数 ，结果需 向下取整到最近的整数 。
//
// 示例 1：
//
// 输入：
// ["MKAverage", "addElement", "addElement", "calculateMKAverage", "addElement", "calculateMKAverage", "addElement", "addElement", "addElement", "calculateMKAverage"]
// [[3, 1], [3], [1], [], [10], [], [5], [5], [5], []]
// 输出：
// [null, null, null, -1, null, 3, null, null, null, 5]
//
// 解释：
// MKAverage obj = new MKAverage(3, 1);
// obj.addElement(3); // 当前元素为 [3]
// obj.addElement(1); // 当前元素为 [3,1]
// obj.calculateMKAverage(); // 返回 -1 ，因为 m = 3 ，但数据流中只有 2 个元素
// obj.addElement(10); // 当前元素为 [3,1,10]
// obj.calculateMKAverage(); // 最后 3 个元素为 [3,1,10]
//  // 删除最小以及最大的 1 个元素后，容器为 [3]
//  // [3] 的平均值等于 3/1 = 3 ，故返回 3
// obj.addElement(5); // 当前元素为 [3,1,10,5]
// obj.addElement(5); // 当前元素为 [3,1,10,5,5]
// obj.addElement(5); // 当前元素为 [3,1,10,5,5,5]
// obj.calculateMKAverage(); // 最后 3 个元素为 [5,5,5]
//  // 删除最小以及最大的 1 个元素后，容器为 [5]
//  // [5] 的平均值等于 5/1 = 5 ，故返回 5
//
// 提示：
//
// - 3 <= m <= 10^5
//
// - 1 <= k*2 < m
//
// - 1 <= num <= 10^5
//
// - addElement 与 calculateMKAverage 总操作次数不超过 10^5 次。
//
// 【算法思路】
// 维护一个长度不超过 m 的队列 q 记录窗口内元素顺序，以及三个有序集合 lo、mid、hi：
// lo 维护最小的 k 个元素，hi 维护最大的 k 个元素，mid 维护中间 m - 2k 个元素并用 s 实时记录 mid 的元素和。
// 每次 addElement 先按值插入对应集合并入队；若队列长度超过 m 则弹出队首并从所属集合删除；
// 最后通过四组 while 循环在 lo/hi 与 mid 之间搬移极值元素，使 lo 与 hi 大小重新恢复为 k。查询直接返回 s / (m - 2k)。
//
// 【图示推演】
// 示例: m = 3, k = 1
//   加入 3, 1, 10 -> 平衡后 lo={1}, mid={3}(s=3), hi={10} -> MKAverage = 3
//   加入 5, 弹出 3 -> 平衡后 lo={1}, mid={5}(s=5), hi={10} -> MKAverage = 5。
//
// 【复杂度分析】
// 时间复杂度：addElement 为 O(log m)，calculateMKAverage 为 O(1)。
// 空间复杂度：O(m)，队列与三个有序集合共存储 m 个元素。
// ============================================================================

type MKAverage struct {
	lo, mid, hi  *redblacktree.Tree
	q            []int
	m, k, s      int
	size1, size3 int
}

func Constructor(m int, k int) MKAverage {
	lo := redblacktree.NewWithIntComparator()
	mid := redblacktree.NewWithIntComparator()
	hi := redblacktree.NewWithIntComparator()
	return MKAverage{lo, mid, hi, []int{}, m, k, 0, 0, 0}
}

func (this *MKAverage) AddElement(num int) {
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

	// 按值域将新元素插入对应红黑树并维护计数与中间和
	if this.lo.Empty() || num <= this.lo.Right().Key.(int) {
		merge(this.lo, num, 1)
		this.size1++
	} else if this.hi.Empty() || num >= this.hi.Left().Key.(int) {
		merge(this.hi, num, 1)
		this.size3++
	} else {
		merge(this.mid, num, 1)
		this.s += num
	}
	this.q = append(this.q, num)
	// 窗口超长时弹出队首元素并从所属红黑树中移除
	if len(this.q) > this.m {
		x := this.q[0]
		this.q = this.q[1:]
		if _, ok := this.lo.Get(x); ok {
			merge(this.lo, x, -1)
			this.size1--
		} else if _, ok := this.hi.Get(x); ok {
			merge(this.hi, x, -1)
			this.size3--
		} else {
			merge(this.mid, x, -1)
			this.s -= x
		}
	}
	// 在 lo、hi 与 mid 之间搬移极值元素使两端大小恢复为 k
	for ; this.size1 > this.k; this.size1-- {
		x := this.lo.Right().Key.(int)
		merge(this.lo, x, -1)
		merge(this.mid, x, 1)
		this.s += x
	}
	for ; this.size3 > this.k; this.size3-- {
		x := this.hi.Left().Key.(int)
		merge(this.hi, x, -1)
		merge(this.mid, x, 1)
		this.s += x
	}
	for ; this.size1 < this.k && !this.mid.Empty(); this.size1++ {
		x := this.mid.Left().Key.(int)
		merge(this.mid, x, -1)
		this.s -= x
		merge(this.lo, x, 1)
	}
	for ; this.size3 < this.k && !this.mid.Empty(); this.size3++ {
		x := this.mid.Right().Key.(int)
		merge(this.mid, x, -1)
		this.s -= x
		merge(this.hi, x, 1)
	}
}

func (this *MKAverage) CalculateMKAverage() int {
	if len(this.q) < this.m {
		return -1
	}
	return this.s / (this.m - 2*this.k)
}

/**
 * Your MKAverage object will be instantiated and called as such:
 * obj := Constructor(m, k);
 * obj.AddElement(num);
 * param_2 := obj.CalculateMKAverage();
 */