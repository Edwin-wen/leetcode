// ============================================================================
// 1379. 找出克隆二叉树中的相同节点 - 方法一：DFS
// 【题目描述】
// 给你两棵二叉树，原始树 original 和克隆树 cloned，以及一个位于原始树 original 中的目标节点 target。
//
// 其中，克隆树 cloned 是原始树 original 的一个 副本 。
//
// 请找出在树 cloned 中，与 target 相同 的节点，并返回对该节点的引用（在 C/C++ 等有指针的语言中返回 节点指针，其他语言返回节点本身）。
//
// 注意：你 不能 对两棵二叉树，以及 target 节点进行更改。只能 返回对克隆树 cloned 中已有的节点的引用。
//
// 示例 1:
//
// [图示见题面]
//
// 输入: tree = [7,4,3,null,null,6,19], target = 3
// 输出: 3
// 解释: 上图画出了树 original 和 cloned。target 节点在树 original 中，用绿色标记。答案是树 cloned 中的黄颜色的节点（其他示例类似）。
//
// 示例 2:
//
// [图示见题面]
//
// 输入: tree = [7], target = 7
// 输出: 7
//
// 示例 3:
//
// [图示见题面]
//
// 输入: tree = [8,null,6,null,5,null,4,null,3,null,2,null,1], target = 4
// 输出: 4
//
// 提示：
//
// - 树中节点的数量范围为 [1, 10^4] 。
//
// - 同一棵树中，没有值相同的节点。
//
// - target 节点是树 original 中的一个节点，并且不会是 null 。
//
// 进阶：如果树中允许出现值相同的节点，将如何解答？
//
// 【算法思路】
// 两棵二叉树结构完全相同，且进阶场景可能存在值相同的节点，因此不能仅靠节点值比较，而应比较节点引用（指针）。
// 设计同步递归函数 dfs(root1, root2)，同时遍历原树 original 与克隆树 cloned 的对应位置。
// 当 root1 == target 时直接返回对应的 root2；否则优先递归左子树，若左子树未找到再递归右子树。
// 【图示推演】
// original:   7             cloned:   7*
//           ╱   ╲                   ╱   ╲
//          4    [3]                4*   [3*]
// dfs(7, 7*) -> 7 != target -> 查左 dfs(4, 4*) 返回 null
//            -> 查右 dfs(3, 3*) -> 3 == target -> 返回 3*
// 【复杂度分析】
// 时间复杂度：O(n)，最坏情况下遍历树中所有 n 个节点。
// 空间复杂度：O(n)，递归调用栈的深度最坏为树的高度 O(n)。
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

function getTargetCopy(
    original: TreeNode | null,
    cloned: TreeNode | null,
    target: TreeNode | null,
): TreeNode | null {
    const dfs = (root1: TreeNode | null, root2: TreeNode | null): TreeNode | null => {
        // 原树当前节点为空时返回 null
        if (!root1) {
            return null;
        }
        // 原树节点与 target 严格相等时，返回克隆树对应节点
        if (root1 === target) {
            return root2;
        }
        // 先同步遍历左子树，未找到再遍历右子树
        return dfs(root1.left, root2.left) || dfs(root1.right, root2.right);
    };
    return dfs(original, cloned);
}
