// ============================================================================
// 3801. 合并有序列表的最小成本 - 方法一：状态压缩动态规划
// 【算法思路】
// 任意子集 i 合并后的总长度 cnt[i] 和左中位数 med[i] 仅由子集本身决定，与合并顺序无关。
// 先收集所有去重排序后的候选值 vals；对每个非空子集 i，通过二分 vals 并在各有序列表中用 upper_bound 统计 <= vals[mid] 的元素总数，求出第 (cnt[i] + 1) / 2 小的元素即 med[i]。
// 定义 f[i] 表示将子集 i 合并为一个列表的最小代价：单元素集合 f[i] = 0；否则枚举 i 的非空真子集 j（令 k = i ^ j，取 j <= k 去重），状态转移为 f[i] = min(f[j] + f[k] + |med[j] - med[k]|) + cnt[i]。
// 【图示推演】
// 以 lists = [[1,3,5], [2,4], [6,7,8]] 为例（二进制位 0, 1, 2）：
// 单集: f[001]=0(med=3), f[010]=0(med=2), f[100]=0(med=7)
// 合并 {0,1} -> f[011] = 0 + 0 + |3-2| + 5 = 6, med[011] = 3
// 合并 {0,1} 与 {2} -> f[111] = f[011] + f[100] + |3-7| + 8 = 6 + 0 + 4 + 8 = 18
// 【复杂度分析】
// 时间复杂度：O(3^n + 2^n * n * log V * log L)，其中 n <= 12 为列表数，V 为不同元素个数，L 为单列表最大长度。
// 空间复杂度：O(2^n + V)，用于存储子集长度、中位数与 DP 数组。
// ============================================================================

func minMergeCost(lists [][]int) int64 {
	n := len(lists)
	set := map[int]struct{}{}
	for _, v := range lists {
		for _, x := range v {
			set[x] = struct{}{}
		}
	}
	vals := make([]int, 0, len(set))
	for x := range set {
		vals = append(vals, x)
	}
	sort.Ints(vals)

	cnt := make([]int, 1<<n)
	med := make([]int, 1<<n)
	for i := 1; i < 1<<n; i++ {
		for j, v := range lists {
			if i>>j&1 == 1 {
				cnt[i] += len(v)
			}
		}
		need := (cnt[i] + 1) / 2
		l, r := 0, len(vals)-1
		// 在去重有序数组 vals 上二分定位子集 i 的左中位数
		for l < r {
			mid := (l + r) >> 1
			le := 0
			for b := i; b > 0; b &= b - 1 {
				id := bits.TrailingZeros(uint(b))
				// 统计各列表中不超过 vals[mid] 的元素总数
				le += sort.Search(len(lists[id]), func(p int) bool { return lists[id][p] > vals[mid] })
				if le >= need {
					break
				}
			}
			if le >= need {
				r = mid
			} else {
				l = mid + 1
			}
		}
		med[i] = vals[l]
	}

	f := make([]int64, 1<<n)
	for i := range f {
		f[i] = 1e18
	}
	for i := 1; i < 1<<n; i++ {
		if bits.OnesCount(uint(i)) == 1 {
			f[i] = 0
			continue
		}
		// 枚举子集 i 的真子集拆分 (j, k) 更新最小合并代价
		for j := (i - 1) & i; j > 0; j = (j - 1) & i {
			k := i ^ j
			if j <= k {
				d := med[j] - med[k]
				if d < 0 {
					d = -d
				}
				f[i] = min(f[i], f[j]+f[k]+int64(d))
			}
		}
		// 加上本次合并固定的长度代价 cnt[i]
		f[i] += int64(cnt[i])
	}
	return f[1<<n-1]
}
