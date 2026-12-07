// ============================================================================
// 2265. 统计值等于子树平均值的节点数 - 方法一：DFS
//
// 【题目描述】
// 给你一棵二叉树的根节点 root ，找出并返回满足要求的节点数，要求节点的值等于其 子树 中值的 平均值 。
//
// 注意：
//
// - n 个元素的平均值可以由 n 个元素 求和 然后再除以 n ，并 向下舍入 到最近的整数。
//
// - root 的 子树 由 root 和它的所有后代组成。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：root = [4,8,5,0,1,null,6]
// 输出：5
// 解释：
// 对值为 4 的节点：子树的平均值 (4 + 8 + 5 + 0 + 1 + 6) / 6 = 24 / 6 = 4 。
// 对值为 5 的节点：子树的平均值 (5 + 6) / 2 = 11 / 2 = 5 。
// 对值为 0 的节点：子树的平均值 0 / 1 = 0 。
// 对值为 1 的节点：子树的平均值 1 / 1 = 1 。
// 对值为 6 的节点：子树的平均值 6 / 1 = 6 。
//
// 示例 2：
//
// [图示见题面]
//
// 输入：root = [1]
// 输出：1
// 解释：对值为 1 的节点：子树的平均值 1 / 1 = 1。
//
// 提示：
//
// - 树中节点数目在范围 [1, 1000] 内
//
// - 0 <= Node.val <= 1000
//
// 【算法思路】
// 采用后序遍历（DFS），让每次递归返回当前子树的二元组 (子树节点值之和 s, 子树节点总数 n)。
// 空节点返回 (0, 0)；非空节点合并左右子树结果并加上自身，若 floor(s / n) == root.val，则将答案计数加 1。
//
// 【图示推演】
// 以 root = [4, 8, 5, 0, 1, null, 6] 为例（后序汇总）：
//   叶节点 0 -> (0,1), 0/1==0 满足；叶节点 1 -> (1,1), 1/1==1 满足
//   节点 8   -> (0+1+8, 1+1+1) = (9,3), 9/3=3 != 8 不满足
//   叶节点 6 -> (6,1), 6/1==6 满足；节点 5 -> (11,2), 11/2==5 满足
//   根节点 4 -> (9+11+4, 3+2+1) = (24,6), 24/6==4 满足 -> 总计 ans = 5
//
// 【复杂度分析】
// 时间复杂度：O(n)，每个节点仅访问一次，其中 n 为二叉树节点数。
// 空间复杂度：O(n)，最坏情况下递归调用栈深度为 n。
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

function averageOfSubtree(root: TreeNode | null): number {
    let ans: number = 0;
    const dfs = (root: TreeNode | null): [number, number] => {
        if (!root) {
            return [0, 0];
        }
        const [ls, ln] = dfs(root.left);
        const [rs, rn] = dfs(root.right);
        // 汇总当前子树的节点值之和与节点总数
        const s = ls + rs + root.val;
        const n = ln + rn + 1;
        // 判断当前节点值是否等于子树平均值（向下取整）
        if (Math.floor(s / n) === root.val) {
            ++ans;
        }
        // 向上层返回当前子树的 [节点和, 节点数]
        return [s, n];
    };
    dfs(root);
    return ans;
}
