// ============================================================================
// 2003. 每棵子树内缺失的最小基因值 - 方法二：自底向上显式栈遍历
// 【算法思路】
// 与方法一相同，仅含基因值 1 的节点 idx 到根 0 路径上的节点答案可能大于 1，其余节点答案恒为 1。
// 当树退化为长度为 10^5 的长链时，递归 DFS 可能导致栈溢出；因此改用显式栈迭代遍历尚未访问的子树分支，并用 vis 避免重复访问。
// 沿 idx 向上爬至根节点的过程中，持续向 has 集合补充新出现的基因值，并单调递增指针 i 查找当前子树缺失的最小基因值。
// 【图示推演】
// 以 parents = [-1,0,1,0,3,3], nums = [5,4,6,2,1,3] 为例：
//   基因 1 在节点 idx=4，路径：4 -> 3 -> 0
//   idx=4：显式栈访问 {4} -> has={1} -> i 递增到 2 -> ans[4]=2
//   idx=3：显式栈补访 {3,5} -> has={1,2,3} -> i 递增到 4 -> ans[3]=4
//   idx=0：显式栈补访 {0,1,2} -> has={1..6} -> i 递增到 7 -> ans[0]=7
// 【复杂度分析】
// 时间复杂度：O(n)，每个节点仅入栈访问一次，指针 i 单调递增。
// 空间复杂度：O(n)。
// ============================================================================

func smallestMissingValueSubtree(parents []int, nums []int) []int {
	n := len(nums)
	g := make([][]int, n)
	idx := -1
	ans := make([]int, n)
	for i, p := range parents {
		if i > 0 {
			// 构建邻接表并定位基因值为 1 的节点 idx
			g[p] = append(g[p], i)
		}
		if nums[i] == 1 {
			idx = i
		}
		ans[i] = 1
	}
	if idx < 0 {
		return ans
	}
	vis := make([]bool, n)
	has := make([]bool, n+2)
	dfs := func(start int) {
		// 用显式切片栈替代递归 DFS，避免深树栈溢出
		stk := []int{start}
		for len(stk) > 0 {
			i := stk[len(stk)-1]
			stk = stk[:len(stk)-1]
			// 跳过已访问节点，确保每个节点仅处理一次
			if vis[i] {
				continue
			}
			vis[i] = true
			if nums[i] < len(has) {
				has[nums[i]] = true
			}
			for _, j := range g[i] {
				stk = append(stk, j)
			}
		}
	}
	// 沿父链向上扩展基因集合并单调递增 i 查找 mex
	for i := 2; idx != -1; idx = parents[idx] {
		dfs(idx)
		for has[i] {
			i++
		}
		ans[idx] = i
	}
	return ans
}
