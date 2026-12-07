// ============================================================================
// 1373. 二叉搜索子树的最大键值和 - 方法一：DFS
// 【题目描述】
// 给你一棵以 root 为根的 二叉树 ，请你返回 任意 二叉搜索子树的最大键值和。
//
// 二叉搜索树的定义如下：
//
// - 任意节点的左子树中的键值都 小于 此节点的键值。
//
// - 任意节点的右子树中的键值都 大于 此节点的键值。
//
// - 任意节点的左子树和右子树都是二叉搜索树。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：root = [1,4,3,2,4,2,5,null,null,null,null,null,null,4,6]
// 输出：20
// 解释：键值为 3 的子树是和最大的二叉搜索树。
//
// 示例 2：
//
// [图示见题面]
//
// 输入：root = [4,3,null,1,2]
// 输出：2
// 解释：键值为 2 的单节点子树是和最大的二叉搜索树。
//
// 示例 3：
//
// 输入：root = [-4,-2,-5]
// 输出：0
// 解释：所有节点键值都为负数，和最大的二叉搜索树为空。
//
// 示例 4：
//
// 输入：root = [2,1,3]
// 输出：6
//
// 示例 5：
//
// 输入：root = [5,4,8,3,null,6,3]
// 输出：7
//
// 提示：
//
// - 每棵树有 1 到 40000 个节点。
//
// - 每个节点的键值在 [-4 * 10^4 , 4 * 10^4] 之间。
//
// 【算法思路】
// 后序遍历返回四元组 (isBST, minVal, maxVal, sum)，分别表示当前子树是否为 BST、最小值、最大值及节点键值和；空树返回 (1, +inf, -inf, 0)。
// 若左右子树均为 BST 且 lmax < root.val < rmin，则当前子树是合法 BST，累加键值和并更新全局最大答案，否则返回非 BST 标记。
// 【图示推演】
// 子树 [3, 2, 5, null, null, 4, 6]:
// 左(2): (1,2,2,2); 右(5->4,6): (1,4,6,15)
// 根(3): 2 < 3 < 4 成立 -> 合法 BST，和 = 2+15+3 = 20，更新 ans = 20
// 【复杂度分析】
// 时间复杂度：O(n)，空间复杂度：O(h)，其中 n 为节点数，h 为树高。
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

function maxSumBST(root: TreeNode | null): number {
    const inf = 1 << 30;
    let ans = 0;
    const dfs = (root: TreeNode | null): [boolean, number, number, number] => {
        if (!root) {
            // 空树返回合法 BST 标记与哨兵最值
            return [true, inf, -inf, 0];
        }
        const [lbst, lmi, lmx, ls] = dfs(root.left);
        const [rbst, rmi, rmx, rs] = dfs(root.right);
        // 判断当前子树是否满足 BST 条件
        if (lbst && rbst && lmx < root.val && root.val < rmi) {
            const s = ls + rs + root.val;
            // 更新全局最大 BST 键值和
            ans = Math.max(ans, s);
            return [true, Math.min(lmi, root.val), Math.max(rmx, root.val), s];
        }
        return [false, 0, 0, 0];
    };
    dfs(root);
    return ans;
}
