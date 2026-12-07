// ============================================================================
// 3157. 找到具有最小和的树的层数 - 方法一：广度优先搜索（层序遍历）
//
// 【题目描述】
// 给定一棵二叉树的根 root，其中每个节点有一个值，返回树中 层和最小 的层数（如果相等，返回 最低 的层数）。
//
// 注意 树的根节点在第一层，其它任何节点的层数是它到根节点的距离+1。
//
// 示例 1：
//
// 输入：root = [50,6,2,30,80,7]
//
// 输出：2
//
// 解释：
//
// [图示见题面]
//
// 示例 2：
//
// 输入：root = [36,17,10,null,null,24]
//
// 输出：3
//
// 解释：
//
// [图示见题面]
//
// 示例 3：
//
// 输入：root = [5,null,5,null,5]
//
// 输出：1
//
// 解释：
//
// [图示见题面]
//
// 提示：
//
// - 树中节点数量的范围是 [1, 10^5]。
//
// - 1 <= Node.val <= 10^9
//
// 【算法思路】
// 利用队列对二叉树进行层序遍历（BFS），层号从 1 开始递增。
// 每次遍历当前层的全部节点并累加其节点值之和 t，同时将下一层子节点入队。
// 当当前层和 t 严格小于历史最小和 s 时更新 s 和答案层数 ans（严格小于保证了层和相等时保留较浅层数）。
//
// 【图示推演】
// 以 root = [50, 6, 2, 30, 80, 7] 为例：
//   第 1 层: [50]          -> 和 t = 50 -> 更新 min_s = 50, ans = 1
//   第 2 层: [6, 2]        -> 和 t = 8  -> 更新 min_s = 8,  ans = 2
//   第 3 层: [30, 80, 7]   -> 和 t = 117 -> 117 >= 8，不更新
//   最终返回层号 2。
//
// 【复杂度分析】
// 时间复杂度：O(n)，其中 n 为二叉树节点总数，每个节点恰好入队出队一次。
// 空间复杂度：O(n)，队列中最多同时存储二叉树最宽一层的节点。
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

function minimumLevel(root: TreeNode | null): number {
    const q: TreeNode[] = [root];
    let s = Infinity;
    let ans = 0;
    // 逐层遍历二叉树，用新数组 qq 收集下一层节点
    for (let level = 1; q.length; ++level) {
        const qq: TreeNode[] = [];
        let t = 0;
        // 累加当前层所有节点的值并将非空子节点加入下一层队列
        for (const { val, left, right } of q) {
            t += val;
            left && qq.push(left);
            right && qq.push(right);
        }
        // 严格小于时更新最小层和与答案层号
        if (s > t) {
            s = t;
            ans = level;
        }
        q.splice(0, q.length, ...qq);
    }
    return ans;
}
