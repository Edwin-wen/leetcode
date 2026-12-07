// clang-format off
// ============================================================================
// 133. 克隆图 - 方法一：哈希表 + DFS
//
// 【题目描述】
// 给你无向 连通 图中一个节点的引用，请你返回该图的 深拷贝（克隆）。
//
// 图中的每个节点都包含它的值 val（int） 和其邻居的列表（list[Node]）。
//
// class Node {
// public int val;
// public List<Node> neighbors;
// }
//
// 测试用例格式：
//
// 简单起见，每个节点的值都和它的索引相同。例如，第一个节点值为 1（val = 1），第二个节点值为 2（val = 2），以此类推。该图在测试用例中使用邻接列表表示。
//
// 邻接列表 是用于表示有限图的无序列表的集合。每个列表都描述了图中节点的邻居集。
//
// 给定节点将始终是图中的第一个节点（值为 1）。你必须将 给定节点的拷贝 作为对克隆图的引用返回。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：adjList = [[2,4],[1,3],[2,4],[1,3]]
// 输出：[[2,4],[1,3],[2,4],[1,3]]
// 解释：
// 图中有 4 个节点。
// 节点 1 的值是 1，它有两个邻居：节点 2 和 4 。
// 节点 2 的值是 2，它有两个邻居：节点 1 和 3 。
// 节点 3 的值是 3，它有两个邻居：节点 2 和 4 。
// 节点 4 的值是 4，它有两个邻居：节点 1 和 3 。
//
// 示例 2：
//
// [图示见题面]
//
// 输入：adjList = [[]]
// 输出：[[]]
// 解释：输入包含一个空列表。该图仅仅只有一个值为 1 的节点，它没有任何邻居。
//
// 示例 3：
//
// 输入：adjList = []
// 输出：[]
// 解释：这个图是空的，它不含任何节点。
//
// 提示：
//
// - 这张图中的节点数在 [0, 100] 之间。
//
// - 1 <= Node.val <= 100
//
// - 每个节点值 Node.val 都是唯一的，
//
// - 图中没有重复的边，也没有自环。
//
// - 图是连通图，你可以从给定节点访问到所有节点。
//
// 【算法思路】
// 深拷贝连通无向图时不仅要复制节点值，还要重建邻居引用，且无向图天然存在环，直接递归会产生死循环。
// 使用哈希表 g 建立「原节点指针/引用 -> 克隆节点」的映射，起到记忆化与防环访问标记的双重作用。
// 在 dfs(node) 中：若 node 为空直接返回空；若 node 已在 g 中说明早已创建过副本，直接返回 g[node] 截断环路；否则新建节点 cloned 并立刻写入 g[node] = cloned，再遍历原节点邻居递归克隆并填入 cloned.neighbors。
//
// 【图示推演】
// 示例：1 -- 2（互为邻居构成 2 元环）
// dfs(1): 建 1' -> 先登记 g[1]=1' -> 递归邻居 dfs(2)
//   dfs(2): 建 2' -> 先登记 g[2]=2' -> 递归邻居 dfs(1)
//     dfs(1): 命中 g[1] 直接返回 1' -> 2'.neighbors=[1'] -> 返回 2'
//   1'.neighbors=[2'] -> 返回 1'（深拷贝完成且无环死循环）
//
// 【复杂度分析】
// - 时间复杂度：O(V + E)，每个节点与每条边各自只会被访问和克隆一次。
// - 空间复杂度：O(V)，哈希表 g 存储所有 V 个节点的映射，递归栈深度最坏 O(V)。
// ============================================================================
// clang-format on

/*
// Definition for a Node.
class Node {
public:
    int val;
    vector<Node*> neighbors;
    Node() {
        val = 0;
        neighbors = vector<Node*>();
    }
    Node(int _val) {
        val = _val;
        neighbors = vector<Node*>();
    }
    Node(int _val, vector<Node*> _neighbors) {
        val = _val;
        neighbors = _neighbors;
    }
};
*/

class Solution {
public:
    Node* cloneGraph(Node* node) {
        // 哈希表 g 映射「原节点 -> 克隆节点」，兼作已访问标记以打破环路
        unordered_map<Node*, Node*> g;
        auto dfs = [&](this auto&& dfs, Node* node) -> Node* {
            if (!node) {
                return nullptr;
            }
            // 若该节点此前已克隆，直接返回副本引用
            if (g.contains(node)) {
                return g[node];
            }
            Node* cloned = new Node(node->val);
            // 必须在递归邻居前先将 cloned 写入 g，避免邻居反向指回时无限递归
            g[node] = cloned;
            for (auto& nxt : node->neighbors) {
                cloned->neighbors.push_back(dfs(nxt));
            }
            return cloned;
        };
        return dfs(node);
    }
};
