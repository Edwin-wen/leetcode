// clang-format off
// ============================================================================
// 272. 最接近的二叉搜索树值 II - 方法一：中序遍历 + 滑动窗口队列剪枝
//
// 【题目描述】
// 给定二叉搜索树的根 root 、一个目标值 target 和一个整数 k ，返回BST中最接近目标的 k 个值。你可以按 任意顺序 返回答案。
//
// 题目 保证 该二叉搜索树中只会存在一种 k 个值集合最接近 target
//
// 示例 1：
//
// [图示见题面]
//
// 输入: root = [4,2,5,1,3]，目标值 = 3.714286，且 k = 2
// 输出: [4,3]
//
// 示例 2:
//
// 输入: root = [1], target = 0.000000, k = 1
// 输出: [1]
//
// 提示：
//
// - 二叉树的节点总数为 n
//
// - 1 <= k <= n <= 10^4
//
// - 0 <= Node.val <= 10^9
//
// - -10^9 <= target <= 10^9
//
// 进阶：假设该二叉搜索树是平衡的，请问您是否能在小于 O(n)（ n = total nodes ）的时间复杂度内解决该问题呢？
//
// 【算法思路】
// 二叉搜索树的中序遍历结果是一个严格升序的序列，因此与目标值 target 最接近的 k 个值在升序序列中必定构成一段长度为 k 的连续窗口。
// 在中序遍历过程中维护一个容量上限为 k 的队列 q：若队列元素不足 k 个，直接将当前节点值入队；若已满 k 个，比较新节点与队头（窗口最左侧、也是目前窗口内距离左侧最远的元素）到 target 的距离。
// 若新节点更近，则弹出队头并入队当前节点（窗口右滑一格）；若新节点距离 >= 队头距离，说明窗口已跨过最佳位置，后续中序值只会更大更远，直接剪枝 return。
//
// 【图示推演】
// 以 root = [4, 2, 5, 1, 3]（中序序列 [1, 2, 3, 4, 5]）, target = 3.714, k = 2 为例：
//   访问 1: q=[1] (不足 2)
//   访问 2: q=[1, 2] (满 2)
//   访问 3: |3-3.714|=0.714 < |1-3.714|=2.714 -> 弹 1 进 3 -> q=[2, 3]
//   访问 4: |4-3.714|=0.286 < |2-3.714|=1.714 -> 弹 2 进 4 -> q=[3, 4]
//   访问 5: |5-3.714|=1.286 >= |3-3.714|=0.714 -> 右侧只会更远，剪枝返回！
// 最终返回 [3, 4]
//
// 【复杂度分析】
// 时间复杂度：O(n)，最坏情况下中序遍历整棵树，每个节点入队出队至多一次。
// 空间复杂度：O(n)，递归栈空间 O(h) 与队列存储 O(k)。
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

    private List<Integer> ans;
    private double target;
    private int k;

    public List<Integer> closestKValues(TreeNode root, double target, int k) {
        ans = new LinkedList<>();
        this.target = target;
        this.k = k;
        dfs(root);
        return ans;
    }

    private void dfs(TreeNode root) {
        if (root == null) {
            return;
        }
        // 先递归遍历左子树以保持升序访问顺序
        dfs(root.left);
        if (ans.size() < k) {
            ans.add(root.val);
        } else {
            // 当前节点距离 >= 队头距离时直接剪枝，停止继续向右滑动
            if (Math.abs(root.val - target) >= Math.abs(ans.get(0) - target)) {
                return;
            }
            // 移除窗口最左侧较远元素，加入当前更接近元素
            ans.remove(0);
            ans.add(root.val);
        }
        dfs(root.right);
    }
}