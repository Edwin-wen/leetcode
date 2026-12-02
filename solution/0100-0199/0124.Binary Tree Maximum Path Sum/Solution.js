// ============================================================================
// 124. 二叉树中的最大路径和 - 方法一：递归
//
// 【算法思路】
// 二叉树中任意一条路径必然有唯一的「最高点」（即路径上最靠近根的节点），路径在该节点处可能同时连接左子树的一条向下链和右子树的一条向下链。
// 定义 dfs(node) 返回以 node 为起点、向子树方向延伸的「单侧最大链和」（负贡献则舍弃并截断为 0）。
// 在后序遍历拿到左右子树的非负最大贡献 left、right 后，以当前节点为最高点的完整路径和为 node.val + left + right，用它更新全局最大值 ans；而向上返回给父节点时只能选左右中较大的一条链，即 node.val + max(left, right)。
//
// 【图示推演】
// 示例：root = [-10, 9, 20, null, null, 15, 7]
//        -10
//       ╱   ╲
//      9    20
//          ╱  ╲
//         15   7
// dfs(15)=15, dfs(7)=7 -> 节点20处 ans=max(-inf, 20+15+7)=42, 返回 20+15=35
// 节点-10处: left=max(0,9)=9, right=max(0,35)=35, ans=max(42, -10+9+35)=42 -> 返回 42
//
// 【复杂度分析】
// - 时间复杂度：O(n)，每个节点仅被递归访问一次，n 为节点总数。
// - 空间复杂度：O(n)，递归调用栈深度最坏可达树高 O(n)。
// ============================================================================

/**
 * Definition for a binary tree node.
 * function TreeNode(val, left, right) {
 *     this.val = (val===undefined ? 0 : val)
 *     this.left = (left===undefined ? null : left)
 *     this.right = (right===undefined ? null : right)
 * }
 */
/**
 * @param {TreeNode} root
 * @return {number}
 */
var maxPathSum = function (root) {
    // 初始化全局最大路径和低于最小可能节点值 -1000
    let ans = -1001;
    const dfs = root => {
        if (!root) {
            return 0;
        }
        // 左右子树最大单链和若为负则取 0 舍弃
        const left = Math.max(0, dfs(root.left));
        const right = Math.max(0, dfs(root.right));
        // 更新以当前节点为拐点的最大路径和
        ans = Math.max(ans, left + right + root.val);
        // 返回单侧最大延伸和给上层节点
        return Math.max(left, right) + root.val;
    };
    dfs(root);
    return ans;
};
