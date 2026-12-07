// ============================================================================
// 3029. 将单词恢复初始状态所需的最短时间 I - 方法二：枚举 + 字符串哈希
//
// 【算法思路】
// 与方法一相同，按步长 k 枚举移除长度 i，判断后缀 word[i..n-1] 是否等于前缀 word[0..n-i-1]。
// 为避免每次 O(n) 逐字符比较，预先计算字符串的多项式滚动哈希前缀数组 h 与幂数组 p，
// 从而在 O(1) 时间内查询任意闭区间 [l, r]（1-indexed）的哈希值并完成比对。
//
// 【图示推演】
// 以 word = 「abacaba」, n = 7, k = 3 为例（1-indexed）：
//   预处理 h[1..7] 与 p[0..7]
//   i = 3: 比较 query(1, 4)「abac」与 query(4, 7)「caba」 -> 不等
//   i = 6: 比较 query(1, 1)「a」   与 query(7, 7)「a」    -> 相等，返回 2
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