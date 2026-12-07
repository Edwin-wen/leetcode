// ============================================================================
// 1382. 将二叉搜索树变平衡 - 方法一：中序遍历 + 构造平衡二叉树
// 【题目描述】
// 给你一棵二叉搜索树，请你返回一棵 平衡后 的二叉搜索树，新生成的树应该与原来的树有着相同的节点值。如果有多种构造方法，请你返回任意一种。
//
// 如果一棵二叉搜索树中，每个节点的两棵子树高度差不超过 1 ，我们就称这棵二叉搜索树是 平衡的 。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：root = [1,null,2,null,3,null,4,null,null]
// 输出：[2,1,3,null,null,null,4]
// 解释：这不是唯一的正确答案，[3,1,4,null,2,null,null] 也是一个可行的构造方案。
//
// 示例 2：
//
// [图示见题面]
//
// 输入: root = [2,1,3]
// 输出: [2,1,3]
//
// 提示：
//
// - 树节点的数目在 [1, 10^4] 范围内。
//
// - 1 <= Node.val <= 10^5
//
// 【算法思路】
// 二叉搜索树（BST）的中序遍历结果是一个严格递增的有序序列。
// 先通过中序 DFS 将原树所有节点值收集到数组 nums 中；再编写分治函数 build(i, j) 根据区间 [i, j] 重建平衡 BST。
// 每次选取区间中点 mid = (i + j) >> 1 作为当前根节点，递归构建左子树 [i, mid - 1] 与右子树 [mid + 1, j]，可保证左右子树节点数相差不超过 1，从而得到平衡 BST。
// 【图示推演】
// 原树: 1 -> 2 -> 3 -> 4 (右斜链)
// 中序遍历得到有序数组: nums = [1, 2, 3, 4]
// build(0, 3): mid=1 (值 2) 为根
//   左子树 build(0, 0) -> 节点 1
//   右子树 build(2, 3) -> mid=2 (值 3) 为根, 右孩子为节点 4
// 【复杂度分析】
// 时间复杂度：O(n)，中序遍历与重建树各访问每个节点一次。
// 空间复杂度：O(n)，用于存储有序数组 nums 及递归栈空间。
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

function balanceBST(root: TreeNode | null): TreeNode | null {
    const nums: number[] = [];
    const dfs = (root: TreeNode | null): void => {
        if (root == null) {
            return;
        }
        dfs(root.left);
        // 中序遍历提取有序节点值数组
        nums.push(root.val);
        dfs(root.right);
    };
    const build = (i: number, j: number): TreeNode | null => {
        if (i > j) {
            return null;
        }
        // 以区间中点为根，保证左右子树节点数尽量均等
        const mid: number = (i + j) >> 1;
        const left: TreeNode | null = build(i, mid - 1);
        const right: TreeNode | null = build(mid + 1, j);
        // 递归建树并组装当前节点
        return new TreeNode(nums[mid], left, right);
    };
    dfs(root);
    return build(0, nums.length - 1);
}
