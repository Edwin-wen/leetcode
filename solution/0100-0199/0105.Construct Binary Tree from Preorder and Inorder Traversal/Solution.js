// ============================================================================
// 105. 从前序与中序遍历序列构造二叉树 - 方法一：哈希表 + 分治递归
//
// 【算法思路】
// 前序遍历的顺序为「根 -> 左子树 -> 右子树」，中序遍历为「左子树 -> 根 -> 右子树」。
// 1. 题目保证节点值互不相同，先用哈希表 d 预处理中序序列中每个值对应的下标，实现 O(1) 定位根节点；
// 2. 设计递归函数 dfs(i, j, n)，表示以 preorder[i..i+n-1] 和 inorder[j..j+n-1] 构造长度为 n 的子树：
//    - 取当前前序首元素 v = preorder[i] 作为根，查表得其在中序中的下标 k = d[v]；
//    - 左子树节点数为 left_len = k - j，右子树节点数为 n - 1 - left_len；
//    - 递归构造左子树 dfs(i + 1, j, k - j) 与右子树 dfs(i + 1 + k - j, k + 1, n - 1 - (k - j))。
//
// 【图示推演】
// 以 preorder = [3, 9, 20, 15, 7], inorder = [9, 3, 15, 20, 7] 为例：
// 根节点 v = preorder[0] = 3，在中序下标 k = 1：
//   preorder: [3] | [9] | [20, 15, 7]   (左长 k-j = 1，右长 5-1-1 = 3)
//   inorder:  [9] | [3] | [15, 20, 7]
//              ╱           ╲
//         左子树 [9]     右子树 [20,15,7] -> 根 20，左 15，右 7
//
// 【复杂度分析】
// 时间复杂度：O(n)，哈希表预处理与每个节点构造均为常数时间；空间复杂度：O(n)，哈希表及递归栈空间。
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
 * @param {number[]} preorder
 * @param {number[]} inorder
 * @return {TreeNode}
 */
var buildTree = function (preorder, inorder) {
    const d = new Map();
    const n = inorder.length;
    // 预处理中序数组的值与索引映射
    for (let i = 0; i < n; ++i) {
        d.set(inorder[i], i);
    }
    const dfs = (i, j, n) => {
        // 子区间无节点时返回 null
        if (n <= 0) {
            return null;
        }
        const v = preorder[i];
        // 获取根在中序中的下标 k，划分左右区间长度
        const k = d.get(v);
        const l = dfs(i + 1, j, k - j);
        // 分别递归构建左、右子树区间
        const r = dfs(i + 1 + k - j, k + 1, n - 1 - (k - j));
        return new TreeNode(v, l, r);
    };
    return dfs(0, 0, n);
};
