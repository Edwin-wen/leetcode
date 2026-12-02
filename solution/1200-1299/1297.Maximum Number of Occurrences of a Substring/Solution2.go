// ============================================================================
// 1297. 子串的最大出现次数 - 方法二：滑动窗口 + 字符串哈希
// 【算法思路】
// 利用定长滑动窗口维护长度为 minSize 的子串内各字符频次 freq 与不同字符种类数 k，避免每次重新扫描子串统计种类。
// 同时预处理字符串前缀哈希与幂次数组，在 O(1) 时间内求出合法窗口子串的整数哈希值作为键进行计数，将整体时间降至线性。
// 【图示推演】
// 示例: s = 「aababcaab」, maxLetters = 2, minSize = 3
// 预处理前缀哈希 h[i] 与幂次 p[i] (base=13331, mod=998244353)
// 窗口 [1..3]「aab」: k=2<=2 -> x=query(1,3) -> cnt[x]=1, ans=1 -> 移出 s[0]='a'
// 窗口 [4..6]「abc」: k=3>2  -> 不计入 -> 移出 s[3]='a'
// 窗口 [7..9]「aab」: k=2<=2 -> x=query(7,9) -> cnt[x]=2, ans=2
// 【复杂度分析】
// 时间复杂度：O(n)，预处理哈希与滑动窗口遍历均为线性时间。
// 空间复杂度：O(n)，用于存储前缀哈希、幂次数组及计数哈希表。
// ============================================================================

func maxFreq(s string, maxLetters int, minSize int, maxSize int) int {
	n := len(s)
	hashing := NewHashing(s)
	freq := make([]int, 256)
	k := 0
	ans := 0
	cnt := make(map[uint64]int)

	for i := 1; i <= n; i++ {
		c := s[i-1]
		freq[c]++
		// 右端点字符入窗，首次出现则不同字符数 k 加一
		if freq[c] == 1 {
			k++
		}

		if i >= minSize {
			if k <= maxLetters {
				// 窗口合法时 O(1) 查询子串哈希并累加计数
				x := hashing.Query(i-minSize+1, i)
				cnt[x]++
				if cnt[x] > ans {
					ans = cnt[x]
				}
			}
			j := i - minSize
			c2 := s[j]
			freq[c2]--
			// 左端点字符出窗，频次归零则 k 减一
			if freq[c2] == 0 {
				k--
			}
		}
	}

	return ans
}

type Hashing struct {
	p, h []uint64
	mod  uint64
	base uint64
}

func NewHashing(word string) *Hashing {
	return NewHashingWithBase(word, 13331, 998244353)
}

func NewHashingWithBase(word string, base uint64, mod uint64) *Hashing {
	n := len(word)
	p := make([]uint64, n+1)
	h := make([]uint64, n+1)
	p[0] = 1
	for i := 1; i <= n; i++ {
		p[i] = p[i-1] * base % mod
		h[i] = (h[i-1]*base + uint64(word[i-1])) % mod
	}
	return &Hashing{p, h, mod, base}
}

func (hs *Hashing) Query(l, r int) uint64 {
	// O(1) 计算子串 [l, r] 的滚动哈希值
	return (hs.h[r] + hs.mod - hs.h[l-1]*hs.p[r-l+1]%hs.mod) % hs.mod
}
