// ============================================================================
// 589. N 叉树的前序遍历 - 方法二：迭代（栈实现）
//
// 【算法思路】
// 使用显式栈模拟前序遍历：先将根节点入栈。
// 每次从栈顶弹出节点并将其值加入结果列表，随后按从右到左的逆序将所有子节点入栈，从而保证最左子节点最先被弹出。
//
// 【图示推演】
//   树: 1 -> [3, 2, 4],  3 -> [5, 6]
//   stk=[1] -> 弹 1, 逆序压 4,2,3 -> stk=[4, 2, 3]
//   弹 3, 逆序压 6,5 -> stk=[4, 2, 6, 5] -> 依次弹 5, 6, 2, 4 -> [1,3,5,6,2,4]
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

function preorder(root: Node | null): number[] {
    const ans: number[] = [];
    // 空树直接返回空数组
    if (!root) {
        return ans;
    }
    const stk: Node[] = [root];
    while (stk.length) {
        // 出栈当前节点并写入 val
        const { val, children } = stk.pop()!;
        ans.push(val);
        // 倒序压栈孩子节点以模拟前序顺序
        for (let i = children.length - 1; i >= 0; i--) {
            stk.push(children[i]);
        }
    }
    return ans;
}
