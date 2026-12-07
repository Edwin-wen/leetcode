// ============================================================================
// 3799. 单词方块 II - 方法一：排序 + 枚举
// 【算法思路】
// 由于单词数量 n 很小（n <= 15），先将 words 按字典序升序排序，再通过四重循环依次枚举互不相同的下标 (i, j, k, h) 分别作为 (top, left, right, bottom)。
// 对每组四元组检查四个角是否匹配：top[0]==left[0]、top[3]==right[0]、bottom[0]==left[3]、bottom[3]==right[3]。
// 因为 words 已排序且按 (i, j, k, h) 字典序递增枚举，收集到的所有合法四元组天然满足字典序升序。
// 【图示推演】
// 以 top=「able」, left=「area」, right=「echo」, bottom=「also」 为例：
//   a b l e  (top)
//   r     c
//   e     h
//   a l s o  (bottom)
// 四角校验: top[0]==left[0]('a'), top[3]==right[0]('e'), bottom[0]==left[3]('a'), bottom[3]==right[3]('o') -> 合法
// 【复杂度分析】
// 时间复杂度：O(n^4)，排序耗时 O(n log n)，四重循环枚举四元组为 O(n^4)。
// 空间复杂度：O(1)（不计返回结果数组所占空间）。
// ============================================================================

func wordSquares(words []string) [][]string {
	// 按字典序排序单词，确保结果天然升序
	sort.Strings(words)
	n := len(words)
	ans := [][]string{}

	// 四重循环枚举互不相同的 (top, left, right, bottom)
	for i := 0; i < n; i++ {
		top := words[i]
		for j := 0; j < n; j++ {
			if j != i {
				left := words[j]
				for k := 0; k < n; k++ {
					if k != j && k != i {
						right := words[k]
						for h := 0; h < n; h++ {
							if h != k && h != j && h != i {
								bottom := words[h]
								// 检查四个顶点位置的字符是否匹配
								if top[0] == left[0] &&
									top[3] == right[0] &&
									bottom[0] == left[3] &&
									bottom[3] == right[3] {
									ans = append(ans, []string{top, left, right, bottom})
								}
							}
						}
					}
				}
			}
		}
	}
	return ans
}
