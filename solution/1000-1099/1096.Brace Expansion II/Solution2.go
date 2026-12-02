// ============================================================================
// 1096. 花括号展开 II - 方法二：语法分析
//
// 【算法思路】
// 为避免方法一重复拼接并扫描后缀的开销，采用递归下降语法分析直接按文法从左到右一次求值：
// expr() 解析由逗号分隔的若干 term 并取并集；term() 解析连续小写字母或花括号子表达式 '{' expr '}' 构成的因子，并与当前集合做笛卡尔积连接。最后将顶层结果排序即可。
//
// 【图示推演】
// expression = 「a{b,c}{d,e}」
//   term() 从左到右读取因子并做笛卡尔积：
//   初始 res = {「」}
//   × 因子「a」      -> {「a」}
//   × 因子「{b,c}」  -> {「ab」, 「ac」}
//   × 因子「{d,e}」  -> {「abd」, 「abe」, 「acd」, 「ace」}
// 排序后返回有序列表。
//
// 【复杂度分析】
// 时间复杂度 O(n^2 * 3^(n/7))，空间复杂度 O(n * 3^(n/7))，其中 n 为表达式长度。
// ============================================================================

func braceExpansionII(expression string) []string {
	exp := expression
	i := 0
	var parseExpr func() map[string]struct{}
	var parseTerm func() map[string]struct{}
	// parseExpr 解析逗号分隔的多个 term 并合并结果集合
	parseExpr = func() map[string]struct{} {
		res := parseTerm()
		for i < len(exp) && exp[i] == ',' {
			i++
			for w := range parseTerm() {
				res[w] = struct{}{}
			}
		}
		return res
	}
	// parseTerm 连续读取同级因子（花括号组或连续小写字母）
	parseTerm = func() map[string]struct{} {
		res := map[string]struct{}{"": {}}
		for i < len(exp) && exp[i] != ',' && exp[i] != '}' {
			cur := map[string]struct{}{}
			if exp[i] == '{' {
				i++
				cur = parseExpr()
				i++
			} else {
				j := i + 1
				for j < len(exp) && exp[j] >= 'a' && exp[j] <= 'z' {
					j++
				}
				cur[exp[i:j]] = struct{}{}
				i = j
			}
			nxt := map[string]struct{}{}
			// 计算已有集合 res 与当前因子集合 cur 的笛卡尔积
			for a := range res {
				for b := range cur {
					nxt[a+b] = struct{}{}
				}
			}
			res = nxt
		}
		return res
	}
	all := parseExpr()
	ans := make([]string, 0, len(all))
	for w := range all {
		ans = append(ans, w)
	}
	sort.Strings(ans)
	return ans
}
