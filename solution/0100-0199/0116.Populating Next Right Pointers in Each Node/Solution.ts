// ============================================================================
// 116. 填充每个节点的下一个右侧节点指针 - 方法一（TS 实现）：利用父层 next 线索递归
//
// 【题目描述】
// 给定一个 完美二叉树 ，其所有叶子节点都在同一层，每个父节点都有两个子节点。二叉树定义如下：
//
// struct Node {
// int val;
// Node *left;
// Node *right;
// Node *next;
// }
//
// 填充它的每个 next 指针，让这个指针指向其下一个右侧节点。如果找不到下一个右侧节点，则将 next 指针设置为 NULL。
//
// 初始状态下，所有 next 指针都被设置为 NULL。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：root = [1,2,3,4,5,6,7]
// 输出：[1,#,2,3,#,4,5,6,7,#]
// 解释：给定二叉树如图 A 所示，你的函数应该填充它的每个 next 指针，以指向其下一个右侧节点，如图 B 所示。序列化的输出按层序遍历排列，同一层节点由 next 指针连接，'#' 标志着每一层的结束。
//
// 示例 2:
//
// 输入：root = []
// 输出：[]
//
// 提示：
//
// - 树中节点的数量在 [0, 2^12 - 1] 范围内
//
// - -1000 <= node.val <= 1000
//
// 进阶：
//
// - 你只能使用常量级额外空间。
//
// - 使用递归解题也符合要求，本题中递归程序占用的栈空间不算做额外的空间复杂度。
//
// 【算法思路】
// 不同于队列 BFS，本实现直接利用已连好的父层 next 指针完成先序递归连接：
// 1. 若当前节点或左孩子为空（已达叶子层），直接返回；
// 2. 连接同一父节点下的左右孩子：left.next = right；
// 3. 若当前节点存在右侧兄弟 next，则跨子树连接 right.next = next.left；
// 4. 递归处理 left 与 right（由于先序已连好当前层的 next，递归下一层时线索完备）。
//
// 【图示推演】
//        1               root=1: 2.next=3, 1.next=null
//      ╱   ╲
//     2 ───>3            root=2: 4.next=5; 因 2.next=3 非空 -> 5.next=3.left=6
//    ╱ ╲   ╱ ╲
//   4──>5─>6──>7         root=3: 6.next=7
//
// 【复杂度分析】
// 时间复杂度：O(n)，每个节点恰好被访问一次；空间复杂度：O(log n)，仅消耗递归调用栈空间（题目进阶不计栈空间，可视作 O(1) 额外空间）。
// ============================================================================

/**
 * Definition for Node.
 * class Node {
 *     val: number
 *     left: Node | null
 *     right: Node | null
 *     next: Node | null
 *     constructor(val?: number, left?: Node, right?: Node, next?: Node) {
 *         this.val = (val===undefined ? 0 : val)
 *         this.left = (left===undefined ? null : left)
 *         this.right = (right===undefined ? null : right)
 *         this.next = (next===undefined ? null : next)
 *     }
 * }
 */

function connect(root: Node | null): Node | null {
    // 空树或到达叶子节点层时无需继续向下连接
    if (root == null || root.left == null) {
        return root;
    }
    const { left, right, next } = root;
    // 连接同父节点的左孩子与右孩子
    left.next = right;
    if (next != null) {
        // 借由父节点已连好的 next 指针，跨父节点连接 right 与相邻的 next.left
        right.next = next.left;
    }
    // 按先序向下递归，保证子层调用时当前层 next 线索已就绪
    connect(left);
    connect(right);
    return root;
}
