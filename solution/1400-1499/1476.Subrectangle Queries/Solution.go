// ============================================================================
// 1476. 子矩形查询 - 方法一：逆序遍历历史更新
//
// 【算法思路】
// 1. 由于更新和查询操作总次数至多为 500，若每次更新都直接改写子矩形内所有格子，写入开销较大。
// 2. 采用惰性记录策略：updateSubrectangle 仅将更新五元组 (row1, col1, row2, col2, newValue) 追加到操作历史列表 ops 中。
// 3. getValue(row, col) 时，从最近一次更新开始逆序检查 ops，一旦发现某个更新矩形覆盖了 (row, col)，立即返回对应的 newValue。
// 4. 若没有任何历史更新覆盖该坐标，则返回原始矩阵 g[row][col] 的值。
//
// 【图示推演】
// 初始矩阵 g[0][2] = 1
//   op0: update(0, 0, 3, 2, 5)  -> ops = [op0]
//   op1: update(3, 0, 3, 2, 10) -> ops = [op0, op1]
//   getValue(3, 1)：先查 op1（覆盖 3,1）-> 直接返回 10
//   getValue(0, 2)：查 op1（未覆盖）-> 查 op0（覆盖 0,2）-> 返回 5
//
// 【复杂度分析】
// - 时间复杂度：构造函数 O(1)（或拷贝 O(mn)），updateSubrectangle 为 O(1)，getValue 为 O(q)，q 为历史更新次数。
// - 空间复杂度：O(q)，用于存储历史更新记录（不含输入矩阵本身）。
// ============================================================================

type SubrectangleQueries struct {
	g   [][]int
	ops [][]int
}

func Constructor(rectangle [][]int) SubrectangleQueries {
	return SubrectangleQueries{rectangle, [][]int{}}
}

func (this *SubrectangleQueries) UpdateSubrectangle(row1 int, col1 int, row2 int, col2 int, newValue int) {
	// 追加保存本次子矩形更新记录
	this.ops = append(this.ops, []int{row1, col1, row2, col2, newValue})
}

func (this *SubrectangleQueries) GetValue(row int, col int) int {
	// 逆序遍历历史更新，优先命中最新修改
	for i := len(this.ops) - 1; i >= 0; i-- {
		op := this.ops[i]
		// 若坐标落在当前更新矩形内则返回对应新值
		if op[0] <= row && row <= op[2] && op[1] <= col && col <= op[3] {
			return op[4]
		}
	}
	return this.g[row][col]
}

/**
 * Your SubrectangleQueries object will be instantiated and called as such:
 * obj := Constructor(rectangle);
 * obj.UpdateSubrectangle(row1,col1,row2,col2,newValue);
 * param_2 := obj.GetValue(row,col);
 */