// ============================================================================
// 173. 二叉搜索树迭代器 - 方法一：递归
//
// 【算法思路】
// 二叉搜索树（BST）的中序遍历序列恰好是严格递增序列。
// 在构造函数中一次性递归执行「左 -> 根 -> 右」中序遍历，将所有节点值按升序存入数组 vals，并初始化读取指针 cur = 0。
// next() 直接返回 vals[cur++]，hasNext() 判断 cur < vals.size()，单次调用均为严格 O(1)。
//
// 【图示推演】
// BST:     7
//         ╱ ╲
//        3   15
//           ╱  ╲
//          9   20
//   构造中序展平 -> vals = [3, 7, 9, 15, 20], cur = 0
//   next()->3 (cur=1), next()->7 (cur=2), hasNext()->true (2<5)
//
// 【复杂度分析】
// 时间复杂度：构造为 O(n)，next() 与 hasNext() 均为 O(1)。
// 空间复杂度：O(n)，需要数组存储树中全部 n 个节点的值。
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
 */
var BSTIterator = function (root) {
    this.cur = 0;
    this.vals = [];
    const inorder = root => {
        if (root) {
            inorder(root.left);
            // 按左中右顺序收集节点值，构造升序序列
            this.vals.push(root.val);
            inorder(root.right);
        }
    };
    inorder(root);
};

/**
 * @return {number}
 */
BSTIterator.prototype.next = function () {
    // 返回当前指针处的值并自增指针
    return this.vals[this.cur++];
};

/**
 * @return {boolean}
 */
BSTIterator.prototype.hasNext = function () {
    // 检查指针是否仍在数组有效范围内
    return this.cur < this.vals.length;
};

/**
 * Your BSTIterator object will be instantiated and called as such:
 * var obj = new BSTIterator(root)
 * var param_1 = obj.next()
 * var param_2 = obj.hasNext()
 */
