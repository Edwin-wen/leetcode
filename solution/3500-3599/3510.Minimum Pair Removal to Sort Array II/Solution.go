// ============================================================================
// 3510. 移除最小数对使数组有序 II - 方法一：有序集合
// 【题目描述】
// 给你一个数组 nums，你可以执行以下操作任意次数：
//
// - 选择 相邻 元素对中 和最小 的一对。如果存在多个这样的对，选择最左边的一个。
//
// - 用它们的和替换这对元素。
//
// 返回将数组变为 非递减 所需的 最小操作次数 。
//
// 如果一个数组中每个元素都大于或等于它前一个元素（如果存在的话），则称该数组为非递减。
//
// 示例 1：
//
// 输入： nums = [5,2,3,1]
//
// 输出： 2
//
// 解释：
//
// - 元素对 (3,1) 的和最小，为 4。替换后 nums = [5,2,4]。
//
// - 元素对 (2,4) 的和为 6。替换后 nums = [5,6]。
//
// 数组 nums 在两次操作后变为非递减。
//
// 示例 2：
//
// 输入： nums = [1,2,2]
//
// 输出： 0
//
// 解释：
//
// 数组 nums 已经是非递减的。
//
// 提示：
//
// - 1 <= nums.length <= 10^5
//
// - -10^9 <= nums[i] <= 10^9
//
// 【算法思路】
// 当 n <= 10^5 时不能每轮线性扫描。维护两个有序集合和一个逆序计数器：sl 按 (相邻和 s, 左下标 i) 排序以 O(log n) 取出最小且最左的相邻对；idx 维护当前所有存活下标以 O(log n) 定位前驱 h 与后继 j、k；inv 统计当前相邻逆序对（arr[u] > arr[v]）的数量，inv == 0 即有序。
// 每次弹出 sl 最小元素 (s, i) 并定位其存活右邻居 j：先扣除 (i, j) 原本可能贡献的逆序数；若 i 有左邻居 h，则先从 sl 移除旧对 (arr[h]+arr[i], h) 并更新逆序变化，再插入新对 (arr[h]+s, h)。
// 同理，若 j 有右邻居 k，则从 sl 移除旧对 (arr[j]+arr[k], j) 并更新逆序变化，再插入新对 (s+arr[k], i)；最后令 arr[i] = s 并从 idx 中删除 j，重复直到 inv == 0。
// 【图示推演】
// 以 nums = [5, 2, 3, 1] 为例：
//   初始：idx={0,1,2,3}, inv=2 (5>2, 3>1), sl={(4,2), (5,1), (7,0)}
//   第 1 轮：弹出 (4,2)，j=3 -> 3>1 故 inv=1；左邻 h=1(值2)：删 (5,1) 插 (6,1)；
//            arr[2]=4, 删 idx 中 3 -> idx={0,1,2}, sl={(6,1), (7,0)}, inv=1
//   第 2 轮：弹出 (6,1)，j=2 -> 2<4 inv 不变；左邻 h=0(值5)：5>2 减 inv=0，5<6 不加；
//            inv == 0 停止，返回 2。
// 【复杂度分析】
// 时间复杂度：O(n log n)，最多合并 n - 1 次，每次在有序集合中进行常数次增删与前驱后继查询。
// 空间复杂度：O(n)，用于存储两个有序集合 sl、idx 及数组 arr。
// ============================================================================

func minimumPairRemoval(nums []int) (ans int) {
	type pair struct{ s, i int }

	n := len(nums)
	inv := 0

	// 用两棵红黑树分别按 (和, 下标) 维护相邻对 sl 以及存活下标集合 idx
	sl := redblacktree.NewWith[pair, struct{}](func(a, b pair) int { return cmp.Or(a.s-b.s, a.i-b.i) })
	idx := redblacktree.New[int, struct{}]()
	for i := 0; i < n; i++ {
		idx.Put(i, struct{}{})
	}

	for i := 0; i < n-1; i++ {
		if nums[i] > nums[i+1] {
			inv++
		}
		sl.Put(pair{nums[i] + nums[i+1], i}, struct{}{})
	}

	for inv > 0 {
		ans++

		// 弹出最小相邻对 (s, i) 并通过 Ceiling 查找存活右邻居 j
		it := sl.Iterator()
		it.First()
		p := it.Key()
		sl.Remove(p)

		s, i := p.s, p.i

		jNode, _ := idx.Ceiling(i + 1)
		j := jNode.Key

		if nums[i] > nums[j] {
			inv--
		}

		// 分别更新受影响的前驱对 (h, i) 与后继对 (j, k) 的逆序数与相邻和
		if hNode, ok := idx.Floor(i - 1); ok {
			h := hNode.Key

			if nums[h] > nums[i] {
				inv--
			}
			sl.Remove(pair{nums[h] + nums[i], h})

			if nums[h] > s {
				inv++
			}
			sl.Put(pair{nums[h] + s, h}, struct{}{})
		}

		if kNode, ok := idx.Ceiling(j + 1); ok {
			k := kNode.Key

			if nums[j] > nums[k] {
				inv--
			}
			sl.Remove(pair{nums[j] + nums[k], j})

			if s > nums[k] {
				inv++
			}
			sl.Put(pair{s + nums[k], i}, struct{}{})
		}

		nums[i] = s
		idx.Remove(j)
	}

	return
}
