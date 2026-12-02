// ============================================================================
// 1586. 二叉搜索树迭代器 II - 方法二：显式栈中序遍历 + 数组
//
// 【算法思路】
// 1. 当节点数达 10^5 且树退化为左链时，递归中序可能导致调用栈溢出，因此改用显式栈模拟中序遍历。
// 2. 栈帧记录 (node, state)：首次弹出 (state == 0) 时依次压入 (node, 1) 与左子节点 (node.left, 0)；再次弹出 (state == 1) 时将 node.val 写入 nums 并压入右子节点 (node.right, 0)。
// 3. 遍历结束后得到有序数组 nums，指针 i 初值为 -1，前进与回退操作均为 O(1) 下标移动。
//
// 【图示推演】
// BST: 7 的左子为 3，右子为 15 -> 初始栈 [(7, 0)]
// 弹 (7,0) -> 压 (7,1), (3,0) -> 弹 (3,0) -> 压 (3,1), (null,0)
// 弹 (3,1) -> nums=[3] -> 弹 (7,1) -> nums=[3,7], 压 (15,0)
// 最终 nums = [3, 7, 15]，指针 i 在数组上 O(1) 前进与回退
//
// 【复杂度分析】
// - 时间复杂度：构造 O(n)，单次 next/prev/hasNext/hasPrev 均为 O(1)。
// - 空间复杂度：O(n)，用于存储中序数组与显式栈。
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
    private nums: number[];
    private n: number;
    private i: number;

    constructor(root: TreeNode | null) {
        this.nums = [];
        // 显式栈存储 (节点, 状态)，0 表示首次访问，1 表示左子树已处理完
        const stk: [TreeNode | null, number][] = [[root, 0]];
        while (stk.length) {
            const [node, state] = stk.pop()!;
            if (!node) {
                continue;
            }
            if (state === 0) {
                // 先压回当前节点（状态 1），再压入左子节点以保证左-根-右顺序
                stk.push([node, 1]);
                stk.push([node.left, 0]);
                continue;
            }
            // 记录当前节点值后压入右子节点
            this.nums.push(node.val);
            stk.push([node.right, 0]);
        }
        this.n = this.nums.length;
        this.i = -1;
    }

    hasNext(): boolean {
        return this.i < this.n - 1;
    }

    next(): number {
        return this.nums[++this.i];
    }

    hasPrev(): boolean {
        return this.i > 0;
    }

    prev(): number {
        return this.nums[--this.i];
    }
}

/**
 * Your BSTIterator object will be instantiated and called as such:
 * var obj = new BSTIterator(root)
 * var param_1 = obj.hasNext()
 * var param_2 = obj.next()
 * var param_3 = obj.hasPrev()
 * var param_4 = obj.prev()
 */
