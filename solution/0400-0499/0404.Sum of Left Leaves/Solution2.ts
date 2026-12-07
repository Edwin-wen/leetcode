// ============================================================================
// 404. 左叶子之和 - 方法二：栈（迭代 DFS）
//
// 【题目描述】
// 给定二叉树的根节点 root ，返回所有左叶子之和。
//
// 示例 1：
//
// [图示见题面]
//
// 输入: root = [3,9,20,null,null,15,7]
// 输出: 24
// 解释: 在这个二叉树中，有两个左叶子，分别是 9 和 15，所以返回 24
//
// 示例 2:
//
// 输入: root = [1]
// 输出: 0
//
// 提示:
//
// - 节点数在 [1, 1000] 范围内
//
// - -1000 <= Node.val <= 1000
//
// 【算法思路】
// 使用显式栈模拟方法一的深度优先遍历，避免树过深导致系统递归栈溢出。
// 将根节点入栈后循环弹出节点：若左孩子为叶子则直接将左孩子的值计入 ans，否则将左孩子入栈；若右孩子存在则直接入栈继续探测。
//
// 【图示推演】
// 以 root = [3, 9, 20, null, null, 15, 7] 为例：
//   初始栈: [3], ans = 0
//   弹出 3: 左孩子 9 为叶子 -> ans += 9; 右孩子 20 入栈 -> 栈: [20]
//   弹出 20: 左孩子 15 为叶子 -> ans += 15; 右孩子 7 入栈 -> 栈: [7]
//   弹出 7: 无左右孩子 -> 栈空，返回 ans = 24
//
// 【复杂度分析】
// 时间复杂度：O(n)，每个节点最多入栈和出栈一次。
// 空间复杂度：O(n)，显式栈最多同时存储 O(n) 个节点。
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

function sumOfLeftLeaves(root: TreeNode | null): number {
    if (!root) {
        return 0;
    }
    let ans = 0;
    // 初始化栈并压入根节点
    const stk: TreeNode[] = [root];
    while (stk.length) {
        const { left, right } = stk.pop()!;
        if (left) {
            // 若左孩子的左右子引用均为 null，则为左叶子，累加其 val
            if (left.left === left.right) {
                ans += left.val;
            } else {
                // 左孩子非叶子则入栈继续展开
                stk.push(left);
            }
        }
        if (right) {
            // 右孩子存在时入栈
            stk.push(right);
        }
    }
    return ans;
}
