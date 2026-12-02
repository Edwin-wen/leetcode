// ============================================================================
// 638. 大礼包 - 方法一：状态压缩 + 记忆化搜索
//
// 【算法思路】
// 物品种类 n <= 6 且每种需求至多 10 件，因此可用 4 个二进制位编码一种物品的剩余需求量，整个购物清单压缩为一个不超过 24 位的整数 mask。
// 定义 dfs(cur) 返回满足剩余清单 cur 的最低花费：先计算全部按单品原价购买的花费作为基准，再遍历每个大礼包，若该礼包内每种物品均不超过当前剩余需求，则扣除对应位段得到 nxt 并递归转移，同时用哈希表记忆化每个状态。
//
// 【图示推演】
// price = [2, 5], special = [[3,0,5], [1,2,10]], needs = [3, 2]
//   压缩编码 (每项4位): needs=[3,2] -> mask = (2 << 4) | 3 = 0x23
//   dfs(0x23):
//     原价直接买: 3*2 + 2*5 = 16
//     用礼包1 [3,0,5]: 剩 [0,2] -> 5 + dfs(0x20) = 5 + 10 = 15
//     用礼包2 [1,2,10]: 剩 [2,0] -> 10 + dfs(0x02) = 10 + 4 = 14 (最优)
//
// 【复杂度分析】
// 时间复杂度 O(n * k * m^n)，空间复杂度 O(m^n)，其中 n <= 6 为物品种数，k 为大礼包数，m <= 11 为每种需求的状态数。
// ============================================================================

func shoppingOffers(price []int, special [][]int, needs []int) int {
	const bits = 4
	n := len(needs)
	f := make(map[int]int)
	mask := 0
	// 每 4 位存放一种物品需求，将初始购物清单编码为 mask
	for i, need := range needs {
		mask |= need << (i * bits)
	}

	var dfs func(int) int
	dfs = func(cur int) int {
		// 查表命中已计算状态则直接返回
		if v, ok := f[cur]; ok {
			return v
		}
		ans := 0
		// 先算出不使用任何大礼包时的原价总花费
		for i := 0; i < n; i++ {
			ans += price[i] * ((cur >> (i * bits)) & 0xf)
		}
		for _, offer := range special {
			nxt := cur
			ok := true
			for j := 0; j < n; j++ {
				// 若礼包某项物品超出当前需求（不允许超买），则跳过该礼包
				if ((cur >> (j * bits)) & 0xf) < offer[j] {
					ok = false
					break
				}
				nxt -= offer[j] << (j * bits)
			}
			if ok {
				// 尝试购买该大礼包并递归求解新状态 nxt
				ans = min(ans, offer[n]+dfs(nxt))
			}
		}
		f[cur] = ans
		return ans
	}

	return dfs(mask)
}