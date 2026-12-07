// ============================================================================
// 3187. 数组中的峰值 - 方法一：树状数组
//
// 【算法思路】
// 将每个内部位置 i (0 < i < n - 1) 是否为峰值映射为 0/1 标记，使用树状数组维护前缀和，即可在 O(log n) 时间内完成单点修改与区间峰值计数。
// 对于查询 [1, l, r]：子数组首尾元素不能作为峰值，因此等价于查询树状数组区间 [l + 1, r - 1] 的和（若 l + 1 > r - 1 则为 0）。
// 对于修改 [2, idx, val]：修改 nums[idx] 只可能改变 idx - 1、idx、idx + 1 三个位置的峰值状态，因此先撤销这三处的旧峰值贡献，更新 nums[idx]，再重新加入这三处的新峰值贡献。
//
// 【图示推演】
// 以 nums = [4, 1, 4, 2, 1, 5] 为例：
//   初始峰值下标: i=2 (4 > 1 且 4 > 2) -> 树状数组 c 在位置 2 加 1
//   查询 [1, 0, 2]: 内部区间 [1, 1] -> query(1) - query(0) = 0
//   查询 [1, 0, 4]: 内部区间 [1, 3] -> query(3) - query(0) = 1
//   修改 nums[idx]: 先对 idx-1, idx, idx+1 撤销旧峰值，改值后再重算
//
// 【复杂度分析】
// 时间复杂度：O((n + q) log n)，空间复杂度：O(n)，其中 n 为数组长度，q 为查询次数。
// ============================================================================

type BinaryIndexedTree struct {
	n int
	c []int
}

func NewBinaryIndexedTree(n int) *BinaryIndexedTree {
	return &BinaryIndexedTree{n: n, c: make([]int, n+1)}
}

func (bit *BinaryIndexedTree) update(x, delta int) {
	for ; x <= bit.n; x += x & -x {
		bit.c[x] += delta
	}
}

func (bit *BinaryIndexedTree) query(x int) int {
	s := 0
	for ; x > 0; x -= x & -x {
		s += bit.c[x]
	}
	return s
}

func countOfPeaks(nums []int, queries [][]int) (ans []int) {
	n := len(nums)
	tree := NewBinaryIndexedTree(n - 1)
	update := func(i, val int) {
		if i <= 0 || i >= n-1 {
			return
		}
		// 若位置 i 满足峰值条件，则在树状数组中更新增量 val
		if nums[i-1] < nums[i] && nums[i] > nums[i+1] {
			tree.update(i, val)
		}
	}
	for i := 1; i < n-1; i++ {
		update(i, 1)
	}
	for _, q := range queries {
		if q[0] == 1 {
			l, r := q[1]+1, q[2]-1
			t := 0
			if l <= r {
				// 查询子数组内部区间 [l, r] 的峰值个数
				t = tree.query(r) - tree.query(l-1)
			}
			ans = append(ans, t)
		} else {
			idx, val := q[1], q[2]
			for i := idx - 1; i <= idx+1; i++ {
				// 改值前先撤销 idx-1、idx、idx+1 的旧峰值贡献
				update(i, -1)
			}
			nums[idx] = val
			for i := idx - 1; i <= idx+1; i++ {
				// 改值后重新加入这三处的新峰值贡献
				update(i, 1)
			}
		}
	}
	return
}