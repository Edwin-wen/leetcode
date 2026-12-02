// ============================================================================
// 538. 把二叉搜索树转换为累加树 - 方法三：显式栈反中序遍历
//
// 【算法思路】
// 当树退化为长度为 10^4 的右侧单链时，递归反中序遍历存在栈溢出风险；改用显式栈模拟「右-根-左」遍历顺序。
// 栈中存储 (node, state)：state == 0 表示首次访问，先压入 (node, 1) 再压入右孩子 (node.right, 0)，确保右子树先被处理；
// 当弹出 state == 1 的节点时，右子树中所有更大值均已累加进 s，此时更新 s += node.val、写回 node.val = s，再压入左孩子 (node.left, 0)。
//
// 【图示推演】
// 示例：root = [1, 0, 2]，初始栈 [(1, 0)], s = 0
// 弹 (1,0) -> 压 (1,1), (2,0); 弹 (2,0) -> 压 (2,1)
// 弹 (2,1) -> s=2, 2.val=2; 弹 (1,1) -> s=3, 1.val=3, 压 (0,0)
// 弹 (0,0) -> 压 (0,1); 弹 (0,1) -> s=3, 0.val=3 -> 返回原树根
//
// 【复杂度分析】
// - 时间复杂度：O(n)，每个节点至多入栈和出栈各两次。
// - 空间复杂度：O(n)，显式栈最多同时保存 O(n) 个节点状态帧。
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
 * @return {TreeNode}
 */
var convertBST = function (root) {
    let s = 0;
    // 用显式栈模拟反中序遍历避免递归栈溢出
    const stk = [[root, 0]];
    while (stk.length) {
        const [node, state] = stk.pop();
        if (!node) {
            continue;
        }
        // 首次出栈重压 [node, 1] 并压入右孩子
        if (state === 0) {
            stk.push([node, 1]);
            stk.push([node.right, 0]);
            continue;
        }
        // 右子树完成后累加写回当前节点值，并把左孩子入栈
        s += node.val;
        node.val = s;
        stk.push([node.left, 0]);
    }
    return root;
};
