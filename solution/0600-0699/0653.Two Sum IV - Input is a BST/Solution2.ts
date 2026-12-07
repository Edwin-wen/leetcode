// ============================================================================
// 653. 两数之和 IV - 输入二叉搜索树 - 方法二：哈希表 + BFS
//
// 【题目描述】
// 给定一个二叉搜索树 root 和一个目标结果 k，如果二叉搜索树中存在两个元素且它们的和等于给定的目标结果，则返回 true。
//
// 示例 1：
//
// [图示见题面]
//
// 输入: root = [5,3,6,2,4,null,7], k = 9
// 输出: true
//
// 示例 2：
//
// [图示见题面]
//
// 输入: root = [5,3,6,2,4,null,7], k = 28
// 输出: false
//
// 提示:
//
// - 二叉树的节点个数的范围是 [1, 10^4].
//
// - -10^4 <= Node.val <= 10^4
//
// - 题目数据保证，输入的 root 是一棵 有效 的二叉搜索树
//
// - -10^5 <= k <= 10^5
//
// 【算法思路】
// 将方法一的递归深度优先遍历替换为基于队列的广度优先遍历（层序遍历），避免树退化成单链时产生过深的递归调用栈。
// 将根节点入队后不断从队首弹出节点，检查其补数（或预先存入的期望补数）是否已出现在哈希集合 vis 中：若命中则返回 true，否则登记当前节点并将其非空左右子节点依次入队。
//
// 【图示推演】
// 示例：root = [5, 3, 6, 2, 4, null, 7], k = 9
// 初始队列 q = [5], vis = {}
// 弹出 5 -> 9-5=4 未命中 -> vis={5}, q=[3, 6]
// 弹出 3 -> 9-3=6 未命中 -> vis={5,3}, q=[6, 2, 4]
// 弹出 6 -> 9-6=3 命中 vis 中的 3 -> 返回 true
//
// 【复杂度分析】
// - 时间复杂度：O(n)，其中 n 为树节点数，每个节点出入队及哈希表操作各一次。
// - 空间复杂度：O(n)，队列与哈希集合均最多存储 O(n) 个节点元素。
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

function findTarget(root: TreeNode | null, k: number): boolean {
    const q = [root];
    const vis = new Set<number>();
    // 广度优先逐层弹出队列节点
    while (q.length) {
        for (let n = q.length; n; --n) {
            const { val, left, right } = q.shift();
            // 先查补数 k - val 是否出现，再把 val 存入集合
            if (vis.has(k - val)) {
                return true;
            }
            vis.add(val);
            // 将非空的左右子节点依次加入队尾
            left && q.push(left);
            right && q.push(right);
        }
    }
    return false;
}
