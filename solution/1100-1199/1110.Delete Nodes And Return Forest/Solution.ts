// ============================================================================
// 1110. 删点成林 - 方法一：DFS
// 【题目描述】
// 给出二叉树的根节点 root，树上每个节点都有一个不同的值。
//
// 如果节点值在 to_delete 中出现，我们就把该节点从树上删去，最后得到一个森林（一些不相交的树构成的集合）。
//
// 返回森林中的每棵树。你可以按任意顺序组织答案。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：root = [1,2,3,4,5,6,7], to_delete = [3,5]
// 输出：[[1,2,null,4],[6],[7]]
//
// 示例 2：
//
// 输入：root = [1,2,4,null,3], to_delete = [3]
// 输出：[[1,2,4]]
//
// 提示：
//
// - 树中的节点数最大为 1000。
//
// - 每个节点都有一个介于 1 到 1000 之间的值，且各不相同。
//
// - to_delete.length <= 1000
//
// - to_delete 包含一些从 1 到 1000、各不相同的值。
//
// 【算法思路】
// 先将 to_delete 中的待删节点值存入布尔数组（或哈希集合）s，以 O(1) 时间判断节点是否需要删除。
// 使用后序 DFS 函数 dfs(root)：先递归处理左右子树并更新 root.left 与 root.right；若当前节点需删除，则将其非空的左右孩子作为新树根加入答案，并向上返回空指针以切断父子边；否则返回当前节点。
// 递归结束后，若原根节点 root 未被删除，也将其加入答案列表。
// 【图示推演】
// 示例：root = [1,2,3,4,5,6,7], to_delete = [3,5]
//         1                 删除 3、5 后：
//       ╱   ╲                 1      6    7
//      2     [3]             ╱
//     ╱ ╲   ╱   ╲           2
//    4  [5] 6    7         ╱
//                         4
// 后序回溯：删 5 切断 2.right；删 3 时收集 6、7 并切断 1.right；最后收集根 1
// 【复杂度分析】
// 时间复杂度：O(n)，其中 n 为二叉树节点数，每个节点访问一次。
// 空间复杂度：O(n)，用于存储待删标记与递归调用栈。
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

function delNodes(root: TreeNode | null, to_delete: number[]): Array<TreeNode | null> {
    const s: boolean[] = Array(1001).fill(false);
    for (const x of to_delete) {
        // 标记待删节点值
        s[x] = true;
    }
    const ans: Array<TreeNode | null> = [];
    const dfs = (root: TreeNode | null): TreeNode | null => {
        if (!root) {
            return null;
        }
        // 后序递归处理左右子树
        root.left = dfs(root.left);
        root.right = dfs(root.right);
        // 当前节点不删，直接返回
        if (!s[root.val]) {
            return root;
        }
        if (root.left) {
            // 当前节点待删，收集存活的左孩子
            ans.push(root.left);
        }
        if (root.right) {
            // 当前节点待删，收集存活的右孩子
            ans.push(root.right);
        }
        return null;
    };
    // 若原根节点未被删除，加入答案
    if (dfs(root)) {
        ans.push(root);
    }
    return ans;
}
