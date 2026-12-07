// ============================================================================
// 28. 找出字符串中第一个匹配项的下标 - 方法二：Rabin-Karp 字符串匹配算法
//
// 【题目描述】
// 给你两个字符串 haystack 和 needle ，请你在 haystack 字符串中找出 needle 字符串的第一个匹配项的下标（下标从 0 开始）。如果 needle 不是 haystack 的一部分，则返回 -1 。
//
// 示例 1：
//
// 输入：haystack = "sadbutsad", needle = "sad"
// 输出：0
// 解释："sad" 在下标 0 和 6 处匹配。
// 第一个匹配项的下标是 0 ，所以返回 0 。
//
// 示例 2：
//
// 输入：haystack = "leetcode", needle = "leeto"
// 输出：-1
// 解释："leeto" 没有在 "leetcode" 中出现，所以返回 -1 。
//
// 提示：
//
// - 1 <= haystack.length, needle.length <= 10^4
//
// - haystack 和 needle 仅由小写英文字符组成
//
// 【算法思路】
// 将长度固定为 m 的字符串视作 256 进制大整数，并对大素数 mod = 2^31 - 1 取模得到滚动哈希。
// 先算出 needle 的目标哈希 target 以及最高位权重 multi = 256^(m-1) % mod。
// 右指针右移将新字符纳入窗口哈希；窗口满 m 个字符且哈希相等时再核对原串以防碰撞，失配则减去最左字符贡献并右移左指针。
//
// 【图示推演】
// haystack = 「ababc」, needle = 「abc」 (m=3, base=256)
//   target = hash(「abc」), multi = 256^2 % mod
//   窗口 [0..2] 「aba」: sha != target -> 减去 「a」*multi, 左移 left=1
//   窗口 [1..3] 「bab」: sha != target -> 减去 「b」*multi, 左移 left=2
//   窗口 [2..4] 「abc」: sha == target 且原串核对相等 -> 返回 left = 2
//
// 【复杂度分析】
// 时间复杂度：期望 O(n + m)，哈希冲突极少，每个字符仅进出滑动窗口一次。
// 空间复杂度：O(1)，仅维护常数个整型哈希变量。
// ============================================================================

func strStr(haystack string, needle string) int {
	n, m := len(haystack), len(needle)
	sha, target, left, right, mod := 0, 0, 0, 0, 1<<31-1
	multi := 1
	// 计算 needle 对应的目标哈希值 target
	for i := 0; i < m; i++ {
		target = (target*256%mod + int(needle[i])) % mod
	}
	// 预计算窗口最高位乘数 256^(m-1) % mod
	for i := 1; i < m; i++ {
		multi = multi * 256 % mod
	}

	for ; right < n; right++ {
		// 右指针扩窗，将新字节并入滚动哈希 sha
		sha = (sha*256%mod + int(haystack[right])) % mod
		if right-left+1 < m {
			continue
		}
		// 此时 left~right 的长度已经为 needle 的长度 m 了，只需要比对 sha 值与 target 是否一致即可
		// 为避免 hash 冲突，还需要确保 haystack[left:right+1] 与 needle 相同
		// 哈希值匹配后再次校验子串内容以消除碰撞误判
		if sha == target && haystack[left:right+1] == needle {
			return left
		}
		// 未匹配成功，left 右移一位
		// 剔除左边界字符贡献（加 mod 防止减出负数）并移动左指针
		sha = (sha - (int(haystack[left])*multi)%mod + mod) % mod
		left++
	}
	return -1
}