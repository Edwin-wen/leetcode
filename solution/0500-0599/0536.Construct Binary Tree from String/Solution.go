// ============================================================================
// 536. 从字符串生成二叉树 - 方法一：括号计数切分 + 递归建树
//
// 【算法思路】
// 字符串遵循 「根节点值 + (左子树) + (右子树)」 的嵌套结构，且左右子树括号均可选。
// 递归函数 dfs(s) 处理当前子串：若 s 为空则返回空节点；若找不到 「(」，说明整段都是整数且无子树，直接构造叶子节点返回。
// 否则先解析首个 「(」 之前的整数作为 root->val，再从位置 p 起维护括号平衡度 cnt（遇 「(」 加 1，遇 「)」 减 1）：首次归零对应左子树边界并更新 start = i + 1，第二次归零对应右子树边界，分别剥离外层括号后递归建树。
//
// 【图示推演】
// 示例：s = 「4(2(3)(1))(6(5))」
// p=1: 根值 4，从下标 1 扫描括号平衡：
//   下标 1..9 「(2(3)(1))」 cnt 首次归零 -> root.left  = dfs(「2(3)(1)」), start = 10
//   下标 10..15 「(6(5))」  cnt 再次归零 -> root.right = dfs(「6(5)」)
// 左子树递归得 2(左3, 右1)，右子树递归得 6(左5, 右null) -> 建成目标二叉树
//
// 【复杂度分析】
// - 时间复杂度：O(n^2)，每层递归通过括号计数线性扫描并切片子串，在链状退化树下总时间为 O(n^2)，其中 n 为字符串长度。
// - 空间复杂度：O(n^2)，递归栈深度为树高 O(n)，每层切片拷贝子串，最坏占 O(n^2)（若传下标区间则可降至 O(n)）。
// ============================================================================

/**
 * Definition for a binary tree node.
 * type TreeNode struct {
 *     Val int
 *     Left *TreeNode
 *     Right *TreeNode
 * }
 */
func str2tree(s string) *TreeNode {
	var dfs func(s string) *TreeNode
	dfs = func(s string) *TreeNode {
		if s == "" {
			return nil
		}
		// 定位首个左括号位置；未找到则直接解析整数返回叶子节点
		p := strings.IndexAny(s, "(")
		if p == -1 {
			v, _ := strconv.Atoi(s)
			return &TreeNode{Val: v}
		}
		v, _ := strconv.Atoi(s[:p])
		root := &TreeNode{Val: v}
		start := p
		cnt := 0
		// 用 cnt 统计未闭合左括号数，cnt 归零时划定一棵完整子树
		for i := p; i < len(s); i++ {
			if s[i] == '(' {
				cnt++
			} else if s[i] == ')' {
				cnt--
			}
			if cnt == 0 {
				// 第一次配平对应左子树并更新 start，第二次配平对应右子树
				if p == start {
					root.Left = dfs(s[start+1 : i])
					start = i + 1
				} else {
					root.Right = dfs(s[start+1 : i])
				}
			}
		}
		return root
	}
	return dfs(s)
}