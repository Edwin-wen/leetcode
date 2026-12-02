// ============================================================================
// 1586. 二叉搜索树迭代器 II - 方法一：中序遍历 + 数组
//
// 【算法思路】
// 1. 二叉搜索树的中序遍历结果即为严格升序序列。在构造函数中通过递归中序遍历将所有节点值存入数组 nums。
// 2. 维护当前指针 i，初始为 -1（位于所有元素左侧）。
// 3. hasNext 判断 i < n - 1，next 返回 nums[++i]；hasPrev 判断 i > 0，prev 返回 nums[--i]，均在 O(1) 内完成。
//
// 【图示推演】
// BST 中序展开 nums = [3, 7, 9, 15, 20], 初始 i = -1
// next() -> i=0 返回 3 | next() -> i=1 返回 7
// prev() -> i=0 返回 3 | next() -> i=1 返回 7
// hasPrev(): i=1 > 0 为 true | hasNext(): i=1 < 4 为 true
//
// 【复杂度分析】
// - 时间复杂度：构造 O(n)，单次 next/prev/hasNext/hasPrev 均为 O(1)。
// - 空间复杂度：O(n)，用于存储中序序列数组与递归栈。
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
        const dfs = (root: TreeNode | null) => {
            if (!root) {
                return;
            }
            dfs(root.left);
            this.nums.push(root.val);
            dfs(root.right);
        };
        // 构造时通过中序遍历将 BST 展开为升序数组
        dfs(root);
        this.n = this.nums.length;
        this.i = -1;
    }

    hasNext(): boolean {
        return this.i < this.n - 1;
    }

    next(): number {
        // 指针右移一位并返回对应中序元素
        return this.nums[++this.i];
    }

    hasPrev(): boolean {
        return this.i > 0;
    }

    prev(): number {
        // 指针左移一位并返回对应中序元素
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
