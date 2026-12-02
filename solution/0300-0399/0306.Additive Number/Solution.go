// ============================================================================
// 306. 累加数 - 方法一：枚举前两个加数 + DFS 验证后续串
//
// 【算法思路】
// 累加序列从第 3 项起每一项都等于前两项之和，因此只要确定了前两个数 a 和 b 的切分位置，整条序列的后续拆分方式就完全确定了。
// 用两重循环枚举第一个数的结束下标 i 与第二个数的结束下标 j：若某段长度大于 1 且以 '0' 开头，则因禁止前导零而跳过或提前终止（C++╱Go╱Java 同时限制每段不超过 18 位以防 64 位整数溢出）。
// 随后调用 dfs(a, b, rest) 递归检验剩余字符串 rest：若 rest 为空说明全部匹配成功；否则若 a + b > 0 且 rest 首字符为 '0' 则失败；枚举前缀长度检查是否等于 a + b，匹配则滚动递归 dfs(b, a + b, rest[i:])。
//
// 【图示推演】
// 示例：num = 「199100199」
// 枚举 i=1 (a=1), j=3 (b=99), rest=「100199」
//   dfs(1, 99, 「100199」): a+b=100 匹配前缀「100」
//     dfs(99, 100, 「199」): a+b=199 匹配前缀「199」
//       dfs(100, 199, 「」): 空串 -> 返回 true
//
// 【复杂度分析】
// - 时间复杂度：O(n^3)，枚举前两个数有 O(n^2) 种划分，每种划分的后续验证链长总计为 O(n)。
// - 空间复杂度：O(n)，递归栈深度与子串切片占用线性空间。
// ============================================================================

func isAdditiveNumber(num string) bool {
	n := len(num)
	var dfs func(a, b int64, num string) bool
	dfs = func(a, b int64, num string) bool {
		if num == "" {
			return true
		}
		// 若期望的下一项大于 0，则剩余字符串首字符不能是 '0'
		if a+b > 0 && num[0] == '0' {
			return false
		}
		// 限制单段最长 18 位以安全解析为 int64，匹配 a + b 后递归验证
		for i := 1; i < min(len(num)+1, 19); i++ {
			c, _ := strconv.ParseInt(num[:i], 10, 64)
			if a+b == c {
				if dfs(b, c, num[i:]) {
					return true
				}
			}
		}
		return false
	}
	for i := 1; i < min(n-1, 19); i++ {
		for j := i + 1; j < min(n, i+19); j++ {
			// 第一个数与第二个数均不允许存在多位数前导零
			if i > 1 && num[0] == '0' {
				break
			}
			if j-i > 1 && num[i] == '0' {
				continue
			}
			a, _ := strconv.ParseInt(num[:i], 10, 64)
			b, _ := strconv.ParseInt(num[i:j], 10, 64)
			// 固定前两个数 a、b 后递归验证剩余后缀
			if dfs(a, b, num[j:]) {
				return true
			}
		}
	}
	return false
}