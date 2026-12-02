// ============================================================================
// 1433. 检查一个字符串是否可以打破另一个字符串 - 方法一：排序 + 贪心比较
// 【算法思路】
// 若存在 s1 的某个排列能打破 s2 的某个排列，由贪心交换论证可知，将两字符串各自升序排序后逐位比较必然也能满足。
// 分别对 s1 和 s2 按字典序升序排序，检查是否对所有下标 i 都有 s1[i] >= s2[i]，或者对所有 i 都有 s2[i] >= s1[i]。
// 【图示推演】
// s1 = 「abc」, s2 = 「xya」
// 升序排序后：cs1 = ['a', 'b', 'c'], cs2 = ['a', 'x', 'y']
// 逐位比较 cs2 >= cs1：'a'>='a', 'x'>='b', 'y'>='c' -> 全部成立，返回 true
// 【复杂度分析】
// 时间复杂度 O(n log n)，空间复杂度 O(n) 或 O(log n)（取决于排序实现与语言特性）。
// ============================================================================

func checkIfCanBreak(s1 string, s2 string) bool {
	cs1 := []byte(s1)
	cs2 := []byte(s2)
	// 将两个字节切片分别升序排序
	sort.Slice(cs1, func(i, j int) bool { return cs1[i] < cs1[j] })
	sort.Slice(cs2, func(i, j int) bool { return cs2[i] < cs2[j] })
	check := func(cs1, cs2 []byte) bool {
		for i := range cs1 {
			// 逐位检查是否存在 cs1[i] < cs2[i] 的反例
			if cs1[i] < cs2[i] {
				return false
			}
		}
		return true
	}
	// 任一方向满足逐位不小于即返回 true
	return check(cs1, cs2) || check(cs2, cs1)
}