// ============================================================================
// 187. 重复的DNA序列 - 方法二：Rabin-Karp 滚动哈希
//
// 【题目描述】
// DNA序列 由一系列核苷酸组成，缩写为 'A', 'C', 'G' 和 'T'.。
//
// - 例如，"ACGAATTCCG" 是一个 DNA序列 。
//
// 在研究 DNA 时，识别 DNA 中的重复序列非常有用。
//
// 给定一个表示 DNA序列 的字符串 s ，返回所有在 DNA 分子中出现不止一次的 长度为 10 的序列(子字符串)。你可以按 任意顺序 返回答案。
//
// 示例 1：
//
// 输入：s = "AAAAACCCCCAAAAACCCCCCAAAAAGGGTTT"
// 输出：["AAAAACCCCC","CCCCCAAAAA"]
//
// 示例 2：
//
// 输入：s = "AAAAAAAAAAAAA"
// 输出：["AAAAAAAAAA"]
//
// 提示：
//
// - 0 <= s.length <= 10^5
//
// - s[i]=='A'、'C'、'G' or 'T'
//
// 【算法思路】
// 字母表仅有 {A, C, G, T} 四种字符，可映射为四进制数字 {0, 1, 2, 3}，从而把长度为 10 的子串无碰撞地编码为一个 4^10 范围内的整数（仅占 20 位）。
// 滑动窗口向右移动一位时，先将当前哈希值减去最左侧移出字符的权重（char * 4^9），再乘以 4 并加上右侧新进入字符的编码，即可在 O(1) 时间内更新窗口哈希。
// 利用哈希表统计整数哈希的出现次数，当某哈希值第 2 次出现时截取对应子串加入答案。
//
// 【图示推演】
// 编码：A=0, C=1, G=2, T=3，multi = 4^9
// 窗口 [0..9]：sha = sum(code[s[i]] * 4^(9-i)) -> 统计 cnt[sha]
// 窗口右移至 [1..10]：
//   sha <- (sha - code[s[0]] * 4^9) * 4 + code[s[10]]（O(1) 增量维护）
//   若 cnt[sha] == 2 则加入 s[left:right+1]
//
// 【复杂度分析】
// - 时间复杂度：O(n)，每个字符进出窗口各一次，滚动哈希更新为 O(1)（n 为字符串长度）。
// - 空间复杂度：O(n)，哈希表最多存储 O(n) 个整数键。
// ============================================================================

func findRepeatedDnaSequences(s string) []string {
	hashCode := map[byte]int{'A': 0, 'C': 1, 'G': 2, 'T': 3}
	ans, cnt, left, right := []string{}, map[int]int{}, 0, 0

	// multi = 4^9 为长度为 10 的四进制窗口中最高位（最左字符）的权重
	sha, multi := 0, int(math.Pow(4, 9))
	for ; right < len(s); right++ {
		// 右端字符滑入窗口，整体左移一位四进制（乘 4）并加上新字符编码
		sha = sha*4 + hashCode[s[right]]
		if right-left+1 < 10 {
			continue
		}
		// 窗口满 10 个字符后记录该无碰撞整数哈希的出现次数
		cnt[sha]++
		if cnt[sha] == 2 {
			ans = append(ans, s[left:right+1])
		}
		// 窗口左端收缩：减去最左字符贡献 multi*hashCode[s[left]]，准备下一轮右移
		sha, left = sha-multi*hashCode[s[left]], left+1
	}
	return ans
}