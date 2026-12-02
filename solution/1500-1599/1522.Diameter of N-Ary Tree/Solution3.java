// clang-format off
// ============================================================================
// 1522. N 叉树的直径 - 方法三：显式栈（后序求直径）
// 【算法思路】
// 为避免树深度较大时递归爆栈，用显式栈模拟后序遍历，栈中记录 (节点, 状态)。
// 状态 0 时压入 (node, 1) 及所有非空子节点 (child, 0)；状态 1 时所有子节点高度已存入 height 表，取最大两个高度 m1、m2 更新直径并记录 height[node] = m1 + 1。
// 【图示推演】
// 以树 1 -> [3(->5,6), 2] 为例：
//   节点 5, 6 状态 1 结算: height[5]=1, height[6]=1
//   节点 3 状态 1 结算: m1=1, m2=1 -> ans=2, height[3]=2
//   节点 2 状态 1 结算: height[2]=1
//   节点 1 状态 1 结算: m1=2, m2=1 -> ans=3, height[1]=3 -> 返回 3。
// 【复杂度分析】
// 时间复杂度：O(n)，每个节点入栈出栈各两次。
// 空间复杂度：O(n)，显式栈与高度哈希表占用 O(n) 空间。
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
        int ans = 0;
        Map<Node, Integer> height = new HashMap<>();
        Deque<Node> nodes = new ArrayDeque<>();
        Deque<Integer> states = new ArrayDeque<>();
        nodes.push(root);
        states.push(0);
        while (!nodes.isEmpty()) {
            Node node = nodes.pop();
            int state = states.pop();
            if (state == 0) {
                // 压入状态 1 标记，待子节点全部处理后再结算
                nodes.push(node);
                states.push(1);
                List<Node> children = node.children;
                for (int i = children.size() - 1; i >= 0; --i) {
                    Node child = children.get(i);
                    if (child != null) {
                        nodes.push(child);
                        states.push(0);
                    }
                }
            } else {
                int m1 = 0, m2 = 0;
                for (Node child : node.children) {
                    int t = height.getOrDefault(child, 0);
                    if (t > m1) {
                        m2 = m1;
                        m1 = t;
                    } else if (t > m2) {
                        m2 = t;
                    }
                }
                // 用最大两棵子树高度之和更新全局直径
                ans = Math.max(ans, m1 + m2);
                // 记录当前节点的子树高度
                height.put(node, m1 + 1);
            }
        }
        return ans;
    }
}
