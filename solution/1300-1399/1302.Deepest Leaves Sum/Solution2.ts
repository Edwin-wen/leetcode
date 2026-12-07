// ============================================================================
// 1302. 层数最深叶子节点的和 - 方法二：DFS
// 【题目描述】
// 给你一棵二叉树的根节点 root ，请你返回 层数最深的叶子节点的和 。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：root = [1,2,3,4,5,null,6,7,null,null,null,null,8]
// 输出：15
//
// 示例 2：
//
// 输入：root = [6,7,8,2,7,1,3,9,null,1,4,null,null,null,5]
// 输出：19
//
// 提示：
//
// - 树中节点数目在范围 [1, 10^4] 之间。
//
// - 1
//
// 【算法思路】
// 通过深度优先搜索遍历整棵二叉树，递归时携带当前节点深度，同时全局维护已访问的最大深度 mx 与对应层的节点和 ans。
// 若当前深度大于 mx，则更新 mx 并重置 ans 为当前节点值；若当前深度等于 mx，则将当前节点值累加到 ans 中。
// 【图示推演】
// 示例: root = [1,2,3,4,5,null,6,7,null,null,null,null,8]
// 访问 1(深度1): 1>0 -> mx=1, ans=1
// 访问 2(深度2)->4(深度3)->7(深度4): mx=4, ans=7
// 访问 5(深度3): 3<4 忽略
// 访问 3(深度2)->6(深度3)->8(深度4): 4==mx -> ans=7+8=15
// 【复杂度分析】
// 时间复杂度：O(n)，每个节点访问一次。
// 空间复杂度：O(n)，递归调用栈深度最坏为树的高度 O(n)。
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

function deepestLeavesSum(root: TreeNode | null): number {
    let [ans, mx] = [0, 0];
    const dfs = (root: TreeNode | null, i: number) => {
        if (!root) {
            return;
        }
        // 发现更深层时更新最大深度 mx 并重置 ans
        if (i > mx) {
            mx = i;
            ans = root.val;
        // 深度与最大深度相同时累加节点值
        } else if (i === mx) {
            ans += root.val;
        }
        // 递归搜索左右子树
        dfs(root.left, i + 1);
        dfs(root.right, i + 1);
    };
    dfs(root, 1);
    return ans;
}
