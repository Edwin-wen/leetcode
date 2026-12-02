// ============================================================================
// 590. N 叉树的后序遍历 - 方法二：迭代（栈实现）
//
// 【算法思路】
// 后序遍历顺序为「左 -> 右 -> 根」，将其整体反转恰好对应「根 -> 右 -> 左」。
// 借助显式栈从根开始弹出节点写入答案，并按从左到右的顺序压入子节点（这样右子树会先被弹出），最终将序列反转（或直接头插）即可。
//
// 【图示推演】
//   树: 1 -> [3, 2, 4],  3 -> [5, 6]
//   栈按「根-右-左」弹出: 1 -> 4 -> 2 -> 3 -> 6 -> 5
//   整体反转得到后序: [5, 6, 3, 2, 4, 1]
//
// 【复杂度分析】
// 时间复杂度 O(n)，空间复杂度 O(n)，其中 n 为节点数。
// ============================================================================

/**
 * Definition for node.
 * class Node {
 *     val: number
 *     children: Node[]
 *     constructor(val?: number) {
 *         this.val = (val===undefined ? 0 : val)
 *         this.children = []
 *     }
 * }
 */

function postorder(root: Node | null): number[] {
    const ans: number[] = [];
    if (!root) {
        return ans;
    }
    const stk: Node[] = [root];
    while (stk.length) {
        // 弹出栈顶节点并记录节点值
        const { val, children } = stk.pop()!;
        ans.push(val);
        // 按原顺序将所有孩子入栈，使得最右孩子先被弹出
        stk.push(...children);
    }
    // 反转数组得到后序遍历结果
    return ans.reverse();
}
