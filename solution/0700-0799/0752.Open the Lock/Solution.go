// ============================================================================
// 752. 打开转盘锁 - 方法一：朴素 BFS
// 【算法思路】
// 将四位转盘锁的每个状态看作图中的一个节点，每次将任意一位数字加 1 或减 1（0 与 9 环形相连）可视为向 8 个相邻状态连边，求从 「0000」 到 target 的最少旋转次数即无权图最短路问题。
// 使用广度优先搜索（BFS）按层扩展状态：先将所有死亡数字 deadends 放入哈希集合 s 中充当已访问标记，若起点 「0000」 在 s 中则直接无解返回 -1，若目标即 「0000」 则返回 0。每层扩展时步数加 1，首次到达 target 时即得到最小旋转次数。
// 【图示推演】
// 以 deadends = [「8888」], target = 「0009」 为例：
// 第 0 层队列：[「0000」]，已访问 = {「8888」, 「0000」}
// 第 1 层扩展 「0000」 的 8 个邻居：
//   「9000」, 「1000」, 「0900」, 「0100」, 「0090」, 「0010」, 「0009」, 「0001」
//   命中 target = 「0009」，返回层数 ans = 1。
// 【复杂度分析】
// 时间复杂度：O(b^d * d^2 + m * d)，其中 b = 10 为进制，d = 4 为拨轮位数，m 为 deadends 长度。
// 空间复杂度：O(b^d * d + m * d)，哈希集合与队列最多存储 10^4 个长度为 4 的状态字符串。
// ============================================================================

func openLock(deadends []string, target string) int {
	if target == "0000" {
		return 0
	}
	s := make(map[string]bool)
	for _, d := range deadends {
		s[d] = true
	}
	if s["0000"] {
		return -1
	}
	q := []string{"0000"}
	s["0000"] = true
	ans := 0
	// 生成当前状态旋转一位后的 8 个相邻状态
	next := func(t string) []string {
		s := []byte(t)
		var res []string
		for i, b := range s {
			s[i] = b - 1
			if s[i] < '0' {
				s[i] = '9'
			}
			res = append(res, string(s))
			s[i] = b + 1
			if s[i] > '9' {
				s[i] = '0'
			}
			res = append(res, string(s))
			s[i] = b
		}
		return res
	}
	for len(q) > 0 {
		// 按层遍历队列，每层对应旋转次数加 1
		ans++
		for n := len(q); n > 0; n-- {
			p := q[0]
			q = q[1:]
			for _, t := range next(p) {
				if target == t {
					return ans
				}
				// 未访问且非死亡数字则入队并标记
				if !s[t] {
					q = append(q, t)
					s[t] = true
				}
			}
		}
	}
	return -1
}