// ============================================================================
// 1169. 查询无效交易 - 方法一：哈希表 + 模拟
//
// 【算法思路】
// 按顺序解析每笔交易的姓名、时间、金额和城市，并以姓名为键将 (time, city, index) 三元组存入哈希表。
// 若当前交易金额大于 1000，则直接标记其下标为无效；同时遍历同名历史交易，若城市不同且时间差 <= 60，则将双方下标都加入无效集合。
// 最后遍历去重后的无效下标集合，返回对应的原始交易字符串。
//
// 【图示推演】
// transactions = [「alice,20,800,mtv」, 「alice,50,100,beijing」]
// i=0: d[「alice」]=[(20,mtv,0)], amount=800<=1000, 同组无冲突 -> idx={}
// i=1: d[「alice」]=[(20,mtv,0),(50,beijing,1)]
//      与 (20,mtv,0) 对比: beijing!=mtv 且 |50-20|=30<=60 -> idx={0, 1}
// 输出 transactions[0], transactions[1]
//
// 【复杂度分析】
// 时间复杂度 O(n^2)，最坏情况下所有交易同名且逐一两两比对；空间复杂度 O(n)，用于哈希表与下标集合。
// ============================================================================

func invalidTransactions(transactions []string) (ans []string) {
	// d 按姓名分组保存交易信息，idx 去重记录无效交易下标
	d := map[string][]tuple{}
	idx := map[int]bool{}
	for i, x := range transactions {
		e := strings.Split(x, ",")
		name := e[0]
		time, _ := strconv.Atoi(e[1])
		amount, _ := strconv.Atoi(e[2])
		city := e[3]
		d[name] = append(d[name], tuple{time, city, i})
		// 规则 1：金额大于 1000 直接标记当前交易无效
		if amount > 1000 {
			idx[i] = true
		}
		// 规则 2：比对同名交易，若城市不同且时间差 <= 60 则双方均无效
		for _, item := range d[name] {
			if city != item.city && abs(time-item.t) <= 60 {
				idx[i], idx[item.i] = true, true
			}
		}
	}
	// 汇总所有被标记的无效交易
	for i := range idx {
		ans = append(ans, transactions[i])
	}
	return
}

func abs(x int) int {
	if x < 0 {
		return -x
	}
	return x
}

type tuple struct {
	t    int
	city string
	i    int
}