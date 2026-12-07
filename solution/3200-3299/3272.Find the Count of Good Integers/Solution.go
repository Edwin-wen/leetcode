// ============================================================================
// 3272. 统计好整数的数目 - 方法一：枚举 + 组合数学
// 【算法思路】
// 长度为 n 的回文数由其前半部分（长度为 ceil(n/2)）唯一决定，枚举范围 [base, 10*base)（其中 base = 10^((n-1)//2)），反转拼接（n 为奇数时跳过中间重复位）即得全部无前导零的 n 位回文数。
// 若该回文数能被 k 整除，则将其各位数字排序成规范串 t 存入集合 vis 去重；对每个未统计过的数位多重集合，用组合公式 (n - cnt[0]) * (n - 1)! / (cnt[0]! * ... * cnt[9]!) 计算无前导零的不同排列数并累加。
// 【图示推演】
// 以 n = 3, k = 5 为例，base = 10，枚举前半 i ∈ [10, 99]：
// i = 51 -> 回文 「515」，515 % 5 == 0 -> 排序串 「155」
// 数位计数 cnt[1]=1, cnt[5]=2, cnt[0]=0 -> 排列数 = (3-0)*2! / (1!*2!) = 3（155,515,551）
// 遍历全部 k 回文数并按排序串去重累加，共得 27 个好整数。
// 【复杂度分析】
// 时间复杂度 O(10^m * n log n)，空间复杂度 O(10^m * n)，其中 m = floor((n - 1) / 2)。
// ============================================================================

func factorial(n int) []int64 {
	fac := make([]int64, n+1)
	fac[0] = 1
	for i := 1; i <= n; i++ {
		fac[i] = fac[i-1] * int64(i)
	}
	return fac
}

func countGoodIntegers(n int, k int) (ans int64) {
	fac := factorial(n)
	vis := make(map[string]bool)
	base := int(math.Pow(10, float64((n-1)/2)))

	for i := base; i < base*10; i++ {
		s := strconv.Itoa(i)
		rev := reverseString(s)
		// 拼接反转串生成长度为 n 的回文数
		s += rev[n%2:]
		num, _ := strconv.ParseInt(s, 10, 64)
		if num%int64(k) != 0 {
			continue
		}
		bs := []byte(s)
		slices.Sort(bs)
		t := string(bs)

		// 以排序后的数字串为键去重，确保同一多重集合只计算一次
		if vis[t] {
			continue
		}
		vis[t] = true
		cnt := make([]int, 10)
		for _, c := range t {
			cnt[c-'0']++
		}
		// 计算不含前导零的多重集排列数 (n - cnt[0]) * (n-1)! / Π(cnt[d]!)
		res := (int64(n) - int64(cnt[0])) * fac[n-1]
		for _, x := range cnt {
			res /= fac[x]
		}
		ans += res
	}

	return
}

func reverseString(s string) string {
	t := []byte(s)
	for i, j := 0, len(t)-1; i < j; i, j = i+1, j-1 {
		t[i], t[j] = t[j], t[i]
	}
	return string(t)
}
