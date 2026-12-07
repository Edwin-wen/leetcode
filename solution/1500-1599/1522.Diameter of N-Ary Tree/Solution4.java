// clang-format off
// ============================================================================
// 1522. N 叉树的直径 - 方法四：建图 + 两次显式栈
// 【题目描述】
// 给定一棵 N 叉树 的根节点 root ，计算这棵树的直径长度。
//
// N 叉树的直径指的是树中任意两个节点间路径中 最长 路径的长度。这条路径可能经过根节点，也可能不经过根节点。
//
// （N 叉树的输入序列以层序遍历的形式给出，每组子节点用 null 分隔）
//
// 示例 1：
//
// [图示见题面]
//
// 输入：root = [1,null,3,2,4,null,5,6]
// 输出：3
// 解释：直径如图中红线所示。
//
// 示例 2：
//
// [图示见题面]
//
// 输入：root = [1,null,2,null,3,4,null,5,null,6]
// 输出：4
//
// 示例 3：
//
// [图示见题面]
//
// 输入: root = [1,null,2,3,4,5,null,null,6,7,null,8,null,9,10,null,null,11,null,12,null,13,null,null,14]
// 输出: 7
//
// 提示：
//
// - N 叉树的深度小于或等于 1000 。
//
// - 节点的总个数在 [0, 10^4] 间。
//
// 【算法思路】
// 用显式栈遍历 N 叉树构建无向邻接表 g，避免建图阶段递归过深。
// 随后用显式栈实现两次最远点搜索：第一次从 root 找到最远节点 nxt，第二次从 nxt 出发求得的最远距离即为树的直径。
// 【图示推演】
// 以树 1 -> [3(->5,6), 2] 为例：
//   显式栈建无向边: 1-3, 1-2, 3-5, 3-6
//   farthest(1): 弹出并扩展得到最远点 nxt=5 (dist=2)
//   farthest(5): 弹出并扩展得到最远距离 best=3 (路径 5-3-1-2) -> 返回 3。
// 【复杂度分析】
// 时间复杂度：O(n)，建图与两次迭代搜索均访问每个节点一次。
// 空间复杂度：O(n)，用于存储无向图、访问集合与显式栈。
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
    public int diameter(Node root) {
        if (root == null) {
            return 0;
        }
        Map<Node, List<Node>> g = new HashMap<>();
        Set<Node> seen = new HashSet<>();
        Deque<Node> stk = new ArrayDeque<>();
        stk.push(root);
        seen.add(root);
        while (!stk.isEmpty()) {
            Node u = stk.pop();
            for (Node child : u.children) {
                if (child == null || !seen.add(child)) {
                    continue;
                }
                // 显式栈遍历 N 叉树并建立无向边
                g.computeIfAbsent(u, k -> new ArrayList<>()).add(child);
                g.computeIfAbsent(child, k -> new ArrayList<>()).add(u);
                stk.push(child);
            }
        }
        Node[] nxt = new Node[] {root};
        // 第一次迭代搜索从根出发找最远端点
        farthest(g, root, nxt);
        // 第二次迭代搜索从最远端点出发求直径
        return farthest(g, nxt[0], nxt);
    }

    private int farthest(Map<Node, List<Node>> g, Node start, Node[] nxt) {
        Set<Node> vis = new HashSet<>();
        Deque<Node> nodes = new ArrayDeque<>();
        Deque<Integer> dist = new ArrayDeque<>();
        nodes.push(start);
        dist.push(0);
        vis.add(start);
        int best = 0;
        nxt[0] = start;
        while (!nodes.isEmpty()) {
            Node u = nodes.pop();
            int t = dist.pop();
            if (t > best) {
                best = t;
                nxt[0] = u;
            }
            List<Node> vs = g.get(u);
            if (vs == null) {
                continue;
            }
            for (Node v : vs) {
                if (vis.add(v)) {
                    nodes.push(v);
                    dist.push(t + 1);
                }
            }
        }
        return best;
    }
}
