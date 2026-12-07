// ============================================================================
// 94. 二叉树的中序遍历 - 方法二：栈实现非递归遍历
//
// 【题目描述】
// 给定一个二叉树的根节点 root ，返回 它的 中序 遍历 。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：root = [1,null,2,3]
// 输出：[1,3,2]
//
// 示例 2：
//
// 输入：root = []
// 输出：[]
//
// 示例 3：
//
// 输入：root = [1]
// 输出：[1]
//
// 提示：
//
// - 树中节点数目在范围 [0, 100] 内
//
// - -100 <= Node.val <= 100
//
// 进阶: 递归算法很简单，你可以通过迭代算法完成吗？
//
// 【算法思路】
// 用显式栈 stk 模拟系统递归栈：只要当前节点 root 非空或栈不为空，就不断循环。
// 当 root 非空时，将 root 压栈并一路向左下探（root = root.left）；当 root 为空时，说明左子树已访问完毕，弹出栈顶节点记录其值，并将指针转向其右子树（root = root.right）。
//
// 【图示推演】
// 示例：root = [1, null, 2, 3]
// 1) root=1 非空 -> 压栈 [1], root=1.left(null)
// 2) root 空    -> 弹栈 1, 记录 [1], root=1.right(2)
// 3) root=2 非空 -> 压栈 [2], root=2.left(3)
// 4) root=3 非空 -> 压栈 [2,3], root=3.left(null)
// 5) root 空    -> 弹栈 3, 记录 [1,3], root=3.right(null)
// 6) root 空    -> 弹栈 2, 记录 [1,3,2], root=2.right(null)，循环结束
//
// 【复杂度分析】
// 时间复杂度：O(n)，每个节点入栈和出栈各一次；空间复杂度：O(n)，显式栈空间开销。
// ============================================================================

/**
 * Definition for a binary tree node.
 * class TreeNode {
 *     val: number
 *     left: TreeNode | null
 *     right: TreeNode | null
 *     constructor(val?: number, left?: TreeNode | null, right?: TreeNode | null) {
 *         this.val = (val===undefined ? 0 : val)
 *         this.left = (left===undefined ? null : left)
 *         this.right = (right===undefined ? null : right)
 *     }
 * }
 */

function inorderTraversal(root: TreeNode | null): number[] {
    const stk: TreeNode[] = [];
    const ans: number[] = [];
    while (root || stk.length > 0) {
        if (root) {
            // 持续压栈并沿左子树深入
            stk.push(root);
            root = root.left;
        } else {
            // 弹出栈顶节点收集数值，随后转向右子树
            root = stk.pop();
            ans.push(root.val);
            // 推进到右子节点继续遍历
            root = root.right;
        }
    }
    return ans;
}
