// ============================================================================
// 3377. 使两个整数相等的数位操作 - 方法一：埃氏筛 + Dijkstra 最短路
// 【算法思路】
// 将每个合法的非质数整数视作图中的节点，每次将某一位加 1 或减 1（不能产生前导零）视作一条有向边，边权为到达的新数值，问题转化为求从 n 到 m 的最小路径点权和。
// 先用埃氏筛预处理 10^5 以内的质数表，若起点 n 或终点 m 为质数则直接返回 -1；随后以 (累计代价, 当前数) 为小顶堆元素执行 Dijkstra，首次弹出 m 时的累计代价即为答案。
// 【图示推演】
// 示例: n = 10, m = 12 (11 为质数不可经过)
// 起点 10 (代价 10) -> 改十位+1 -> 20 (累计 30)
// 20 -> 改个位+1 -> 21 (累计 51) -> 改个位+1 -> 22 (累计 73)
// 22 -> 改十位-1 -> 12 (累计 85) -> 弹出终点 12，返回 85
// 【复杂度分析】
// 时间复杂度：O(M log log M + V * d * log V)，其中 M = 10^5 为筛法上限，V <= 10^4 为状态数，d <= 4 为数位长度。空间复杂度：O(M)。
// ============================================================================

type MinHeap [][]int

func (h MinHeap) Len() int           { return len(h) }
func (h MinHeap) Less(i, j int) bool { return h[i][0] < h[j][0] }
func (h MinHeap) Swap(i, j int)      { h[i], h[j] = h[j], h[i] }
func (h *MinHeap) Push(x interface{}) {
	*h = append(*h, x.([]int))
}
func (h *MinHeap) Pop() interface{} {
	old := *h
	n := len(old)
	x := old[n-1]
	*h = old[0 : n-1]
	return x
}

var sieve []bool

// 埃氏筛预处理 10^5 以内的质数表
func runSieve() {
	sieve = make([]bool, 100000)
	for i := range sieve {
		sieve[i] = true
	}
	sieve[0], sieve[1] = false, false
	for i := 2; i < 100000; i++ {
		if sieve[i] {
			for j := 2 * i; j < 100000; j += i {
				sieve[j] = false
			}
		}
	}
}

func solve(n int, m int) int {
	pq := &MinHeap{}
	heap.Init(pq)
	// 以 (累计代价, 当前数值) 为键初始化小顶堆
	heap.Push(pq, []int{n, n})
	visited := make(map[int]bool)

	for pq.Len() > 0 {
		top := heap.Pop(pq).([]int)
		sum, cur := top[0], top[1]

		if visited[cur] {
			continue
		}
		visited[cur] = true

		if cur == m {
			return sum
		}

		s := []rune(strconv.Itoa(cur))
		for i := 0; i < len(s); i++ {
			c := s[i]

			if s[i] < '9' {
				s[i]++
				next, _ := strconv.Atoi(string(s))
				if !sieve[next] && !visited[next] {
					heap.Push(pq, []int{sum + next, next})
				// 对当前数位减 1 时禁止最高位变为 0（避免前导零）
				}
				s[i] = c
			}

			if s[i] > '0' && !(i == 0 && s[i] == '1') {
				s[i]--
				next, _ := strconv.Atoi(string(s))
				if !sieve[next] && !visited[next] {
					heap.Push(pq, []int{sum + next, next})
				}
				s[i] = c
			}
		}
	}

	return -1
}

func minOperations(n int, m int) int {
	runSieve()
	if sieve[n] || sieve[m] {
		return -1
	}
	return solve(n, m)
}
