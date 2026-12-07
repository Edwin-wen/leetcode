// clang-format off
// ============================================================================
// 987. 二叉树的垂序遍历 - 方法一：DFS + 排序
// 【题目描述】
// 给你二叉树的根结点 root ，请你设计算法计算二叉树的 垂序遍历 序列。
//
// 对位于 (row, col) 的每个结点而言，其左右子结点分别位于 (row + 1, col - 1) 和 (row + 1, col + 1) 。树的根结点位于 (0, 0) 。
//
// 二叉树的 垂序遍历 从最左边的列开始直到最右边的列结束，按列索引每一列上的所有结点，形成一个按出现位置从上到下排序的有序列表。如果同行同列上有多个结点，则按结点的值从小到大进行排序。
//
// 返回二叉树的 垂序遍历 序列。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：root = [3,9,20,null,null,15,7]
// 输出：[[9],[3,15],[20],[7]]
// 解释：
// 列 -1 ：只有结点 9 在此列中。
// 列 0 ：只有结点 3 和 15 在此列中，按从上到下顺序。
// 列 1 ：只有结点 20 在此列中。
// 列 2 ：只有结点 7 在此列中。
//
// 示例 2：
//
// [图示见题面]
//
// 输入：root = [1,2,3,4,5,6,7]
// 输出：[[4],[2],[1,5,6],[3],[7]]
// 解释：
// 列 -2 ：只有结点 4 在此列中。
// 列 -1 ：只有结点 2 在此列中。
// 列 0 ：结点 1 、5 和 6 都在此列中。
// 1 在上面，所以它出现在前面。
// 5 和 6 位置都是 (2, 0) ，所以按值从小到大排序，5 在 6 的前面。
// 列 1 ：只有结点 3 在此列中。
// 列 2 ：只有结点 7 在此列中。
//
// 示例 3：
//
// [图示见题面]
//
// 输入：root = [1,2,3,4,6,5,7]
// 输出：[[4],[2],[1,5,6],[3],[7]]
// 解释：
// 这个示例实际上与示例 2 完全相同，只是结点 5 和 6 在树中的位置发生了交换。
// 因为 5 和 6 的位置仍然相同，所以答案保持不变，仍然按值从小到大排序。
//
// 提示：
//
// - 树中结点数目总数在范围 [1, 1000] 内
//
// - 0 <= Node.val <= 1000
//
// 【算法思路】
// 通过深度优先搜索遍历整棵二叉树，记录每个节点的 (col, row, val) 三元组，其中左子节点坐标为 (row + 1, col - 1)，右子节点为 (row + 1, col + 1)。
// 收集完毕后按 (col, row, val) 三关键字升序排序，再顺序扫描将相同列号的节点值归入同一列表即可。
// 【图示推演】
// 示例：root = [3, 9, 20, null, null, 15, 7]
//   坐标收集：3:(0,0), 9:(1,-1), 20:(1,1), 15:(2,0), 7:(2,2)
//   按 (col,row,val) 排序：(-1,1,9), (0,0,3), (0,2,15), (1,1,20), (2,2,7)
//   按 col 分组输出：[[9], [3, 15], [20], [7]]
// 【复杂度分析】
// 时间复杂度：O(n log n)，瓶颈在于对 n 个节点三元组进行排序。空间复杂度：O(n)。
// ============================================================================
// clang-format on

/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
class Solution {
    private List<int[]> nodes = new ArrayList<>();

    public List<List<Integer>> verticalTraversal(TreeNode root) {
        dfs(root, 0, 0);
        // 按列号、行号、节点值依次升序排序
        Collections.sort(nodes, (a, b) -> {
            if (a[0] != b[0]) {
                return Integer.compare(a[0], b[0]);
            }
            if (a[1] != b[1]) {
                return Integer.compare(a[1], b[1]);
            }
            return Integer.compare(a[2], b[2]);
        });
        List<List<Integer>> ans = new ArrayList<>();
        int prev = -2000;
        for (int[] node : nodes) {
            int j = node[0], val = node[2];
            // 遇到新列号时新建一个分组列表
            if (prev != j) {
                ans.add(new ArrayList<>());
                prev = j;
            }
            ans.get(ans.size() - 1).add(val);
        }

        return ans;
    }

    private void dfs(TreeNode root, int i, int j) {
        if (root == null) {
            return;
        }
        // DFS 记录当前节点的 (列, 行, 值)
        nodes.add(new int[] {j, i, root.val});
        dfs(root.left, i + 1, j - 1);
        dfs(root.right, i + 1, j + 1);
    }
}