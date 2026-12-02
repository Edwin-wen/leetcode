// ============================================================================
// 173. 二叉搜索树迭代器 - 方法二：栈迭代
//
// 【算法思路】
// 使用显式栈模拟递归中序遍历，实现「按需懒加载」：栈中仅保存当前路径上尚未访问的祖先及左链节点，空间降至 O(h)。
// 构造时从 root 出发一路向左压栈，栈顶即为整棵树的最小节点。
// 调用 next() 时弹出栈顶 cur；接着若 cur 存在右子树，则将 cur.right 及其沿途所有左子节点压栈，以保证新栈顶恰好是下一个中序后继，最后返回 cur.val。
// hasNext() 只需判断栈是否非空。
//
// 【图示推演】
// BST: [7, 3, 15, null, null, 9, 20]
//   构造沿左链入栈: stack = [7, 3]
//   next(): 弹出 3 (无右子) -> 返回 3, stack = [7]
//   next(): 弹出 7 (有右子 15) -> 沿 15 左链入栈 [15, 9] -> 返回 7, stack = [15, 9]
//   hasNext(): stack 非空 -> true
//
// 【复杂度分析】
// 时间复杂度：构造均摊、next() 均摊均为 O(1)（每个节点至多入栈、出栈各一次），hasNext() 为 O(1)。
// 空间复杂度：O(h)，其中 h 为二叉搜索树的高度，栈内最多同时存在 h 个节点。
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

class BSTIterator {
    private stack: TreeNode[];

    constructor(root: TreeNode | null) {
        this.stack = [];
        const dfs = (root: TreeNode | null) => {
            if (root == null) {
                return;
            }
            // 初始化压入根的左链，确保栈顶对应最小节点
            this.stack.push(root);
            dfs(root.left);
        };
        dfs(root);
    }

    next(): number {
        // 弹出栈顶并解构出值与右孩子
        const { val, right } = this.stack.pop();
        if (right) {
            let cur = right;
            // 把右子树沿最左链压栈，维持栈顶为中序下一节点
            while (cur != null) {
                this.stack.push(cur);
                cur = cur.left;
            }
        }
        return val;
    }

    hasNext(): boolean {
        return this.stack.length !== 0;
    }
}

/**
 * Your BSTIterator object will be instantiated and called as such:
 * var obj = new BSTIterator(root)
 * var param_1 = obj.next()
 * var param_2 = obj.hasNext()
 */
