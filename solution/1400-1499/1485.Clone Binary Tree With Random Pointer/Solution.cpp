// clang-format off
// ============================================================================
// 1485. 克隆含随机指针的二叉树 - 方法一：哈希表 + DFS
//
// 【题目描述】
// 给你一个二叉树，树中每个节点都含有一个附加的随机指针，该指针可以指向树中的任何节点或者指向空（null）。
//
// 请返回该树的 深拷贝 。
//
// 该树的输入/输出形式与普通二叉树相同，每个节点都用 [val, random_index] 表示：
//
// - val：表示 Node.val 的整数
//
// - random_index：随机指针指向的节点（在输入的树数组中）的下标；如果未指向任何节点，则为 null 。
//
// 该树以 Node 类的形式给出，而你需要以 NodeCopy 类的形式返回克隆得到的树。NodeCopy 类和Node 类定义一致。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：root = [[1,null],null,[4,3],[7,0]]
// 输出：[[1,null],null,[4,3],[7,0]]
// 解释：初始二叉树为 [1,null,4,7] 。
// 节点 1 的随机指针指向 null，所以表示为 [1, null] 。
// 节点 4 的随机指针指向 7，所以表示为 [4, 3] 其中 3 是树数组中节点 7 对应的下标。
// 节点 7 的随机指针指向 1，所以表示为 [7, 0] 其中 0 是树数组中节点 1 对应的下标。
//
// 示例 2：
//
// [图示见题面]
//
// 输入：root = [[1,4],null,[1,0],null,[1,5],[1,5]]
// 输出：[[1,4],null,[1,0],null,[1,5],[1,5]]
// 解释：节点的随机指针可以指向它自身。
//
// 示例 3：
//
// [图示见题面]
//
// 输入：root = [[1,6],[2,5],[3,4],[4,3],[5,2],[6,1],[7,0]]
// 输出：[[1,6],[2,5],[3,4],[4,3],[5,2],[6,1],[7,0]]
//
// 提示：
//
// - tree 中节点数目范围是 [0, 1000]
//
// - 每个节点的值的范围是 [1, 10^6]
//
// 【算法思路】
// 1. 由于 random 指针可能指向任意节点甚至形成环，若直接递归会导致重复创建或死循环。
// 2. 使用哈希表 seen 维护「原节点 -> 拷贝节点」的映射关系。
// 3. 深度优先遍历 dfs(root)：若 root 为空则返回空；若 root 已在 seen 中则直接返回对应拷贝节点；否则先新建 NodeCopy 并立即写入 seen（破环的关键），再依次递归拷贝 left、right 与 random 指针。
//
// 【图示推演】
// 示例：1 -> right: 4 -> left: 7，且 4.random = 7, 7.random = 1
//   dfs(1): 新建 1', seen[1]=1' -> 递归 right=4
//   dfs(4): 新建 4', seen[4]=4' -> 递归 left=7
//   dfs(7): 新建 7', seen[7]=7' -> 递归 random=1 (命中 seen[1]=1')
//   回溯 4: 递归 random=7 (命中 seen[7]=7') -> 完成整棵树深拷贝
//
// 【复杂度分析】
// - 时间复杂度：O(n)，每个节点仅被创建和展开一次。
// - 空间复杂度：O(n)，哈希表与递归调用栈空间均为 O(n)。
// ============================================================================
// clang-format on

/**
 * Definition for a Node.
 * struct Node {
 *     int val;
 *     Node *left;
 *     Node *right;
 *     Node *random;
 *     Node() : val(0), left(nullptr), right(nullptr), random(nullptr) {}
 *     Node(int x) : val(x), left(nullptr), right(nullptr), random(nullptr) {}
 *     Node(int x, Node *left, Node *right, Node *random) : val(x), left(left), right(right), random(random) {}
 * };
 */

class Solution {
public:
    NodeCopy* copyRandomBinaryTree(Node* root) {
        unordered_map<Node*, NodeCopy*> seen;
        auto dfs = [&](this auto&& dfs, Node* root) -> NodeCopy* {
            if (!root) {
                return nullptr;
            }
            // 已拷贝过的节点直接复用映射，避免重复创建与成环死循环
            if (seen.contains(root)) {
                return seen[root];
            }
            NodeCopy* copy = new NodeCopy(root->val);
            // 先将新建副本写入哈希表，再递归处理子节点与随机指针
            seen[root] = copy;
            copy->left = dfs(root->left);
            copy->right = dfs(root->right);
            // 递归拷贝 random 指针指向的节点
            copy->random = dfs(root->random);
            return copy;
        };
        return dfs(root);
    }
};
