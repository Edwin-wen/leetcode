// clang-format off
// ============================================================================
// 2476. 二叉搜索树最近节点查询 - 方法一：中序遍历 + 二分查找
// 【题目描述】
// 给你一个 二叉搜索树 的根节点 root ，和一个由正整数组成、长度为 n 的数组 queries 。
//
// 请你找出一个长度为 n 的 二维 答案数组 answer ，其中 answer[i] = [min_i, max_i] ：
//
// - min_i 是树中小于等于 queries[i] 的 最大值 。如果不存在这样的值，则使用 -1 代替。
//
// - max_i 是树中大于等于 queries[i] 的 最小值 。如果不存在这样的值，则使用 -1 代替。
//
// 返回数组 answer 。
//
// 示例 1 ：
//
// [图示见题面]
//
// 输入：root = [6,2,13,1,4,9,15,null,null,null,null,null,null,14], queries = [2,5,16]
// 输出：[[2,2],[4,6],[15,-1]]
// 解释：按下面的描述找出并返回查询的答案：
// - 树中小于等于 2 的最大值是 2 ，且大于等于 2 的最小值也是 2 。所以第一个查询的答案是 [2,2] 。
// - 树中小于等于 5 的最大值是 4 ，且大于等于 5 的最小值是 6 。所以第二个查询的答案是 [4,6] 。
// - 树中小于等于 16 的最大值是 15 ，且大于等于 16 的最小值不存在。所以第三个查询的答案是 [15,-1] 。
//
// 示例 2 ：
//
// [图示见题面]
//
// 输入：root = [4,null,9], queries = [3]
// 输出：[[-1,4]]
// 解释：树中不存在小于等于 3 的最大值，且大于等于 3 的最小值是 4 。所以查询的答案是 [-1,4] 。
//
// 提示：
//
// - 树中节点的数目在范围 [2, 10^5] 内
//
// - 1 <= Node.val <= 10^6
//
// - n == queries.length
//
// - 1 <= n <= 10^5
//
// - 1 <= queries[i] <= 10^6
//
// 【算法思路】
// 二叉搜索树（BST）的中序遍历结果是一个严格递增的有序数组 nums，先通过一次 DFS 中序遍历收集所有节点值。
// 对于每个查询值 x，在有序数组 nums 上进行两次二分查找：第一个 >= x+1 的位置减 1 即为 <= x 的最大值下标 i；第一个 >= x 的位置即为 >= x 的最小值下标 j。
// 若下标越界则对应结果填 -1，否则取出 nums[i] 和 nums[j] 组成答案。
// 【图示推演】
// BST 中序遍历得到有序数组: nums = [1, 2, 4, 6, 9, 13, 14, 15]
// 查询 x = 5:
//   lower_bound(5+1=6) -> 下标 3 (值 6) -> i = 3 - 1 = 2 -> mi = nums[2] = 4
//   lower_bound(5)     -> 下标 3 (值 6) -> j = 3         -> mx = nums[3] = 6
// 返回 [4, 6]。
// 【复杂度分析】
// 时间复杂度：O(n + q log n)，其中 n 为树节点数，q 为查询次数，中序遍历 O(n)，每次二分 O(log n)。
// 空间复杂度：O(n)，存储中序有序数组与递归栈占用 O(n) 空间。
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
    private List<Integer> nums = new ArrayList<>();

    public List<List<Integer>> closestNodes(TreeNode root, List<Integer> queries) {
        dfs(root);
        List<List<Integer>> ans = new ArrayList<>();
        // 利用二分查找定位 x+1 和 x 对应的边界位置
        for (int x : queries) {
            int i = Collections.binarySearch(nums, x + 1);
            // 处理未命中时的负返回值，还原 <= x 与 >= x 的下标
            int j = Collections.binarySearch(nums, x);
            i = i < 0 ? -i - 2 : i - 1;
            j = j < 0 ? -j - 1 : j;
            int mi = i >= 0 && i < nums.size() ? nums.get(i) : -1;
            int mx = j >= 0 && j < nums.size() ? nums.get(j) : -1;
            ans.add(List.of(mi, mx));
        }
        return ans;
    }

    private void dfs(TreeNode root) {
        if (root == null) {
            return;
        }
        dfs(root.left);
        // 中序遍历得到有序列表 nums
        nums.add(root.val);
        dfs(root.right);
    }
}