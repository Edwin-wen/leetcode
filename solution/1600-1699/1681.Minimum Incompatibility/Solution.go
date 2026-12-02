// ============================================================================
// 1681. 最小不兼容性 - 方法一：预处理 + 状态压缩 + 动态规划
//
// 【算法思路】
// 每个子集大小固定为 m = n / k，n <= 16 适合状态压缩 DP。
// 先预处理所有恰好包含 m 个元素且元素互不相同的子集掩码 i，记录其不兼容性 g[i] = max - min。
// 设 f[i] 表示已划分元素集合为 i 时的最小不兼容性和；枚举未选且值互不重复的候选集合 mask，遍历其子集 j 若 g[j] 有效则转移 f[i | j] = min(f[i | j], f[i] + g[j])。
//
// 【图示推演】
// 以 nums = [1, 2, 1, 4], k = 2 (m = 2) 为例：
//   合法子集 g：0011(1,2)->1, 1001(1,4)->3, 0110(2,1)->1, 1100(1,4)->3, 1010(2,4)->2
//   f[0000] = 0 -> 枚举子集转移得 f[0011]=1, f[1001]=3 等
//   由 f[0011]=1 加上补集 1100(g=3) -> f[1111] = min(..., 1+3) = 4
//
// 【复杂度分析】
// 时间复杂度：O(3^n)，枚举状态及其补集的子集总计 O(3^n)。
// 空间复杂度：O(2^n)，状态数组 f 与预处理数组 g 均为 2^n。
// ============================================================================

func minimumIncompatibility(nums []int, k int) int {
	n := len(nums)
	m := n / k
	const inf = 1 << 30
	f := make([]int, 1<<n)
	g := make([]int, 1<<n)
	for i := range g {
		f[i] = inf
		g[i] = -1
	}
	for i := 1; i < 1<<n; i++ {
		// 仅预处理元素个数恰好为 m 的子集
		if bits.OnesCount(uint(i)) != m {
			continue
		}
		s := map[int]struct{}{}
		mi, mx := 20, 0
		for j, x := range nums {
			if i>>j&1 == 1 {
				if _, ok := s[x]; ok {
					break
				}
				s[x] = struct{}{}
				mi = min(mi, x)
				mx = max(mx, x)
			}
		}
		if len(s) == m {
			// 记录无重复元素的合法子集不兼容性
			g[i] = mx - mi
		}
	}
	f[0] = 0
	for i := 0; i < 1<<n; i++ {
		if f[i] == inf {
			continue
		}
		s := map[int]struct{}{}
		mask := 0
		for j, x := range nums {
			// 收集未选且值互异的元素掩码 mask
			if _, ok := s[x]; !ok && i>>j&1 == 0 {
				s[x] = struct{}{}
				mask |= 1 << j
			}
		}
		if len(s) < m {
			continue
		}
		// 枚举 mask 的子集 j 完成 DP 转移
		for j := mask; j > 0; j = (j - 1) & mask {
			if g[j] != -1 {
				f[i|j] = min(f[i|j], f[i]+g[j])
			}
		}
	}
	if f[1<<n-1] == inf {
		return -1
	}
	return f[1<<n-1]
}