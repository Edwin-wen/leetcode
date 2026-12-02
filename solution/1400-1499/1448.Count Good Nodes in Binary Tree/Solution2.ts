// ============================================================================
// 1448. 统计二叉树中好节点的数目 - 方法二：显式栈迭代遍历
// 【算法思路】
// 当二叉树退化为长度 10^5 的链时，递归可能栈溢出，因此使用显式栈模拟先序遍历。
// 栈中每个元素保存 (节点, 到达该节点前的路径最大值 mx)；弹出后若 mx <= node.val 则计数并更新 mx，再依次将右子节点、左子节点连同更新后的 mx 压栈。
// 【图示推演】
// root = [3, 1, 4, 3, null, 1, 5]
// 初始入栈 (3, -inf) -> 弹出 3: ans=1, mx=3, 压入 (4, 3), (1, 3)
// 弹出 (1, 3): 1<3, 压入 (3, 3) -> 弹出 (3, 3): ans=2
// 弹出 (4, 3): ans=3, mx=4, 压入 (5, 4), (1, 4) -> 最终 ans=4
// 【复杂度分析】
// 时间复杂度 O(n)，空间复杂度 O(n)，其中 n 为二叉树节点数。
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

function goodNodes(root: TreeNode | null): number {
    let ans = 0;
    // 显式栈初始化为 [根节点, 极小值]
    const stk: [TreeNode | null, number][] = [[root, -1e6]];
    while (stk.length) {
        const [node, limit] = stk.pop()!;
        if (!node) {
            continue;
        }
        let mx = limit;
        // 当前节点值不小于路径最大值 mx，计数并更新 mx
        if (mx <= node.val) {
            ++ans;
            mx = node.val;
        }
        // 先压右子节点再压左子节点
        stk.push([node.right, mx]);
        stk.push([node.left, mx]);
    }
    return ans;
}
