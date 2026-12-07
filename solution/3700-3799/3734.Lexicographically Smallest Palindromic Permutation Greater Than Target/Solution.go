// ============================================================================
// 3734. 大于目标字符串的最小字典序回文排列 - 方法一：贪心构造
//
// 【算法思路】
// 先统计 s 中各字母频次：若奇数频次字母超过 1 个，则无法构成回文串，直接返回空串。
// 回文串由左半段（长度 halfLen = n / 2）与至多一个中心字母唯一决定。
// 先尽量让左半段匹配 target 的前 halfLen 个字符：若完全匹配且镜像后严格大于 target，直接返回。
// 否则从最长可匹配位置向前枚举分歧位 pos：在 pos 处放入严格大于 target[pos] 的最小可用字母，
// 剩余左半段字母按字典序升序填充，再镜像构造完整回文串，首个大于 target 的结果即为最优解。
//
// 【图示推演】
// 以 s = 「baba」, target = 「abba」 为例：freq = {a:2, b:2}, half = {a:1, b:1}, halfLen = 2：
// 1. 尝试完全匹配 targetHalf = 「ab」：可匹配，构造 「abba」，不严格大于 「abba」。
// 2. 从 pos = 1 向前枚举：targetHalf[1] = 'b'，无更大可用字母。
// 3. pos = 0：targetHalf[0] = 'a'，可选更大字母 'b'，剩余 'a' 升序填入得左半 「ba」，
//    镜像构造 「baab」 > 「abba」 -> 返回 「baab」。
//
// 【复杂度分析】
// 时间复杂度：O(n^2)（或 O(n * |Sigma|)），枚举分歧位并构造候选回文串。
// 空间复杂度：O(n)，用于存储候选字符串与字母频次数组。
// ============================================================================

func lexPalindromicPermutation(s string, target string) string {
	build := func(left string, middle byte, n int) string {
		b := []byte(left)
		for i, j := 0, len(b)-1; i < j; i, j = i+1, j-1 {
			b[i], b[j] = b[j], b[i]
		}
		right := string(b)
		if n%2 == 1 {
			return left + string(middle) + right
		}
		return left + right
	}

	n := len(s)
	freq := make([]int, 26)
	for i := 0; i < n; i++ {
		freq[s[i]-'a']++
	}
	odd := 0
	var middle byte
	for i, v := range freq {
		if v%2 == 1 {
			odd++
			middle = byte('a' + i)
		}
	// 奇数频次字符超过 1 个则无解
	}
	if odd > 1 {
		return ""
	}
	half := make([]int, 26)
	for i, v := range freq {
		half[i] = v / 2
	}
	halfLen := n / 2
	targetHalf := target[:halfLen]
	remaining := append([]int(nil), half...)
	matched := 0
	for i := 0; i < halfLen; i++ {
		x := int(targetHalf[i] - 'a')
		if remaining[x] == 0 {
			break
		}
		remaining[x]--
		matched++
	// 若左半段完全匹配 target 前缀且完整回文更大，直接返回
	}
	if matched == halfLen {
		cand := build(targetHalf, middle, n)
		if cand > target {
			return cand
		}
	}
	last := matched
	if matched == halfLen {
		last = halfLen - 1
	// 从右向左枚举分歧位 pos 寻找最小严格大于 target 的左半段
	}
	for pos := last; pos >= 0; pos-- {
		rem := append([]int(nil), half...)
		valid := true
		for i := 0; i < pos; i++ {
			x := int(targetHalf[i] - 'a')
			if rem[x] == 0 {
				valid = false
				break
			}
			rem[x]--
		}
		if !valid {
			continue
		}
		targetChar := int(targetHalf[pos] - 'a')
		for c := targetChar + 1; c < 26; c++ {
			if rem[c] == 0 {
				continue
			// 在 pos 处填入更大字母，其余可用字母按字典序升序补齐
			}
			left := targetHalf[:pos] + string(byte('a'+c))
			rem[c]--
			for x := 0; x < 26; x++ {
				for rem[x] > 0 {
					left += string(byte('a' + x))
					rem[x]--
				}
			}
			cand := build(left, middle, n)
			if cand > target {
				return cand
			}
			rem = append([]int(nil), half...)
			for i := 0; i < pos; i++ {
				rem[targetHalf[i]-'a']--
			}
		}
	}
	return ""
}
