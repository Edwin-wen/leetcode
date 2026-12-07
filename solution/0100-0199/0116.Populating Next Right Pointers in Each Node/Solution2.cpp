// clang-format off
// ============================================================================
// 116. 填充每个节点的下一个右侧节点指针 - 方法二：双指针递归（DFS）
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
// 在完美二叉树中，需要建立连接的相邻节点对只有两类：同一父节点的左右孩子、以及相邻父节点的右孩子与左孩子。
// 设计递归函数 dfs(left, right) 将传入的两个相邻节点串联起来：
// 1. 若 left 或 right 为空则终止递归；
// 2. 将 left.next 指向 right；
// 3. 递归连接三组下层相邻节点：
//    - 同父子节点：(left.left, left.right) 与 (right.left, right.right)；
//    - 跨父节点相邻子节点：(left.right, right.left)。
//
// 【图示推演】
// 以 [1, 2, 3, 4, 5, 6, 7] 为例：
//          1
//        ╱   ╲
//       2 ──> 3         dfs(2, 3) 连接 2->3
//      ╱ ╲   ╱ ╲
//     4 ─>5─> 6 ─>7     同时派生 dfs(4,5)、dfs(5,6) [跨父]、dfs(6,7)
//
// 【复杂度分析】
// 时间复杂度：O(n)，尽管未做剪枝时跨父节点的递归调用在深层存在一定重复访问，对于常规规模（n < 2^12）的完美二叉树仍可在常数时间内完成；空间复杂度：O(log n)，递归栈深度为树高。
// ============================================================================
// clang-format on

/*
// Definition for a Node.
class Node {
public:
    int val;
    Node* left;
    Node* right;
    Node* next;

    Node() : val(0), left(NULL), right(NULL), next(NULL) {}

    Node(int _val) : val(_val), left(NULL), right(NULL), next(NULL) {}

    Node(int _val, Node* _left, Node* _right, Node* _next)
        : val(_val), left(_left), right(_right), next(_next) {}
};
*/

class Solution {
public:
    Node* connect(Node* root) {
        function<void(Node*, Node*)> dfs = [&](Node* left, Node* right) {
            // 任意一侧为空则无需连线，终止递归
            if (!left || !right) {
                return;
            }
            // 将当前左侧节点的 next 连向右侧相邻节点
            left->next = right;
            dfs(left->left, left->right);
            dfs(left->right, right->left);
            // 递归连接同父子节点与跨父节点相邻子节点 (left->right, right->left)
            dfs(right->left, right->right);
        };
        if (root) {
            dfs(root->left, root->right);
        }
        return root;
    }
};