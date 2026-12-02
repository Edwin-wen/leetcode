// ============================================================================
// 555. 分割连接字符串 - 方法一：贪心反转 + 枚举切分串与切点
//
// 【算法思路】
// 所有字符串依次首尾相接成环，再从某处切开拉直。对于最终没有被切刀划开的其余所有完整字符串，为了使整个结果字符串字典序最大，每个字符串都应该事先取「原串与反转串中字典序更大的那一个」。
// 而切点恰好落在其中的那个字符串 strs[i] 则无法直接贪心决定方向（因为它的后半段在最前面、前半段在最末尾），因此需同时考虑 strs[i] 保持当前方向与再次反转两种情况。
// 先将每个 strs[i] 贪心更新为 max(s, reverse(s))；再枚举被切开的串 i（其余串按环状拼接为 t = strs[i+1:] + strs[:i]），以及串内的每个切分下标 j，取 a + t + b 与 reverse(b) + t + reverse(a) 的最大值。
//
// 【图示推演】
// 示例：strs = [「abc」, 「xyz」]
// 第 1 步各自取最大字典序方向：strs 变为 [「cba」, 「zyx」]
// 第 2 步枚举切点：
//   切在 i=1 「zyx」、j=0 (a=「zyx」, b=「」), t=「cba」 -> 「zyxcba」
//   其余切法如 「xyzcba」 等字典序均更小 -> 最终返回 「zyxcba」
//
// 【复杂度分析】
// - 时间复杂度：O(L^2)，其中 L 为所有字符串的总长度，枚举总计 L 个切分位置，每次拼接与比较耗时 O(L)。
// - 空间复杂度：O(L)，用于存储拼接后的中间字符串 t 和候选结果串。
// ============================================================================

func splitLoopedString(strs []string) (ans string) {
	for i, s := range strs {
		// 贪心预处理：把每个串替换为原串与反转串中的字典序较大者
		t := reverse(s)
		if s < t {
			strs[i] = t
		}
	}
	for i, s := range strs {
		sb := &strings.Builder{}
		// 顺次拼接环形中位于 strs[i] 之后的其余完整串
		for _, w := range strs[i+1:] {
			sb.WriteString(w)
		}
		for _, w := range strs[:i] {
			sb.WriteString(w)
		}
		t := sb.String()
		for j := 0; j < len(s); j++ {
			a, b := s[j:], s[0:j]
			// 在当前串切点 j 处比较正序与整串反转两种拼接方案
			cur := a + t + b
			if ans < cur {
				ans = cur
			}
			cur = reverse(b) + t + reverse(a)
			if ans < cur {
				ans = cur
			}
		}
	}
	return ans
}

func reverse(s string) string {
	t := []byte(s)
	for i, j := 0, len(t)-1; i < j; i, j = i+1, j-1 {
		t[i], t[j] = t[j], t[i]
	}
	return string(t)
}