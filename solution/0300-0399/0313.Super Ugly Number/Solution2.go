// ============================================================================
// 313. 超级丑数 - 方法二：动态规划 + 质数多指针最小堆
//
// 【算法思路】
// 方法一会把大量远大于第 n 个丑数的乘积塞进堆里，使堆大小膨胀到 O(nm)。优化思路是：为每个质数 prime 只维护一条指向已生成丑数数组 ugly 的下标指针 index。
// 堆中始终只保存 m 个节点 {value, prime, index}，其中 value = ugly[index] * prime 代表该质数下一个待选丑数。
// 每次弹出堆顶最小值 top.value，若与上一位 ugly[p - 1] 不重复则写入 ugly[p]；随后将该节点指针后移 index++ 并用新的 ugly[index] * prime 重新压回堆中，使堆大小恒定为 O(m)。
//
// 【图示推演】
// 示例：n = 4, primes = [2, 7], ugly[1] = 1
// 初始堆：[(2, p=2, idx=2), (7, p=7, idx=2)]
// 弹出 2 -> ugly[2]=2 -> 压回 (ugly[2]*2=4, p=2, idx=3)
// 弹出 4 -> ugly[3]=4 -> 压回 (ugly[3]*2=8, p=2, idx=4)
// 弹出 7 -> ugly[4]=7 -> 返回 ugly[4] = 7
//
// 【复杂度分析】
// - 时间复杂度：O(n log m)（注：若存在重复值弹出则略多常数倍），堆大小始终保持为 m。
// - 空间复杂度：O(n + m)，存储长度 n + 1 的结果数组 ugly 与大小为 m 的优先队列。
// ============================================================================

type Ugly struct{ value, prime, index int }
type Queue []Ugly

func (u Queue) Len() int           { return len(u) }
func (u Queue) Swap(i, j int)      { u[i], u[j] = u[j], u[i] }
func (u Queue) Less(i, j int) bool { return u[i].value < u[j].value }
func (u *Queue) Push(v any)        { *u = append(*u, v.(Ugly)) }
func (u *Queue) Pop() any {
	old, x := *u, (*u)[len(*u)-1]
	*u = old[:len(old)-1]
	return x
}

func nthSuperUglyNumber(n int, primes []int) int {
	ugly, pq, p := make([]int, n+1), &Queue{}, 2
	ugly[1] = 1
	heap.Init(pq)
	for _, v := range primes {
		// 每个质数在堆中仅占一个槽位，初始指向 ugly[2]（即与 ugly[1]=1 相乘后下一步待乘 ugly[2]）
		heap.Push(pq, Ugly{value: v, prime: v, index: 2})
	}
	for p <= n {
		top := heap.Pop(pq).(Ugly)
		// 仅当堆顶值不同于上一个已写入丑数时才记录，实现多路归并去重
		if ugly[p-1] != top.value {
			ugly[p], p = top.value, p+1
		}
		// 推进该质数在 ugly 数组中的指针并重新入堆
		top.value, top.index = ugly[top.index]*top.prime, top.index+1
		heap.Push(pq, top)
	}
	return ugly[n]
}