// clang-format off
// ============================================================================
// 919. 完全二叉树插入器 - 方法一：BFS
//
// 【算法思路】
// 1. 完全二叉树按层序编号（0-based）存入数组 tree 后，满足堆的父子下标关系：下标为 k 的节点其父节点下标为 (k - 1) // 2。
// 2. 构造时使用 BFS 层序遍历整棵树，将所有节点依次加入数组 tree。
// 3. insert(val) 时，新节点将位于下标 tree.size()，其父节点必为 p = tree[(tree.size() - 1) / 2]；将新节点追加到 tree 并挂载到 p 的左或右空位，返回 p.val。
//
// 【图示推演】
// 初始树 [1, 2] -> BFS 存入数组 tree = [1, 2]：
//   insert(3): len=2 -> 父下标 (2-1)//2 = 0 (节点 1)，1.right = 3 -> tree=[1,2,3]，返回 1
//   insert(4): len=3 -> 父下标 (3-1)//2 = 1 (节点 2)，2.left  = 4 -> tree=[1,2,3,4]，返回 2
//   get_root(): 返回 tree[0] (节点 1)。
//
// 【复杂度分析】
// - 时间复杂度：初始化 O(n)，insert 与 get_root 均为 O(1)。
// - 空间复杂度：O(n)，数组 tree 存储所有节点引用。
// ============================================================================
// clang-format on

/**
 * Definition for a binary tree node.
 * struct TreeNode {
 *     int val;
 *     TreeNode *left;
 *     TreeNode *right;
 *     TreeNode() : val(0), left(nullptr), right(nullptr) {}
 *     TreeNode(int x) : val(x), left(nullptr), right(nullptr) {}
 *     TreeNode(int x, TreeNode *left, TreeNode *right) : val(x), left(left), right(right) {}
 * };
 */
class CBTInserter {
public:
    CBTInserter(TreeNode* root) {
        queue<TreeNode*> q{{root}};
        while (q.size()) {
            for (int i = q.size(); i; --i) {
                auto node = q.front();
                q.pop();
                // BFS 层序遍历将所有节点按完全二叉树顺序存入数组
                tree.push_back(node);
                if (node->left) {
                    q.push(node->left);
                }
                if (node->right) {
                    q.push(node->right);
                }
            }
        }
    }

    int insert(int val) {
        // 利用完全二叉树性质 O(1) 定位新节点的父节点
        auto p = tree[(tree.size() - 1) / 2];
        auto node = new TreeNode(val);
        tree.push_back(node);
        if (!p->left) {
            // 优先挂在父节点左空位，否则挂在右空位
            p->left = node;
        } else {
            p->right = node;
        }
        return p->val;
    }

    TreeNode* get_root() {
        return tree[0];
    }

private:
    vector<TreeNode*> tree;
};

/**
 * Your CBTInserter object will be instantiated and called as such:
 * CBTInserter* obj = new CBTInserter(root);
 * int param_1 = obj->insert(val);
 * TreeNode* param_2 = obj->get_root();
 */