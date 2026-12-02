// ============================================================================
// 865. 具有所有最深节点的最小子树 - 方法一：递归（后序遍历）
// 【算法思路】
// 包含全树所有最深节点的最小子树，等价于所有最深叶子节点的最近公共祖先。
// 设计后序递归函数 dfs(root)，同时向上返回二元组 (包含当前子树最深节点的最小子树根, 当前子树最大深度)。
// 若左子树深度 ld > 右子树深度 rd，最深节点全在左子树，返回 (l, ld + 1)；若 ld < rd 则全在右子树，返回 (r, rd + 1)；若 ld == rd 说明左右两棵子树拥有相同最大深度，当前 root 即为最近公共祖先，返回 (root, ld + 1)。
//
// 【图示推演】
// 树: 3 ─> (5 ─> (6, 2 ─> (7, 4)), 1 ─> (0, 8))
// dfs(7)=(7,1), dfs(4)=(4,1) ─> dfs(2): ld=1==rd=1 ─> 返回 (2, 2)
// dfs(6)=(6,1) ─> dfs(5): ld=1 < rd=2 ─> 返回 (2, 3)
// dfs(1): 左右深度均为 1 ─> 返回 (1, 2)
// dfs(3): 左深 3 > 右深 2 ─> 返回 (2, 4), 最终答案节点 2
//
// 【复杂度分析】
// 时间复杂度：O(n)，一次后序遍历访问每个节点一次。
// 空间复杂度：O(n)，递归栈空间最坏为树高 O(n)。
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

function subtreeWithAllDeepest(root: TreeNode | null): TreeNode | null {
    const dfs = (root: TreeNode | null): [TreeNode, number] => {
        if (!root) {
            return [null, 0];
        }
        // 自底向上汇总左右子树的候选子根与深度
        const [l, ld] = dfs(root.left);
        const [r, rd] = dfs(root.right);
        // 左子树更深，直接透传左子树结果并将深度加一
        if (ld > rd) {
            return [l, ld + 1];
        }
        if (ld < rd) {
            return [r, rd + 1];
        }
        // 左右子树一样深，当前节点 root 即最小公共祖先
        return [root, ld + 1];
    };
    return dfs(root)[0];
}
