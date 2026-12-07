// clang-format off
// ============================================================================
// 1522. N 叉树的直径 - 方法一：DFS（后序求直径）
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
// N 叉树的直径必然经过某个节点，并由该节点向下的两条最深子树路径拼接而成。
// 后序 DFS 计算每个节点的子树高度，遍历其所有子节点并维护最大高度 m1 与次大高度 m2，用 m1 + m2 更新全局直径 ans，返回 1 + m1。
// 【图示推演】
// 以树 1 -> [3(->5,6), 2, 4] 为例：
//   叶节点 5,6,2,4 均返回高度 1
//   节点 3: m1=1, m2=1 -> ans=max(0, 2)=2, 返回 2
//   节点 1: 子高度 [2, 1, 1] -> m1=2, m2=1 -> ans=max(2, 3)=3 -> 返回 3。
// 【复杂度分析】
// 时间复杂度：O(n)，n 为节点总数，每个节点访问一次。
// 空间复杂度：O(h)，h 为树高，最坏情况下递归栈空间为 O(n)。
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
    private int ans;

    public int diameter(Node root) {
        ans = 0;
        dfs(root);
        return ans;
    }

    private int dfs(Node root) {
        if (root == null) {
            return 0;
        }
        // 维护当前节点向下的最大与次大子树高度
        int m1 = 0, m2 = 0;
        for (Node child : root.children) {
            int t = dfs(child);
            if (t > m1) {
                m2 = m1;
                m1 = t;
            } else if (t > m2) {
                m2 = t;
            }
        }
        // 用经过当前节点的最长路径更新全局直径
        ans = Math.max(ans, m1 + m2);
        // 返回当前子树高度
        return 1 + m1;
    }
}
