// ============================================================================
// 101. 对称二叉树 - 方法一：双指针交叉递归
//
// 【题目描述】
// 给你一个二叉树的根节点 root ， 检查它是否轴对称。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：root = [1,2,2,3,4,4,3]
// 输出：true
//
// 示例 2：
//
// [图示见题面]
//
// 输入：root = [1,2,2,null,3,null,3]
// 输出：false
//
// 提示：
//
// - 树中节点数目在范围 [1, 1000] 内
//
// - -100 <= Node.val <= 100
//
// 进阶：你可以运用递归和迭代两种方法解决这个问题吗？
//
// 【算法思路】
// 判断二叉树是否轴对称，等价于判断根节点的左子树与右子树是否互为镜像。
// 设计递归函数 dfs(root1, root2) 同步比较两棵子树的对称位置：
// 1. 若两个节点引用相同（均为空或指向同一节点），说明该分支对称，返回 true；
// 2. 若仅一方为空或两节点值不相等，则不可能镜像对称，返回 false；
// 3. 否则递归检验外侧子树 (root1.left, root2.right) 与内侧子树 (root1.right, root2.left) 是否同时对称。
//
// 【图示推演】
// 以 root = [1, 2, 2, 3, 4, 4, 3] 为例：
//           1
//         ╱   ╲
//        2     2      <- dfs(2_L, 2_R): 值均为 2，进入交叉递归
//       ╱ ╲   ╱ ╲
//      3   4 4   3
// 外侧比较：dfs(3, 3) -> true（左的左 vs 右的右）
// 内侧比较：dfs(4, 4) -> true（左的右 vs 右的左）
// 左右子调用均为 true，最终返回 true。
//
// 【复杂度分析】
// 时间复杂度：O(n)，每个节点最多被访问一次；空间复杂度：O(n)，最坏情况下树退化为链表，递归栈深度为 O(n)。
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

function isSymmetric(root: TreeNode | null): boolean {
    const dfs = (root1: TreeNode | null, root2: TreeNode | null): boolean => {
        // 两引用相同（含同时为 null）即当前分支对称
        if (root1 === root2) {
            return true;
        }
        // 单侧为空或节点值不等时返回 false
        if (!root1 || !root2 || root1.val !== root2.val) {
            return false;
        }
        // 交叉检验外侧与内侧子树的镜像关系
        return dfs(root1.left, root2.right) && dfs(root1.right, root2.left);
    };
    return dfs(root.left, root.right);
}
