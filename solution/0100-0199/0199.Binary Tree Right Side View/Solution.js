// ============================================================================
// 199. 二叉树的右视图 - 方法一：BFS（右先左后层序遍历）
//
// 【算法思路】
// 站在二叉树右侧所能看到的节点，即每一层最右侧的节点。
// 使用 BFS 层序遍历：在扩展每一层节点时，刻意先将右子节点入队、再将左子节点入队。这样每一层的节点在队列中恰好是「从右到左」排列的。
// 因此每层开始前，队头元素就是当前层最右侧的节点，直接将其值加入答案，随后一次性弹出本层全部节点并将它们的孩子按「先右后左」入队。
//
// 【图示推演】
// 示例：root = [1, 2, 3, null, 5, null, 4]
// 层 0 队列：[1]       -> 队头 1 加入 ans=[1] -> 先入右 3 再入左 2
// 层 1 队列：[3, 2]    -> 队头 3 加入 ans=[1, 3] -> 3 入右 4；2 入右 5
// 层 2 队列：[4, 5]    -> 队头 4 加入 ans=[1, 3, 4] -> 无子节点，结束
//
// 【复杂度分析】
// - 时间复杂度：O(n)，每个节点入队出队各一次（n 为树节点总数）。
// - 空间复杂度：O(n)，队列最多存储一层的节点数，最坏为 O(n)。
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
 * @return {number[]}
 */
var rightSideView = function (root) {
    const ans = [];
    if (!root) {
        return ans;
    }
    const q = [root];
    while (q.length > 0) {
        // 本层最左侧（即树中最右侧）的队头节点加入右视图答案
        ans.push(q[0].val);
        const nq = [];
        for (const { left, right } of q) {
            // 优先收集右子节点，保证下一层数组的首元素仍为最右节点
            if (right) {
                nq.push(right);
            }
            // 随后收集左子节点
            if (left) {
                nq.push(left);
            }
        }
        q.length = 0;
        q.push(...nq);
    }
    return ans;
};
