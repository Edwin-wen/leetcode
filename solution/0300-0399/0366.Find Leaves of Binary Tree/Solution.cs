// ============================================================================
// 366. 寻找二叉树的叶子节点 - 方法一：后序遍历求节点高度
//
// 【题目描述】
// 给你一棵二叉树的 root 节点，请按照以下方式收集树的节点：
//
// - 收集所有的叶子节点。
//
// - 移除所有的叶子节点。
//
// - 重复以上步骤，直到树为空。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：root = [1,2,3,4,5]
// 输出：[[4,5,3],[2],[1]]
// 解释：
// [[3,5,4],[2],[1]] 和 [[3,4,5],[2],[1]] 也被视作正确答案，因为每一层返回元素的顺序不影响结果。
//
// 示例 2：
//
// 输入：root = [1]
// 输出：[[1]]
//
// 提示：
//
// - 树中节点的数量在[1, 100]范围内。
//
// - -100 <= Node.val <= 100
//
// 【算法思路】
// 观察剥离过程：第 1 轮被移除的是叶子节点（到叶子的距离为 0）；
// 移除它们后，新的叶子节点正是那些左右子树高度最大值减 1 为 1 的节点；依此类推。
// 因此，一个节点在第几轮被剥离（从 0 开始计数），严格等于它作为根的子树高度 h = max(leftHeight, rightHeight)，其中空节点返回高度 0。
// 使用后序遍历递归计算每个节点的左右子树高度 l 和 r，得到 h = max(l, r)，
// 将当前节点值加入答案数组 ans[h] 中（必要时先扩充一层），并向父节点返回 h + 1。
//
// 【图示推演】
// 示例二叉树 root = [1, 2, 3, 4, 5]：
//         1 (h=max(2,1)=2) -> ans[2] = [1]
//        ╱ ╲
//     2(h=1) 3(h=0)       -> ans[1] = [2], ans[0] 含 3
//      ╱ ╲
//   4(h=0) 5(h=0)         -> ans[0] = [4, 5, 3]
//   最终输出：[[4, 5, 3], [2], [1]]。
//
// 【复杂度分析】
// 时间复杂度：O(n)，每个节点仅访问一次；空间复杂度：O(n)，递归栈及结果列表所需空间。
// ============================================================================

/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     public int val;
 *     public TreeNode left;
 *     public TreeNode right;
 *     public TreeNode(int val=0, TreeNode left=null, TreeNode right=null) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
public class Solution {
    public IList<IList<int>> FindLeaves(TreeNode root) {
        var ans = new List<IList<int>>();

        int Dfs(TreeNode node) {
            // 递归边界：空节点返回高度 0
            if (node == null) {
                return 0;
            }
            int l = Dfs(node.left);
            int r = Dfs(node.right);
            // 当前节点的剥离轮次 h 即左右子树最大高度
            int h = Math.Max(l, r);
            // 若尚无第 h 层分组则先初始化新列表
            if (ans.Count == h) {
                ans.Add(new List<int>());
            }
            // 将当前节点值归入第 h 组，并返回给父节点 h + 1
            ans[h].Add(node.val);
            return h + 1;
        }

        Dfs(root);
        return ans;
    }
}