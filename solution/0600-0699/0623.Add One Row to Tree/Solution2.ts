// ============================================================================
// 623. 在二叉树中增加一行 - 方法二：BFS
//
// 【题目描述】
// 给定一个二叉树的根 root 和两个整数 val 和 depth ，在给定的深度 depth 处添加一个值为 val 的节点行。
//
// 注意，根节点 root 位于深度 1 。
//
// 加法规则如下:
//
// - 给定整数 depth，对于深度为 depth - 1 的每个非空树节点 cur ，创建两个值为 val 的树节点作为 cur 的左子树根和右子树根。
//
// - cur 原来的左子树应该是新的左子树根的左子树。
//
// - cur 原来的右子树应该是新的右子树根的右子树。
//
// - 如果 depth == 1 意味着 depth - 1 根本没有深度，那么创建一个树节点，值 val 作为整个原始树的新根，而原始树就是新根的左子树。
//
// 示例 1:
//
// [图示见题面]
//
// 输入: root = [4,2,6,3,1,5], val = 1, depth = 2
// 输出: [4,1,1,2,null,null,6,3,1,5]
//
// 示例 2:
//
// [图示见题面]
//
// 输入: root = [4,2,null,3,1], val = 1, depth = 3
// 输出: [4,2,null,1,1,3,null,null,1]
//
// 提示:
//
// - 节点数在 [1, 10^4] 范围内
//
// - 树的深度在 [1, 10^4]范围内
//
// - -100 <= Node.val <= 100
//
// - -10^5 <= val <= 10^5
//
// - 1 <= depth <= the depth of tree + 1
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
