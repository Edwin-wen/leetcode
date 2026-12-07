// ============================================================================
// 3606. 优惠券校验器 - 方法一：模拟
//
// 【算法思路】
// 用哈希集合保存四个合法业务类别：electronics、grocery、pharmacy、restaurant（恰好按字典序排列）。
// 遍历所有优惠券，筛选同时满足 isActive[i] 为真、业务类别合法、且 code[i] 非空且仅含字母数字或下划线的下标加入 idx。
// 对有效下标按 (businessLine[i], code[i]) 升序排序，最后依次取出对应的 code[i] 返回。
//
// 【图示推演】
// 以 code = [「SAVE20」,「」,「PHARMA5」,「SAVE@20」] 为例：
// i=0: 激活+restaurant+合法字符 -> 有效
// i=1: code 为空 -> 无效；i=3: 含 '@' -> 无效
// i=2: 激活+pharmacy+合法字符 -> 有效
// 按 (businessLine, code) 排序：pharmacy < restaurant -> [「PHARMA5」, 「SAVE20」]
//
// 【复杂度分析】
// 时间复杂度 O(n log n + L)，空间复杂度 O(n)，其中 n 为优惠券数，L 为字符串总长。
// ============================================================================

func validateCoupons(code []string, businessLine []string, isActive []bool) []string {
	idx := []int{}
	bs := map[string]struct{}{
		"electronics": {},
		"grocery":     {},
		"pharmacy":    {},
		"restaurant":  {},
	}

	check := func(s string) bool {
		if len(s) == 0 {
			return false
		}
		for _, c := range s {
			// 校验标识符仅包含字母、数字或下划线
			if !unicode.IsLetter(c) && !unicode.IsDigit(c) && c != '_' {
				return false
			}
		}
		return true
	}

	for i := range code {
		if isActive[i] {
			// 同时校验激活状态、合法业务类别及标识符字符合法性
			if _, ok := bs[businessLine[i]]; ok && check(code[i]) {
				idx = append(idx, i)
			}
		}
	}

	// 按业务类别升序、标识符字典序升序对有效下标排序
	sort.Slice(idx, func(i, j int) bool {
		if businessLine[idx[i]] != businessLine[idx[j]] {
			return businessLine[idx[i]] < businessLine[idx[j]]
		}
		return code[idx[i]] < code[idx[j]]
	})

	ans := make([]string, 0, len(idx))
	for _, i := range idx {
		ans = append(ans, code[i])
	}
	return ans
}
