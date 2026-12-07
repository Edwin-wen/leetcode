// clang-format off
// ============================================================================
// 117. 填充每个节点的下一个右侧节点指针 II - 方法一：层序遍历（BFS）
//
// 【题目描述】
// 给定一个二叉树：
//
// struct Node {
// int val;
// Node *left;
// Node *right;
// Node *next;
// }
//
// 填充它的每个 next 指针，让这个指针指向其下一个右侧节点。如果找不到下一个右侧节点，则将 next 指针设置为 NULL 。
//
// 初始状态下，所有 next 指针都被设置为 NULL 。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：root = [1,2,3,4,5,null,7]
// 输出：[1,#,2,3,#,4,5,7,#]
// 解释：给定二叉树如图 A 所示，你的函数应该填充它的每个 next 指针，以指向其下一个右侧节点，如图 B 所示。序列化输出按层序遍历顺序（由 next 指针连接），'#' 表示每层的末尾。
//
// 示例 2：
//
// 输入：root = []
// 输出：[]
//
// 提示：
//
// - 树中的节点数在范围 [0, 6000] 内
//
// - -100 <= Node.val <= 100
//
// 进阶：
//
// - 你只能使用常量级额外空间。
//
// - 使用递归解题也符合要求，本题中递归程序的隐式栈空间不计入额外空间复杂度。
//
// 【算法思路】
// 与第 116 题不同，本题的二叉树不再保证是完美二叉树，任意节点的左右孩子都可能缺失。
// 但广度优先搜索按层出队的框架依然天然适用：
// 1. 根节点入队后，每轮外层循环快照当前队列长度，确保只处理同一层的节点；
// 2. 维护前驱节点 p，从第二个节点开始将 p.next 指向当前节点 node，再令 p = node；
// 3. 若 node.left 或 node.right 存在则依次入队，供下一层连接使用。
//
// 【图示推演】
// 以 [1, 2, 3, 4, 5, null, 7] 为例：
//   第 1 层：[1]       -> 1.next=null，入队 [2, 3]
//   第 2 层：[2, 3]    -> 2.next=3，入队 [4, 5, 7]（跳过 3 的空左孩子）
//   第 3 层：[4, 5, 7] -> 4.next=5, 5.next=7, 7.next=null
//
// 【复杂度分析】
// 时间复杂度：O(n)，每个节点入队出队各一次；空间复杂度：O(n)，队列占用的额外空间与最大层宽成正比。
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
            // p 指向同层前一个出队节点，每层初始置空
            Node* p = nullptr;
            // 按当前队列大小限制内层循环，严格逐层串联
            for (int n = q.size(); n; --n) {
                Node* node = q.front();
                q.pop();
                if (p) {
                    // 将同层前一个节点的 next 指向当前节点
                    p->next = node;
                }
                p = node;
                // 仅将非空子节点按从左到右顺序入队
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