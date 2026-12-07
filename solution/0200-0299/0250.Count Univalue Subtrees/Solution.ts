// ============================================================================
// 250. 统计同值子树 - 方法一：后序遍历（自底向上 DFS）
//
// 【题目描述】
// 给定一个二叉树，统计该二叉树数值相同的 子树 个数。
//
// 同值子树是指该子树的所有节点都拥有相同的数值。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：root = [5,1,5,5,5,null,5]
// 输出：4
//
// 示例 2：
//
// 输入：root = []
// 输出：0
//
// 示例 3：
//
// 输入：root = [5,5,5,5,5,null,5]
// 输出：6
//
// 提示：
//
// - 树中节点的编号在 [0, 1000] 范围内
//
// - -1000 <= Node.val <= 1000
//
// 【算法思路】
// 一棵以 root 为根的非空二叉树是同值子树，当且仅当：1）其左右子树都是同值子树（空树视为同值）；2）若左子树非空，左子节点值等于 root.val；3）若右子树非空，右子节点值等于 root.val。
// 设计后序遍历函数 dfs(root)，返回以 root 为根的子树是否为同值子树。在回溯汇总左右子树结果时，若满足上述三个条件，则将答案计数加一并返回 true，否则返回 false。
//
// 【图示推演】
// 以 root = [5, 1, 5, 5, 5, null, 5] 为例：
//         5 (根)
//        ╱ ╲
//       1   5
//      ╱ ╲   ╲
//     5   5   5
// 后序判定过程：
//   左下 5 -> true (+1=1)；右下 5 -> true (+1=2)；左中 1 (孩子5!=1) -> false
//   最右下 5 -> true (+1=3)；右中 5 (右子5==5) -> true (+1=4)
//   根节点 5 (左子树为 false) -> false；最终总数 ans = 4
//
// 【复杂度分析】
// 时间复杂度：O(n)，每个节点恰好被访问一次，其中 n 为树节点数。
// 空间复杂度：O(h)，h 为二叉树高度（递归栈空间，最坏 O(n)）。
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

function countUnivalSubtrees(root: TreeNode | null): number {
    let ans: number = 0;
    const dfs = (root: TreeNode | null): boolean => {
        // 空节点返回 true
        if (root == null) {
            return true;
        }
        // 后序递归获取左右子树的同值判定结果
        const l: boolean = dfs(root.left);
        const r: boolean = dfs(root.right);
        if (!l || !r) {
            return false;
        }
        // 校验非空左右子节点的值是否与根值相等
        if (root.left != null && root.left.val != root.val) {
            return false;
        }
        if (root.right != null && root.right.val != root.val) {
            return false;
        }
        // 当前子树为同值子树，计数加一并返回 true
        ++ans;
        return true;
    };
    dfs(root);
    return ans;
}
