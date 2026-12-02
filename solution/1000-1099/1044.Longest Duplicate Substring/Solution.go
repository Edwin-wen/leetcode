// ============================================================================
// 1044. 最长重复子串 - 方法一：字符串哈希 + 二分查找
//
// 【算法思路】
// 若存在长度为 L 的重复子串，则必存在更短的重复子串，因此答案长度具有单调性，可对子串长度进行二分查找。
// 预处理前缀多项式哈希数组 h 与基数幂数组 p（base = 131），即可在 O(1) 时间内计算任意定长子串的哈希值；check(len) 用哈希集合检测是否存在重复的定长子串，二分逼近最大合法长度。
//
// 【图示推演】
// 示例：s = 「banana」, n = 6, 二分范围 [0, 6]
// mid=3: 子串哈希 {「ban」, 「ana」, 「nan」, 「ana」} -> 命中 「ana」 -> left=3, ans=「ana」
// mid=5: 无重复 -> right=4
// mid=4: 无重复 -> right=3 => 循环结束，返回 「ana」
//
// 【复杂度分析】
// - 时间复杂度：O(n log n)，其中 n 为字符串长度，二分 O(log n) 次，每次线性扫描哈希 O(n)。
// - 空间复杂度：O(n)，用于存储前缀哈希数组、幂数组及哈希集合。
// ============================================================================

func longestDupSubstring(s string) string {
	base, n := 131, len(s)
	p := make([]int64, n+10)
	h := make([]int64, n+10)
	p[0] = 1
	for i := 0; i < n; i++ {
		p[i+1] = p[i] * int64(base)
		// 预处理 base 的幂次与前缀哈希数组
		h[i+1] = h[i]*int64(base) + int64(s[i])
	}
	check := func(l int) string {
		vis := make(map[int64]bool)
		for i := 1; i+l-1 <= n; i++ {
			j := i + l - 1
			// O(1) 计算子串 s[i-1..j-1] 的多项式哈希值并判重
			t := h[j] - h[i-1]*p[j-i+1]
			if vis[t] {
				return s[i-1 : j]
			}
			vis[t] = true
		}
		return ""
	}
	left, right := 0, n
	ans := ""
	for left < right {
		// 向上取整二分最大重复子串长度
		mid := (left + right + 1) >> 1
		t := check(mid)
		if len(t) > 0 {
			left = mid
			ans = t
		} else {
			right = mid - 1
		}
	}
	return ans
}