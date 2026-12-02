// ============================================================================
// 606. 根据二叉树创建字符串 - 方法一：递归前序遍历
//
// 【算法思路】
// 按前序遍历构造带括号的字符串，根据左右子树的空缺情况分四类处理：
// 1. 空节点返回空串；2. 叶子节点只返回节点值；3. 仅右子树为空时，只需用括号包裹左子树；4. 否则无论左子树是否为空，均先写括号包左子树，再写括号包右子树（左空右非空时自然保留 ()）。
//
// 【图示推演】
// 示例 root = [1, 2, 3, null, 4]:
//       1
//      ╱ ╲
//     2   3
//      ╲
//       4
//   dfs(4) = 「4」
//   dfs(2) = 「2() (4)」 -> 「2()(4)」 (左空右非空保留空括号)
//   dfs(3) = 「3」
//   dfs(1) = 「1(2()(4))(3)」
//
// 【复杂度分析】
// 时间复杂度 O(n)（若每次拼接产生新串最坏 O(n^2)，使用可变缓冲写入为 O(n)），空间复杂度 O(n)，其中 n 为节点数。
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

function tree2str(root: TreeNode | null): string {
    // 空节点返回空串
    if (root == null) {
        return '';
    }
    // 叶子节点仅返回节点值
    if (root.left == null && root.right == null) {
        return `${root.val}`;
    }
    // 非叶子必输出左括号对，右子树存在时再追加右括号对
    return `${root.val}(${root.left ? tree2str(root.left) : ''})${
        root.right ? `(${tree2str(root.right)})` : ''
    }`;
}
