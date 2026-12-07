// clang-format off
// ============================================================================
// 116. 填充每个节点的下一个右侧节点指针 - 方法一：层序遍历（BFS）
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
// 利用队列执行广度优先搜索，在逐层访问节点的同时串联同一层的 next 指针：
// 1. 若树为空直接返回；否则将根节点入队；
// 2. 每轮开始前记录当前层节点数 n，并维护前驱节点指针 p = null；
// 3. 依次出队本层节点 node，若 p 非空则令 p.next = node，随后更新 p = node；
// 4. 按先左后右将 node 的非空子节点入队，继续下一层连接。
//
// 【图示推演】
// 以完美二叉树 [1, 2, 3, 4, 5, 6, 7] 为例：
//   第 1 层：出队 1 (p=null) -> 1.next=null，入队 [2, 3]
//   第 2 层：出队 2 (p=null->2)；出队 3 (2.next=3, p=3)，入队 [4, 5, 6, 7]
//   第 3 层：依次出队并串联 4 -> 5 -> 6 -> 7 -> null
//
// 【复杂度分析】
// 时间复杂度：O(n)，每个节点仅入队、出队一次；空间复杂度：O(n)，队列最多同时保存底层 n/2 个节点。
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
        if (!root) {
            return root;
        }
        queue<Node*> q{{root}};
        while (!q.empty()) {
            // 指针 p 记录同一层中上一个出队的节点
            Node* p = nullptr;
            // 按层快照队列长度，确保不同层节点不会误连
            for (int n = q.size(); n; --n) {
                Node* node = q.front();
                q.pop();
                if (p) {
                    // 将前驱节点的 next 指向当前出队节点
                    p->next = node;
                }
                p = node;
                // 先左后右入队子节点，维持下层从左到右顺序
                if (node->left) {
                    q.push(node->left);
                }
                if (node->right) {
                    q.push(node->right);
                }
            }
        }
        return root;
    }
};