// ============================================================================
// 1093. 大样本统计 - 方法一：模拟
//
// 【算法思路】
// 样本数值范围固定在 0..255 之间但总频次很大，不能展开原数组，直接在频次数组 count 上统计即可。
// 一趟扫描即可同步得到最小值、最大值、元素总和、总个数与众数；中位数则借助辅助函数 find(i) 按累计频次定位排序后第 i 个元素。
//
// 【图示推演】
// count = [0, 1, 3, 4, 0, ...]
// 遍历 k=0..255（仅处理 count[k] > 0）：
//   k=1 (1次): mi=1, mx=1, s=1,  cnt=1, mode=1
//   k=2 (3次): mi=1, mx=2, s=7,  cnt=4, mode=2
//   k=3 (4次): mi=1, mx=3, s=19, cnt=8, mode=3 (频次4最高)
// cnt=8 为偶数 -> median = (find(4) + find(5)) / 2 = (2 + 3) / 2 = 2.5
// 返回 [1.0, 3.0, 19/8, 2.5, 3.0]
//
// 【复杂度分析】
// 时间复杂度 O(n)，空间复杂度 O(1)，其中 n = 256 为 count 数组长度。
// ============================================================================

func sampleStats(count []int) []float64 {
	// 按顺序累加 count[k]，找到累计个数首次达到 i 的数值
	find := func(i int) int {
		for k, t := 0, 0; ; k++ {
			t += count[k]
			if t >= i {
				return k
			}
		}
	}
	mi, mx := 1<<30, -1
	s, cnt, mode := 0, 0, 0
	// 单趟扫描统计最小、最大、和、样本总量及出现次数最多的众数
	for k, x := range count {
		if x > 0 {
			mi = min(mi, k)
			mx = max(mx, k)
			s += k * x
			cnt += x
			if x > count[mode] {
				mode = k
			}
		}
	}
	var median float64
	// 依据总数 cnt 奇偶性计算精确的中位数
	if cnt&1 == 1 {
		median = float64(find(cnt/2 + 1))
	} else {
		median = float64(find(cnt/2)+find(cnt/2+1)) / 2
	}
	return []float64{float64(mi), float64(mx), float64(s) / float64(cnt), median, float64(mode)}
}