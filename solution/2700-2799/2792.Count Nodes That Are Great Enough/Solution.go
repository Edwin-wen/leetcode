// ============================================================================
// 2792. 计算足够大的节点数 - 方法一：DFS + 大根堆
//
// 【算法思路】
// 一个节点是「足够大」的，当且仅当其真子树中至少有 k 个节点的值严格小于它（即真子树中第 k 小的值小于当前节点值）。
// 采用后序 DFS，为每棵子树维护一个容量上限为 k 的大根堆，保留子树中最小的至多 k 个值。
// 合并左右子树的大根堆后，若堆大小恰为 k 且堆顶小于当前节点值，则答案加 1；最后将当前节点值入堆并维持堆大小不超过 k。
//
// 【图示推演】
// root = [7, 6, 5, 4, 3, 2, 1], k = 2
//         7
//       ╱   ╲
//      6     5
//     ╱ ╲   ╱ ╲
//    4   3 2   1
// 节点 6: 合并子树堆得 {4, 3}，堆顶 4 < 6 -> ans=1，入堆后保留 {4, 3}
// 节点 5: 合并子树堆得 {2, 1}，堆顶 2 < 5 -> ans=2，入堆后保留 {2, 1}
// 节点 7: 合并左右堆得 {2, 1}，堆顶 2 < 7 -> ans=3
//
// 【复杂度分析】
// 时间复杂度 O(nk log k)，空间复杂度 O(nk)，其中 n 为二叉树节点数。
// ============================================================================

/**
 * Definition for a binary tree node.
 * type TreeNode struct {
 *     Val int
 *     Left *TreeNode
 *     Right *TreeNode
 * }
 */
func countGreatEnoughNodes(root *TreeNode, k int) (ans int) {
	var dfs func(*TreeNode) hp
	dfs = func(root *TreeNode) hp {
		if root == nil {
			return hp{}
		}
		// 后序递归获取左右子树中最小的至多 k 个节点值（大根堆）
		l, r := dfs(root.Left), dfs(root.Right)
		for _, x := range r.IntSlice {
			// 将右子树堆合并到左子树堆，超出 k 个时弹出最大值
			l.push(x)
			if l.Len() > k {
				l.pop()
			}
		}
		// 若真子树已有 k 个节点且堆顶小于当前节点值，则计入答案
		if l.Len() == k && root.Val > l.IntSlice[0] {
			ans++
		}
		// 将当前节点值加入堆中并维持堆大小不超过 k
		l.push(root.Val)
		if l.Len() > k {
			l.pop()
		}
		return l
	}
	dfs(root)
	return
}

type hp struct{ sort.IntSlice }

func (h hp) Less(i, j int) bool { return h.IntSlice[i] > h.IntSlice[j] }
func (h *hp) Push(v any)        { h.IntSlice = append(h.IntSlice, v.(int)) }
func (h *hp) Pop() any {
	a := h.IntSlice
	v := a[len(a)-1]
	h.IntSlice = a[:len(a)-1]
	return v
}
func (h *hp) push(v int) { heap.Push(h, v) }
func (h *hp) pop() int   { return heap.Pop(h).(int) }