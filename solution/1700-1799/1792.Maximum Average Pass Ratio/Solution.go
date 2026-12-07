// ============================================================================
// 1792. 最大平均通过率 - 方法一：优先队列（增量大根堆）
//
// 【题目描述】
// 一所学校里有一些班级，每个班级里有一些学生，现在每个班都会进行一场期末考试。给你一个二维数组 classes ，其中 classes[i] = [pass_i, total_i] ，表示你提前知道了第 i 个班级总共有 total_i 个学生，其中只有 pass_i 个学生可以通过考试。
//
// 给你一个整数 extraStudents ，表示额外有 extraStudents 个聪明的学生，他们 一定 能通过任何班级的期末考。你需要给这 extraStudents 个学生每人都安排一个班级，使得 所有 班级的 平均 通过率 最大 。
//
// 一个班级的 通过率 等于这个班级通过考试的学生人数除以这个班级的总人数。平均通过率 是所有班级的通过率之和除以班级数目。
//
// 请你返回在安排这 extraStudents 个学生去对应班级后的 最大 平均通过率。与标准答案误差范围在 10^-5 以内的结果都会视为正确结果。
//
// 示例 1：
//
// 输入：classes = [[1,2],[3,5],[2,2]], extraStudents = 2
// 输出：0.78333
// 解释：你可以将额外的两个学生都安排到第一个班级，平均通过率为 (3/4 + 3/5 + 2/2) / 3 = 0.78333 。
//
// 示例 2：
//
// 输入：classes = [[2,4],[3,9],[4,5],[2,10]], extraStudents = 4
// 输出：0.53485
//
// 提示：
//
// - 1
//
// - classes[i].length == 2
//
// - 1
//
// - 1
//
// 【算法思路】
// 班级总数固定，最大化平均通过率等价于最大化所有班级的通过率之和。
// 向当前为 (a, b) 的班级增加 1 名必过学生，通过率增量为 delta(a, b) = (a + 1) / (b + 1) - a / b，且该增量随学生数增加严格递减（凸性）。
// 因此用大根堆维护各班级的「下一次加入学生的通过率增量」，循环 extraStudents 次，每次弹出增量最大的班级将 a、b 各加 1 后重新入堆，最后求平均通过率。
//
// 【图示推演】
// 以 classes = [[1,2], [3,5], [2,2]], extraStudents = 2 为例：
//   初始增量：(1,2)->0.167, (3,5)->0.067, (2,2)->0.0
//   第 1 名学生分给 (1,2) -> 变为 (2,3)，新增量 3/4 - 2/3 = 0.083 仍最大
//   第 2 名学生分给 (2,3) -> 变为 (3,4)
//   最终平均通过率 = (3/4 + 3/5 + 2/2) / 3 = 0.78333
//
// 【复杂度分析】
// 时间复杂度：O((n + extraStudents) log n)，其中 n 为班级数。
// 空间复杂度：O(n)，优先队列存储 n 个班级状态。
// ============================================================================

func maxAverageRatio(classes [][]int, extraStudents int) float64 {
	pq := hp{}
	for _, e := range classes {
		a, b := e[0], e[1]
		// 计算每个班级加入一名学生后的通过率增量并压入大根堆
		x := float64(a+1)/float64(b+1) - float64(a)/float64(b)
		heap.Push(&pq, tuple{x, a, b})
	}
	for i := 0; i < extraStudents; i++ {
		// 每次贪心弹出增量最大的班级，人数加 1 后重算增量入堆
		e := heap.Pop(&pq).(tuple)
		a, b := e.a+1, e.b+1
		x := float64(a+1)/float64(b+1) - float64(a)/float64(b)
		heap.Push(&pq, tuple{x, a, b})
	}
	var ans float64
	for len(pq) > 0 {
		e := heap.Pop(&pq).(tuple)
		// 汇总各班最终通过率并除以班级总数
		ans += float64(e.a) / float64(e.b)
	}
	return ans / float64(len(classes))
}

type tuple struct {
	x float64
	a int
	b int
}

type hp []tuple

func (h hp) Len() int { return len(h) }
func (h hp) Less(i, j int) bool {
	a, b := h[i], h[j]
	return a.x > b.x
}
func (h hp) Swap(i, j int) { h[i], h[j] = h[j], h[i] }
func (h *hp) Push(v any)   { *h = append(*h, v.(tuple)) }
func (h *hp) Pop() any     { a := *h; v := a[len(a)-1]; *h = a[:len(a)-1]; return v }