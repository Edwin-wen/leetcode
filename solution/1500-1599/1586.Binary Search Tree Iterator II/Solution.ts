// ============================================================================
// 1586. 二叉搜索树迭代器 II - 方法一：中序遍历 + 数组
//
// 【题目描述】
// 实现二叉搜索树（BST）的中序遍历迭代器 BSTIterator 类：
//
// - BSTIterator(TreeNode root) 初始化 BSTIterator 类的实例。二叉搜索树的根节点 root 作为构造函数的参数传入。内部指针使用一个不存在于树中且小于树中任意值的数值来初始化。
//
// - boolean hasNext() 如果当前指针在中序遍历序列中，存在右侧数值，返回 true ，否则返回 false 。
//
// - int next() 将指针在中序遍历序列中向右移动，然后返回移动后指针所指数值。
//
// - boolean hasPrev() 如果当前指针在中序遍历序列中，存在左侧数值，返回 true ，否则返回 false 。
//
// - int prev() 将指针在中序遍历序列中向左移动，然后返回移动后指针所指数值。
//
// 注意，虽然我们使用树中不存在的最小值来初始化内部指针，第一次调用 next() 需要返回二叉搜索树中最小的元素。
//
// 你可以假设 next() 和 prev() 的调用总是有效的。即，当 next()/prev() 被调用的时候，在中序遍历序列中一定存在下一个/上一个元素。
//
// 进阶：你可以不提前遍历树中的值来解决问题吗？
//
// 示例 1:
//
// [图示见题面]
//
// 输入
// ["BSTIterator", "next", "next", "prev", "next", "hasNext", "next", "next", "next", "hasNext", "hasPrev", "prev", "prev"]
// [[[7, 3, 15, null, null, 9, 20]], [null], [null], [null], [null], [null], [null], [null], [null], [null], [null], [null], [null]]
// 输出
// [null, 3, 7, 3, 7, true, 9, 15, 20, false, true, 15, 9]
//
// 解释
//  // 划线的元素表示指针当前的位置。
// BSTIterator bSTIterator = new BSTIterator([7, 3, 15, null, null, 9, 20]); // 当前状态为 <u> </u> [3, 7, 9, 15, 20]
// bSTIterator.next(); // 状态变为 [<u>3</u>, 7, 9, 15, 20], 返回 3
// bSTIterator.next(); // 状态变为 [3, <u>7</u>, 9, 15, 20], 返回 7
// bSTIterator.prev(); // 状态变为 [<u>3</u>, 7, 9, 15, 20], 返回 3
// bSTIterator.next(); // 状态变为 [3, <u>7</u>, 9, 15, 20], 返回 7
// bSTIterator.hasNext(); // 返回 true
// bSTIterator.next(); // 状态变为 [3, 7, <u>9</u>, 15, 20], 返回 9
// bSTIterator.next(); // 状态变为 [3, 7, 9, <u>15</u>, 20], 返回 15
// bSTIterator.next(); // 状态变为 [3, 7, 9, 15, <u>20</u>], 返回 20
// bSTIterator.hasNext(); // 返回 false
// bSTIterator.hasPrev(); // 返回 true
// bSTIterator.prev(); // 状态变为 [3, 7, 9, <u>15</u>, 20], 返回 15
// bSTIterator.prev(); // 状态变为 [3, 7, <u>9</u>, 15, 20], 返回 9
//
// 提示:
//
// - 树中节点个数的范围是 [1, 10^5] 。
//
// - 0 <= Node.val <= 10^6
//
// - 最多调用 10^5 次 hasNext、 next、 hasPrev 和 prev 。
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
