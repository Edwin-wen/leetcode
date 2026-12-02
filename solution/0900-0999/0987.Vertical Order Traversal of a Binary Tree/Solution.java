// clang-format off
// ============================================================================
// 987. 二叉树的垂序遍历 - 方法一：DFS + 排序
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