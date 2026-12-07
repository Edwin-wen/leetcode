// ============================================================================
// 3031. 将单词恢复初始状态所需的最短时间 II - 方法一：枚举 + 字符串哈希
//
// 【题目描述】
// 给你一个下标从 0 开始的字符串 word 和一个整数 k 。
//
// 在每一秒，你必须执行以下操作：
//
// - 移除 word 的前 k 个字符。
//
// - 在 word 的末尾添加 k 个任意字符。
//
// 注意 添加的字符不必和移除的字符相同。但是，必须在每一秒钟都执行 两种 操作。
//
// 返回将 word 恢复到其 初始 状态所需的 最短 时间（该时间必须大于零）。
//
// 示例 1：
//
// 输入：word = "abacaba", k = 3
// 输出：2
// 解释：
// 第 1 秒，移除 word 的前缀 "aba"，并在末尾添加 "bac" 。因此，word 变为 "cababac"。
// 第 2 秒，移除 word 的前缀 "cab"，并在末尾添加 "aba" 。因此，word 变为 "abacaba" 并恢复到始状态。
// 可以证明，2 秒是 word 恢复到其初始状态所需的最短时间。
//
// 示例 2：
//
// 输入：word = "abacaba", k = 4
// 输出：1
// 解释：
// 第 1 秒，移除 word 的前缀 "abac"，并在末尾添加 "caba" 。因此，word 变为 "abacaba" 并恢复到初始状态。
// 可以证明，1 秒是 word 恢复到其初始状态所需的最短时间。
//
// 示例 3：
//
// 输入：word = "abcbabcd", k = 2
// 输出：4
// 解释：
// 每一秒，我们都移除 word 的前 2 个字符，并在 word 末尾添加相同的字符。
// 4 秒后，word 变为 "abcbabcd" 并恢复到初始状态。
// 可以证明，4 秒是 word 恢复到其初始状态所需的最短时间。
//
// 提示：
//
// - 1 <= word.length <= 10^6
//
// - 1 <= k <= word.length
//
// - word仅由小写英文字母组成。
//
// 【算法思路】
// 本题与 3029 题题意相同，但数据范围扩大到 n <= 10^6，不能直接 O(n^2) 切片比较。
// 经过 i/k 秒后原串剩余后缀为 word[i..n-1]，只要它等于原串等长前缀 word[0..n-i-1] 即可恢复。
// 预处理字符串的多项式前缀哈希数组 h 与幂数组 p，按步长 k 枚举 i，
// 在 O(1) 时间内比较区间 [1, n-i] 与 [i+1, n] 的哈希值；若均不等则返回 ceil(n / k)。
//
// 【图示推演】
// 以 word = 「abacaba」, n = 7, k = 3 为例（1-indexed）：
//   预处理前缀哈希 h[1..7] 与幂次 p[0..7]
//   i = 3: query(1, 4)「abac」 != query(4, 7)「caba」
//   i = 6: query(1, 1)「a」    == query(7, 7)「a」 -> 返回 6 / 3 = 2
//
// 【复杂度分析】
// 时间复杂度：O(n)，其中 n 为字符串长度，预处理哈希 O(n)，枚举查询 O(n / k)。
// 空间复杂度：O(n)，用于存储哈希前缀数组 h 和幂数组 p。
// ============================================================================

type Hashing struct {
	p   []int64
	h   []int64
	mod int64
}

func NewHashing(word string, base int64, mod int64) *Hashing {
	n := len(word)
	p := make([]int64, n+1)
	h := make([]int64, n+1)
	p[0] = 1
	for i := 1; i <= n; i++ {
		// 预处理 base 的各次幂与前缀哈希值
		p[i] = (p[i-1] * base) % mod
		h[i] = (h[i-1]*base + int64(word[i-1]-'a')) % mod
	}
	return &Hashing{p, h, mod}
}

func (hashing *Hashing) Query(l, r int) int64 {
	// O(1) 计算 1-indexed 区间 [l, r] 的子串哈希
	return (hashing.h[r] - hashing.h[l-1]*hashing.p[r-l+1]%hashing.mod + hashing.mod) % hashing.mod
}

func minimumTimeToInitialState(word string, k int) int {
	hashing := NewHashing(word, 13331, 998244353)
	n := len(word)
	for i := k; i < n; i += k {
		// O(1) 比较前缀 [1, n-i] 与后缀 [i+1, n] 是否相等
		if hashing.Query(1, n-i) == hashing.Query(i+1, n) {
			return i / k
		}
	}
	return (n + k - 1) / k
}