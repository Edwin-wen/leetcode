// ============================================================================
// 2096. 从二叉树一个节点到另一个节点每一步的方向 - 方法三：显式栈求 LCA + 显式栈 DFS
//
// 【算法思路】
// 1. 当二叉树退化为长度为 n = 10^5 的单链时，递归实现可能触发栈溢出。本方法使用显式栈模拟后序遍历求 LCA 以及回溯式 DFS 求方向串。
// 2. 显式栈求 LCA：状态 0 表示首次访问节点，若为目标值则记录结果，否则按「当前节点(状态1)、右孩子(0)、左孩子(0)」入栈；状态 1 表示左右子树均已计算完毕，汇总左右返回值。
// 3. 显式栈 DFS 找路径：状态 0 尝试向左走并追加 'L'；状态 1 表示左子树未找到，改末尾为 'R' 并探索右子树；状态 2 表示左右均未找到，弹出末尾字符回溯。
//
// 【图示推演】
// 显式栈 DFS 找目标 x 的状态机:
//   state=0: 命中 x 返回 true; 否则 path+='L', 压入 (node,1), (node.left,0)
//   state=1: 左子树失败 -> path[-1]='R', 压入 (node,2), (node.right,0)
//   state=2: 右子树也失败 -> path.pop() 回溯
// 求得 LCA 后同理拼出 'U' * len(pathToStart) + pathToDest。
//
// 【复杂度分析】
// 时间复杂度：O(n)，每个节点在显式栈中进出常数次。
// 空间复杂度：O(n)，显式栈、LCA 返回值哈希表与路径均占用 O(n) 空间。
// ============================================================================

/**
 * Definition for a binary tree node.
 * type TreeNode struct {
 *     Val int
 *     Left *TreeNode
 *     Right *TreeNode
 * }
 */
func getDirections(root *TreeNode, startValue int, destValue int) string {
	lca := func(root *TreeNode, p, q int) *TreeNode {
		ret := map[*TreeNode]*TreeNode{}
		stk := [][2]interface{}{{root, 0}}
		for len(stk) > 0 {
			cur := stk[len(stk)-1]
			stk = stk[:len(stk)-1]
			node, _ := cur[0].(*TreeNode)
			state := cur[1].(int)
			if state == 0 {
				if node == nil {
					continue
				}
				if node.Val == p || node.Val == q {
					ret[node] = node
					continue
				}
				// 显式栈展开左右子树，并压入状态 1 在返回时汇总 LCA
				stk = append(stk, [2]interface{}{node, 1}, [2]interface{}{node.Right, 0}, [2]interface{}{node.Left, 0})
			} else {
				var left, right *TreeNode
				if node.Left != nil {
					left = ret[node.Left]
				}
				if node.Right != nil {
					right = ret[node.Right]
				}
				// 左右子树均找到目标，当前节点即为最近公共祖先
				if left != nil && right != nil {
					ret[node] = node
				} else if left != nil {
					ret[node] = left
				} else {
					ret[node] = right
				}
			}
		}
		return ret[root]
	}
	dfs := func(start *TreeNode, x int, path *[]byte) bool {
		stk := [][2]interface{}{{start, 0}}
		for len(stk) > 0 {
			cur := stk[len(stk)-1]
			stk = stk[:len(stk)-1]
			node, _ := cur[0].(*TreeNode)
			state := cur[1].(int)
			if state == 0 {
				if node == nil {
					continue
				}
				if node.Val == x {
					return true
				}
				*path = append(*path, 'L')
				stk = append(stk, [2]interface{}{node, 1}, [2]interface{}{node.Left, 0})
			} else if state == 1 {
				// 左分支未找到目标，修改末尾方向为 'R' 并继续右分支
				(*path)[len(*path)-1] = 'R'
				stk = append(stk, [2]interface{}{node, 2}, [2]interface{}{node.Right, 0})
			} else {
				*path = (*path)[:len(*path)-1]
			}
		}
		return false
	}

	node := lca(root, startValue, destValue)
	pathToStart := []byte{}
	pathToDest := []byte{}
	dfs(node, startValue, &pathToStart)
	dfs(node, destValue, &pathToDest)
	return string(bytes.Repeat([]byte{'U'}, len(pathToStart))) + string(pathToDest)
}
