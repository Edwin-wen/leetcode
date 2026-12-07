// ============================================================================
// 3655. 区间乘法查询后的异或 II - 方法一：根号分治 + 乘法差分
// 【算法思路】
// 设阈值 B = floor(sqrt(n)) + 1，对查询按步长 k 根号分治：当 k > B 时，单次查询最多涉及 n / B = O(sqrt(n)) 个元素，直接暴力模拟更新。
// 当 k <= B 时，同一 (k, res = l % k) 对应的下标构成等差数列，在离散位置 t1 = (l - res) / k 处记录乘 v 事件，在 t2 + 1 处记录乘 v 的模逆元（费马小定理快速幂）事件形成乘法差分；最后对每个 (k, res) 排序合并同位置事件，扫描等差数列将前缀乘积施加到 nums，最后求全数组异或和。
// 【图示推演】
// 根号分治（B = sqrt(n) + 1）：
//   k > B  -> 直接步长 k 暴力乘 v，单次 O(sqrt(n))
//   k <= B -> 按 (k, res=l%k) 写入乘法差分事件：(t1, *v) 与 (t2+1, *inv(v))
//   合并排序后扫等差数列 idx = res + t*k，维护前缀积 cur 更新 nums[idx]，最后求异或
// 【复杂度分析】
// 时间复杂度：O((n + q) * sqrt(n) + q log q)，其中 n 为数组长度、q 为查询数；空间复杂度：O(n + q)。
// ============================================================================

func xorAfterQueries(nums []int, queries [][]int) int {
	const mod = 1_000_000_007
	n := len(nums)
	// 设定根号分治阈值 B = sqrt(n) + 1
	B := int(math.Sqrt(float64(n))) + 1
	events := make([][][][2]int, B+1)
	for k := 1; k <= B; k++ {
		events[k] = make([][][2]int, k)
	}
	qpow := func(a, e int) int {
		res := 1
		a %= mod
		for ; e > 0; e >>= 1 {
			if e&1 == 1 {
				res = res * a % mod
			}
			a = a * a % mod
		}
		return res
	}
	for _, q := range queries {
		l, r, k, v := q[0], q[1], q[2], q[3]
		// 大步长 k > B 直接暴力模拟，单次至多操作 O(sqrt(n)) 个元素
		if k > B {
			for idx := l; idx <= r; idx += k {
				nums[idx] = nums[idx] * v % mod
			}
		} else {
			res := l % k
			t1 := (l - res) / k
			t2 := (r - res) / k
			events[k][res] = append(events[k][res], [2]int{t1, v})
			if t2+1 <= (n-1-res)/k {
				// 小步长在右端之后乘以 v 的模逆元，构成区间乘法差分
				events[k][res] = append(events[k][res], [2]int{t2 + 1, qpow(v, mod-2)})
			}
		}
	}
	for k := 1; k <= B; k++ {
		for res := 0; res < k; res++ {
			ev := events[k][res]
			if len(ev) == 0 {
				continue
			}
			sort.Slice(ev, func(i, j int) bool { return ev[i][0] < ev[j][0] })
			comp := make([][2]int, 0, len(ev))
			for _, p := range ev {
				if len(comp) > 0 && comp[len(comp)-1][0] == p[0] {
					comp[len(comp)-1][1] = comp[len(comp)-1][1] * p[1] % mod
				} else {
					comp = append(comp, p)
				}
			}
			cur, ptr, t := 1, 0, 0
			for idx := res; idx < n; idx, t = idx+k, t+1 {
				// 沿等差数列扫描并维护前缀乘积 cur，批量更新 nums[idx]
				for ptr < len(comp) && comp[ptr][0] == t {
					cur = cur * comp[ptr][1] % mod
					ptr++
				}
				nums[idx] = nums[idx] * cur % mod
			}
		}
	}
	xr := 0
	for _, x := range nums {
		xr ^= x
	}
	return xr
}
