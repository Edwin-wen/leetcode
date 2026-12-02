// ============================================================================
// 690. 员工的重要性 - 方法一：哈希表 + DFS
//
// 【算法思路】
// 每个员工只有直系下属的 id 列表，而输入的 employees 数组并未按 id 排序或直接提供索引。
// 先遍历一遍 employees，利用哈希表建立「员工 id -> 员工对象」的 O(1) 映射，方便在递归过程中快速定位任意下属。
// 随后从目标员工 id 出发执行深度优先搜索 dfs(i)：累加当前员工的 importance，并递归加上其所有直系下属 j 的 dfs(j) 返回值，由于管理结构为树（每人至多一名直接领导），无需额外去重。
//
// 【图示推演】
// 示例：employees = [[1, 5, [2, 3]], [2, 3, []], [3, 3, []]], id = 1
// 哈希表 d：{1: Emp(5,[2,3]), 2: Emp(3,[]), 3: Emp(3,[])}
// dfs(1) = 5 + dfs(2) + dfs(3)
//   ├─ dfs(2) = 3（无下属）
//   └─ dfs(3) = 3（无下属）
// 汇总返回：5 + 3 + 3 = 11
//
// 【复杂度分析】
// - 时间复杂度：O(n)，建表与 DFS 各访问每个员工至多一次，n 为员工总数。
// - 空间复杂度：O(n)，哈希表与递归调用栈共占用 O(n) 空间。
// ============================================================================

/**
 * Definition for Employee.
 * type Employee struct {
 *     Id int
 *     Importance int
 *     Subordinates []int
 * }
 */

func getImportance(employees []*Employee, id int) int {
	d := map[int]*Employee{}
	// 构建员工 Id 到结构体指针的哈希表，便于 O(1) 查找
	for _, e := range employees {
		d[e.Id] = e
	}
	var dfs func(int) int
	dfs = func(i int) int {
		// 计算当前员工及其全部下属子树的重要性总和
		s := d[i].Importance
		for _, j := range d[i].Subordinates {
			s += dfs(j)
		}
		return s
	}
	// 从指定员工 id 开始递归汇总
	return dfs(id)
}