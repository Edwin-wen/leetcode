// ============================================================================
// 564. 寻找最近的回文数 - 方法一：构造候选回文数
//
// 【题目描述】
// 给定一个表示整数的字符串 n ，返回与它最近的回文整数（不包括自身）。如果不止一个，返回较小的那个。
//
// “最近的”定义为两个整数差的绝对值最小。
//
// 示例 1:
//
// 输入: n = "123"
// 输出: "121"
//
// 示例 2:
//
// 输入: n = "1"
// 输出: "0"
// 解释: 0 和 2是最近的回文，但我们返回最小的，也就是 0。
//
// 提示:
//
// - 1 <= n.length <= 18
//
// - n 只由数字组成
//
// - n 不含前导 0
//
// - n 代表在 [1, 10^18 - 1] 范围内的整数
//
// 【算法思路】
// 与长度为 l 的整数 x 最近的回文数只可能来自五类候选：位数退化边界 10^(l-1)-1、进位边界 10^l+1，
// 以及将原数前半部分 left（含中间位）分别加 -1、0、+1 后按长度奇偶镜像拼接得到的回文数。
// 剔除原数本身后，按与 x 的绝对差最小、差值相同时数值更小的规则选出最优候选。
//
// 【图示推演】
//   例 n = 「123」 (l=3, left=12):
//   边界候选: 10^2 - 1 = 99,  10^3 + 1 = 1001
//   前缀 +-1 镜像: 11 -> 111,  12 -> 121,  13 -> 131
//   候选集 {99, 111, 121, 131, 1001} 剔除 123 后距 123 最近为 121。
//
// 【复杂度分析】
// 时间复杂度 O(l)，空间复杂度 O(l)，其中 l 为字符串 n 的长度。
//
// 【语言实现说明】
// 使用 math/big 中的 big.Int 处理至多 18 位及进位后的高精度整数运算。
// ============================================================================

func nearestPalindromic(n string) string {
	x := new(big.Int)
	x.SetString(n, 10)
	l := len(n)
	ten := big.NewInt(10)
	base := new(big.Int).Exp(ten, big.NewInt(int64(l-1)), nil)
	// 预置 10^(l-1)-1 与 10^l+1 两个跨位数回文边界候选
	res := []*big.Int{
		new(big.Int).Sub(new(big.Int).Set(base), big.NewInt(1)),
		new(big.Int).Add(new(big.Int).Mul(new(big.Int).Set(base), ten), big.NewInt(1)),
	}
	left := new(big.Int)
	left.SetString(n[:(l+1)/2], 10)
	// 枚举前半段 left + d (d in {-1,0,1}) 并镜像翻转低位拼出完整回文数
	for d := int64(-1); d <= 1; d++ {
		i := new(big.Int).Add(left, big.NewInt(d))
		j := new(big.Int).Set(i)
		if l&1 == 1 {
			j.Quo(j, ten)
		}
		for j.Sign() > 0 {
			i.Mul(i, ten)
			i.Add(i, new(big.Int).Mod(j, ten))
			j.Quo(j, ten)
		}
		res = append(res, i)
	}
	var ans *big.Int
	for _, t := range res {
		// 跳过原数本身，按距离更近或距离相同数值更小的规则更新 ans
		if t.Cmp(x) == 0 {
			continue
		}
		dist := new(big.Int).Abs(new(big.Int).Sub(t, x))
		if ans == nil {
			ans = new(big.Int).Set(t)
			continue
		}
		best := new(big.Int).Abs(new(big.Int).Sub(ans, x))
		if dist.Cmp(best) < 0 || (dist.Cmp(best) == 0 && t.Cmp(ans) < 0) {
			ans = new(big.Int).Set(t)
		}
	}
	return ans.String()
}
