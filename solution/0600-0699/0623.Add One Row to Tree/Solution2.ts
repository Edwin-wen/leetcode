// ============================================================================
// 623. 在二叉树中增加一行 - 方法二：BFS
//
// 【算法思路】
// 同样先特判 depth == 1 创建新根节点。
// 当 depth > 1 时，使用队列按层进行广度优先遍历，记录当前层数 i；当推进至第 depth - 1 层时，对该层每个节点将其原左、右子树分别挂到新建的 val 节点之下，再更新该节点的左右指针。
//
// 【图示推演】
// root = [4, 2, null, 3, 1], val = 1, depth = 3
//   第 1 层入队: [4]
//   第 2 层出队 4, 入队: [2]
//   第 2 层 == depth - 1: 为节点 2 创建新左(1)->left=3 与新右(1)->right=null
//   (注: 节点 2 原右空也会生成值为 1 的右子节点)
//
// 【复杂度分析】
// 时间复杂度 O(n)，空间复杂度 O(n)（队列最多容纳一层的节点数），其中 n 为二叉树节点数。
//
// 【语言实现说明】
// TypeScript 版本只执行 depth - 2 轮层序推进，使队列正好停留在第 depth - 1 层的全部节点上，随后直接遍历队列批量插行，省去了多余深度的遍历。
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

function addOneRow(root: TreeNode | null, val: number, depth: number): TreeNode | null {
    // depth 为 1 时返回新的根节点
    if (depth === 1) {
        return new TreeNode(val, root);
    }

    const queue = [root];
    // 精确推进 depth - 2 层，使队列最终恰好保存第 depth - 1 层节点
    for (let i = 1; i < depth - 1; i++) {
        const n = queue.length;
        for (let j = 0; j < n; j++) {
            const { left, right } = queue.shift();
            left && queue.push(left);
            right && queue.push(right);
        }
    }
    // 统一为第 depth - 1 层的所有节点接入新行节点
    for (const node of queue) {
        node.left = new TreeNode(val, node.left);
        node.right = new TreeNode(val, null, node.right);
    }
    return root;
}
