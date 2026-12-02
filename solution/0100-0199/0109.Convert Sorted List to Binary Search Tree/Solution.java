// clang-format off
// ============================================================================
// 109. 有序链表转换二叉搜索树 - 方法一：链表转数组 + 二分分治
//
// 【算法思路】
// 单链表无法按 O(1) 时间随机访问中点，若每层用快慢指针寻找中点时间复杂度将退化为 O(n log n)。
// 先线性遍历链表，将所有节点值顺序存入数组 nums（以 O(n) 空间换取 O(1) 随机访问）：
// 1. 随后转化为「有序数组转平衡 BST」问题，定义 dfs(i, j) 处理子区间 [i, j]；
// 2. 若 i > j 返回空，否则取中点 mid = (i + j) >> 1 作为根，递归构建 [i, mid - 1] 与 [mid + 1, j]。
//
// 【图示推演】
// 以 head = [-10, -3, 0, 5, 9] 为例：
// 步骤 1：收集链表值 -> nums = [-10, -3, 0, 5, 9]
// 步骤 2：二分递归建树：
//         [0, 4] mid=2 -> 根 0
//        ╱                 ╲
//   [0, 1] mid=0 -> -10   [3, 4] mid=3 -> 5
//       ╲                       ╲
//     [1, 1] -> -3            [4, 4] -> 9
//
// 【复杂度分析】
// 时间复杂度：O(n)，链表转数组 O(n)，分治建树每个元素访问一次 O(n)；空间复杂度：O(n)，数组 nums 占用 O(n) 空间，递归栈 O(log n)。
// ============================================================================
// clang-format on

/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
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

    public TreeNode sortedListToBST(ListNode head) {
        // 先将链表节点值存入列表 nums，避免反复快慢指针找中点
        for (; head != null; head = head.next) {
            nums.add(head.val);
        }
        return dfs(0, nums.size() - 1);
    }

    private TreeNode dfs(int i, int j) {
        // 子区间为空时返回 null
        if (i > j) {
            return null;
        }
        // 取区间中点作为根，左右半区间节点数差至多为 1
        int mid = (i + j) >> 1;
        TreeNode left = dfs(i, mid - 1);
        TreeNode right = dfs(mid + 1, j);
        return new TreeNode(nums.get(mid), left, right);
    }
}
