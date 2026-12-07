// ============================================================================
// 3378. 统计最小公倍数图中的连通块数目 - 方法一：倍数枚举 + 并查集
// 【题目描述】
// 给你一个长度为 n 的整数数组 nums 和一个 正 整数 threshold 。
//
// 有一张 n 个节点的图，其中第 i 个节点的值为 nums[i] 。如果两个节点对应的值满足 lcm(nums[i], nums[j]) <= threshold ，那么这两个节点在图中有一条 无向 边连接。
//
// 请你返回这张图中 连通块 的数目。
//
// 一个 连通块 指的是一张图中的一个子图，子图中任意两个节点都存在路径相连，且子图中没有任何一个节点与子图以外的任何节点有边相连。
//
// lcm(a, b) 的意思是 a 和 b 的 最小公倍数 。
//
// 示例 1：
//
// 输入：nums = [2,4,8,3,9], threshold = 5
//
// 输出：4
//
// 解释：
//
// [图示见题面]
//
// 四个连通块分别为 (2, 4) ，(3) ，(8) ，(9) 。
//
// 示例 2：
//
// 输入：nums = [2,4,8,3,9,12], threshold = 10
//
// 输出：2
//
// 解释：
//
// [图示见题面]
//
// 两个连通块分别为 (2, 3, 4, 8, 9) 和 (12) 。
//
// 提示：
//
// - 1 <= nums.length <= 10^5
//
// - 1 <= nums[i] <= 10^9
//
// - nums 中所有元素互不相同。
//
// - 1 <= threshold <= 2 * 10^5
//
// 【算法思路】
// 若两数 a, b 满足 lcm(a, b) <= threshold，则它们的公倍数 m = lcm(a, b) 也在 [1, threshold] 范围内。因此无需两两枚举数对，只需将数组中每个不超过 threshold 的数 num 与其所有倍数 j = num, 2*num, ... <= threshold 在并查集中合并。
// 所有大于 threshold 的数无法与任何其他数连边，各自独立成为一个连通块；最后统计所有元素在并查集中的不同根节点数（大于 threshold 的数直接计入）即可。
// 【图示推演】
// 示例: nums = [2, 4, 8, 3, 9], threshold = 5
// num=2: 合并 (2, 2), (2, 4)
// num=4: 合并 (4, 4); num=3: 合并 (3, 3)
// num=8, 9 > 5: 各自独立成块
// 最终不同连通块: {2, 4}, {3}, {8}, {9} -> 返回 4
// 【复杂度分析】
// 时间复杂度：O((n + threshold * log(threshold)) * alpha(threshold))，调和级数枚举倍数。空间复杂度：O(threshold)。
// ============================================================================

type DSU struct {
	parent map[int]int
	rank   map[int]int
}

func NewDSU(n int) *DSU {
	dsu := &DSU{
		parent: make(map[int]int),
		rank:   make(map[int]int),
	}
	for i := 0; i <= n; i++ {
		dsu.parent[i] = i
		dsu.rank[i] = 0
	}
	return dsu
}

// 带路径压缩的并查集查找
func (dsu *DSU) Find(x int) int {
	if dsu.parent[x] != x {
		dsu.parent[x] = dsu.Find(dsu.parent[x])
	}
	return dsu.parent[x]
}

func (dsu *DSU) Union(u, v int) {
	uRoot := dsu.Find(u)
	vRoot := dsu.Find(v)
	if uRoot != vRoot {
		if dsu.rank[uRoot] < dsu.rank[vRoot] {
			uRoot, vRoot = vRoot, uRoot
		}
		dsu.parent[vRoot] = uRoot
		if dsu.rank[uRoot] == dsu.rank[vRoot] {
			dsu.rank[uRoot]++
		}
	}
}

func countComponents(nums []int, threshold int) int {
	dsu := NewDSU(threshold)

	for _, num := range nums {
		// 枚举 num 的所有不超过 threshold 的倍数并合并
		for j := num; j <= threshold; j += num {
			dsu.Union(num, j)
		}
	}

	uniqueParents := make(map[int]struct{})
	for _, num := range nums {
		// 大于 threshold 的数单独成块，其余数按根节点去重统计
		if num > threshold {
			uniqueParents[num] = struct{}{}
		} else {
			uniqueParents[dsu.Find(num)] = struct{}{}
		}
	}

	return len(uniqueParents)
}
