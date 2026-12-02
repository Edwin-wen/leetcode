// ============================================================================
// 590. N 叉树的后序遍历 - 方法三：显式栈
//
// 【算法思路】
// 为避免 N 叉树深度高达 1000 时递归爆栈，改用显式栈迭代完成遍历。
// 弹出栈顶节点后先写入其值，再按从左到右顺序将子节点入栈，得到「根-右-左」遍历序；最后整体反转（或头插）即还原为「左-右-根」后序遍历。
//
// 【图示推演】
//   stk=[1] -> 弹 1, 正序压 3,2,4 -> stk=[3,2,4]
//   弹 4 -> 弹 2 -> 弹 3, 压 5,6 -> 弹 6 -> 弹 5
//   弹出序列 [1, 4, 2, 3, 6, 5] 反转 -> [5, 6, 3, 2, 4, 1]
//
// 【复杂度分析】
// 时间复杂度 O(n)，空间复杂度 O(n)，其中 n 为节点总数。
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
        // 出栈并记录节点值
        const { val, children } = stk.pop()!;
        ans.push(val);
        // 将子节点按从左到右顺序压入栈中
        stk.push(...children);
    }
    // 调用 reverse() 得到后序遍历结果
    return ans.reverse();
}
