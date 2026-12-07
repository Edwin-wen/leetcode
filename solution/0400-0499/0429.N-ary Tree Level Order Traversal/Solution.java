// clang-format off
// ============================================================================
// 429. N 叉树的层序遍历 - 方法一：广度优先搜索（BFS）
//
// 【题目描述】
// 给定一个 N 叉树，返回其节点值的层序遍历。（即从左到右，逐层遍历）。
//
// 树的序列化输入是用层序遍历，每组子节点都由 null 值分隔（参见示例）。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：root = [1,null,3,2,4,null,5,6]
// 输出：[[1],[3,2,4],[5,6]]
//
// 示例 2：
//
// [图示见题面]
//
// 输入：root = [1,null,2,3,4,5,null,null,6,7,null,8,null,9,10,null,null,11,null,12,null,13,null,null,14]
// 输出：[[1],[2,3,4,5],[6,7,8,9,10],[11,12,13],[14]]
//
// 提示：
//
// - 树的高度不会超过 1000
//
// - 树的节点总数在 [0, 10^4] 之间
//
// 【算法思路】
// 利用队列按层扩展 N 叉树：若根节点为空直接返回空数组，否则先将根节点入队。
// 每轮循环开始前先记录当前队列长度 n（即当前层的节点数），依次弹出这 n 个节点，将节点值收集到本层列表 t，同时把它们的所有子节点按顺序入队。
// 当前层全部弹出后将 t 加入答案，重复直到队列为空。
//
// 【图示推演】
// 以 root = [1, null, 3, 2, 4, null, 5, 6] 为例：
//   第 0 层 (队列 [1])     -> 弹出 1，入队 3,2,4   -> ans = [[1]]
//   第 1 层 (队列 [3,2,4]) -> 弹出 3,2,4，入队 5,6 -> ans = [[1], [3,2,4]]
//   第 2 层 (队列 [5,6])   -> 弹出 5,6，无孩子     -> ans = [[1], [3,2,4], [5,6]]
//
// 【复杂度分析】
// 时间复杂度：O(n)，每个节点仅入队和出队各一次。
// 空间复杂度：O(n)，队列最多同时容纳一层的节点数（最坏 O(n)）。
// ============================================================================
// clang-format on

/*
// Definition for a Node.
class Node {
    public int val;
    public List<Node> children;

    public Node() {}

    public Node(int _val) {
        val = _val;
    }

    public Node(int _val, List<Node> _children) {
        val = _val;
        children = _children;
    }
};
*/

class Solution {
    public List<List<Integer>> levelOrder(Node root) {
        List<List<Integer>> ans = new ArrayList<>();
        if (root == null) {
            return ans;
        }
        Deque<Node> q = new ArrayDeque<>();
        q.offer(root);
        while (!q.isEmpty()) {
            List<Integer> t = new ArrayList<>();
            // 按当前队列长度 n 批量处理同一层节点
            for (int n = q.size(); n > 0; --n) {
                root = q.poll();
                t.add(root.val);
                // 将当前节点的所有子节点批量加入队列等待下一轮
                q.addAll(root.children);
            }
            // 将本层节点值列表追加到答案
            ans.add(t);
        }
        return ans;
    }
}