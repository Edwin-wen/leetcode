// clang-format off
// ============================================================================
// 1522. N 叉树的直径 - 方法二：建图 + 两次 DFS
// 【算法思路】
// 先递归遍历 N 叉树，将父子关系建成无向图 g。
// 利用树的直径性质：从任意节点（如 root）出发 DFS 找到最远节点 next，再从 next 出发做第二次 DFS，所得最远距离即为树的直径。
// 【图示推演】
// 以树 1 -> [3(->5,6), 2, 4] 为例：
//   建无向图后第一次从 1 出发: 最远点为 5（距离 2）
//   第二次从 5 出发: 5 -> 3 -> 1 -> 2（距离 3）
//   两次 DFS 得到直径 ans = 3。
// 【复杂度分析】
// 时间复杂度：O(n)，建图与两次 DFS 均线性遍历所有节点与边。
// 空间复杂度：O(n)，用于存储无向邻接表、访问集合及递归栈。
// ============================================================================
// clang-format on

/*
// Definition for a Node.
class Node {
public:
    int val;
    vector<Node*> children;

    Node() {}

    Node(int _val) {
        val = _val;
    }

    Node(int _val, vector<Node*> _children) {
        val = _val;
        children = _children;
    }
};
*/

class Solution {
public:
    unordered_map<Node*, unordered_set<Node*>> g;
    unordered_set<Node*> vis;
    Node* next;
    int ans;

    int diameter(Node* root) {
        build(root);
        next = root;
        ans = 0;
        // 第一次 DFS 从根出发找到一个直径端点 next
        dfs(next, 0);
        vis.clear();
        // 第二次 DFS 从 next 出发求出树的直径
        dfs(next, 0);
        return ans;
    }

    void dfs(Node* u, int t) {
        if (vis.count(u)) return;
        vis.insert(u);
        if (ans < t) {
            ans = t;
            next = u;
        }
        if (g.count(u))
            for (Node* v : g[u])
                dfs(v, t + 1);
    }

    void build(Node* root) {
        if (!root) return;
        for (Node* child : root->children) {
            // 将 N 叉树父子边转为无向边
            g[root].insert(child);
            g[child].insert(root);
            build(child);
        }
    }
};
