// ============================================================================
// 3913. 按频率对元音排序 - 方法一：计数 + 自定义排序
// 【算法思路】
// 仅需重排元音且辅音原位不动，同频元音保持首次出现的相对顺序。
// 第一遍扫描统计各元音出现频次 cnt，并将首次出现的元音依次存入列表 vowels；按频次降序对 vowels 排序后，第二遍扫描将原元音位置依次替换为当前指针指向的元音，频次耗尽则指针右移。
// 【图示推演】
// 以 s = 「leetcode」 为例：
// 第 1 遍扫描: 元音首次出现顺序 vowels = ['e', 'o']，频次 cnt = {'e': 3, 'o': 1}
// 按频次降序排序: vowels = ['e', 'o']
// 第 2 遍回填元音位(下标 1,2,5,7): 依次填入 'e', 'e', 'e', 'o'
// 最终结果: 「leetcedo」
// 【复杂度分析】
// 时间复杂度：O(n + |Sigma| log |Sigma|)，其中 |Sigma| <= 5 为元音种类数，整体为 O(n)。
// 空间复杂度：O(n)，用于构造结果字符串。
// ============================================================================

func sortVowels(s string) string {
	st := map[rune]bool{'a': true, 'e': true, 'i': true, 'o': true, 'u': true}
	var vowels []rune
	cnt := make(map[rune]int)
	for _, c := range s {
		if !st[c] {
			continue
		}
		// 按首次出现顺序记录元音，并统计各元音频次
		if _, ok := cnt[c]; !ok {
			vowels = append(vowels, c)
		}
		cnt[c]++
	}
	// 按出现频次降序排序元音种类
	sort.Slice(vowels, func(i, j int) bool {
		return cnt[vowels[i]] > cnt[vowels[j]]
	})
	ans := []rune(s)
	i := 0
	for k, c := range s {
		if !st[c] {
			continue
		}
		char := vowels[i]
		ans[k] = char
		cnt[char]--
		// 当前元音频次耗尽后，指针移向下一个元音
		if cnt[char] == 0 {
			i++
		}
	}
	return string(ans)
}
