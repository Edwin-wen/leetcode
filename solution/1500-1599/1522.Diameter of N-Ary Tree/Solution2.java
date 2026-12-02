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
    public int val;
    public List<Node> children;


    public Node() {
        children = new ArrayList<Node>();
    }

    public Node(int _val) {
        val = _val;
        children = new ArrayList<Node>();
    }

    public Node(int _val,ArrayList<Node> _children) {
        val = _val;
        children = _children;
    }
};
*/

class Solution {
    private Map<Node, Set<Node>> g;
    private Set<Node> vis;
    private Node next;
    private int ans;

    public int diameter(Node root) {
        g = new HashMap<>();
        build(root);
        vis = new HashSet<>();
        next = root;
        ans = 0;
        // 第一次 DFS 从根出发寻找最远端点 next
        dfs(next, 0);
        vis.clear();
        // 第二次 DFS 从 next 出发求得树直径
        dfs(next, 0);
        return ans;
    }

    private void dfs(Node u, int t) {
        if (vis.contains(u)) {
            return;
        }
        vis.add(u);
        if (t > ans) {
            ans = t;
            next = u;
        }
        if (g.containsKey(u)) {
            for (Node v : g.get(u)) {
                dfs(v, t + 1);
            }
        }
    }

    private void build(Node root) {
        if (root == null) {
            return;
        }
        for (Node child : root.children) {
            // 将父子关系连成无向边
            g.computeIfAbsent(root, k -> new HashSet<>()).add(child);
            g.computeIfAbsent(child, k -> new HashSet<>()).add(root);
            build(child);
        }
    }
}
