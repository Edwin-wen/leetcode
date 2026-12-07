// clang-format off
// ============================================================================
// 173. 二叉搜索树迭代器 - 方法一：递归
//
// 【题目描述】
// 实现一个二叉搜索树迭代器类BSTIterator ，表示一个按中序遍历二叉搜索树（BST）的迭代器：
//
// - BSTIterator(TreeNode root) 初始化 BSTIterator 类的一个对象。BST 的根节点 root 会作为构造函数的一部分给出。指针应初始化为一个不存在于 BST 中的数字，且该数字小于 BST 中的任何元素。
//
// - boolean hasNext() 如果向指针右侧遍历存在数字，则返回 true ；否则返回 false 。
//
// - int next()将指针向右移动，然后返回指针处的数字。
//
// 注意，指针初始化为一个不存在于 BST 中的数字，所以对 next() 的首次调用将返回 BST 中的最小元素。
//
// 你可以假设 next() 调用总是有效的，也就是说，当调用 next() 时，BST 的中序遍历中至少存在一个下一个数字。
//
// 示例：
//
// [图示见题面]
//
// 输入
// ["BSTIterator", "next", "next", "hasNext", "next", "hasNext", "next", "hasNext", "next", "hasNext"]
// [[[7, 3, 15, null, null, 9, 20]], [], [], [], [], [], [], [], [], []]
// 输出
// [null, 3, 7, true, 9, true, 15, true, 20, false]
//
// 解释
// BSTIterator bSTIterator = new BSTIterator([7, 3, 15, null, null, 9, 20]);
// bSTIterator.next(); // 返回 3
// bSTIterator.next(); // 返回 7
// bSTIterator.hasNext(); // 返回 True
// bSTIterator.next(); // 返回 9
// bSTIterator.hasNext(); // 返回 True
// bSTIterator.next(); // 返回 15
// bSTIterator.hasNext(); // 返回 True
// bSTIterator.next(); // 返回 20
// bSTIterator.hasNext(); // 返回 False
//
// 提示：
//
// - 树中节点的数目在范围 [1, 10^5] 内
//
// - 0
//
// - 最多调用 10^5 次 hasNext 和 next 操作
//
// 进阶：
//
// - 你可以设计一个满足下述条件的解决方案吗？next() 和 hasNext() 操作均摊时间复杂度为 O(1) ，并使用 O(h) 内存。其中 h 是树的高度。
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
// clang-format on

/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
class BSTIterator {
    private int cur = 0;
    private List<Integer> vals = new ArrayList<>();

    public BSTIterator(TreeNode root) {
        // 初始化时通过中序遍历把全部节点值收集到升序列表中
        inorder(root);
    }

    public int next() {
        // O(1) 返回当前最小值并前移指针
        return vals.get(cur++);
    }

    public boolean hasNext() {
        return cur < vals.size();
    }

    private void inorder(TreeNode root) {
        if (root != null) {
            inorder(root.left);
            // 中序核心：先左子树、再当前节点、后右子树
            vals.add(root.val);
            inorder(root.right);
        }
    }
}

/**
 * Your BSTIterator object will be instantiated and called as such:
 * BSTIterator obj = new BSTIterator(root);
 * int param_1 = obj.next();
 * boolean param_2 = obj.hasNext();
 */