// clang-format off
// ============================================================================
// 508. 出现次数最多的子树元素和 - 方法二：哈希表 + 显式栈后序遍历
//
// 【题目描述】
// 给你一个二叉树的根结点 root ，请返回出现次数最多的子树元素和。如果有多个元素出现的次数相同，返回所有出现次数最多的子树元素和（不限顺序）。
//
// 一个结点的 「子树元素和」 定义为以该结点为根的二叉树上所有结点的元素之和（包括结点本身）。
//
// 示例 1：
//
// [图示见题面]
//
// 输入: root = [5,2,-3]
// 输出: [2,-3,4]
//
// 示例 2：
//
// [图示见题面]
//
// 输入: root = [5,2,-5]
// 输出: [2]
//
// 提示:
//
// - 节点数在 [1, 10^4] 范围内
//
// - -10^5 <= Node.val <= 10^5
//
// 【算法思路】
// 为避免极端退化链树（节点数达 10^4）导致递归调用栈溢出，使用显式栈模拟后序遍历：每个栈帧记录 (node, state)，state=0 表示首次展开，先压回 (node, 1) 再压入右、左子节点。
// 当以 state=1 弹出时，左右子树和已计算并保存在映射 sub 中，由此算得当前子树和 s 并更新频次表 cnt 与 sub[node]，最后筛选出现次数等于最大频次 mx 的全部子树和。
//
// 【图示推演】
// 显式栈后序流转：
// 弹出 (node, 0) -> 入栈 (node, 1), (right, 0), (left, 0)
// 待左右子树均以 state=1 算完并写入 sub 后，弹出 (node, 1)：
// s = node.val + sub[left] + sub[right] -> 更新 cnt[s] 与 sub[node]
//
// 【复杂度分析】
// 时间复杂度 O(n)，空间复杂度 O(n)。
//
// 【语言实现说明】
// Java 使用 IdentityHashMap<TreeNode, Integer> 按对象引用地址存储各节点子树和，避免 TreeNode 未重写 hashCode/equals 的影响。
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
    private static class Frame {
        TreeNode node;
        int state;

        Frame(TreeNode node, int state) {
            this.node = node;
            this.state = state;
        }
    }

    public int[] findFrequentTreeSum(TreeNode root) {
        Map<Integer, Integer> cnt = new HashMap<>();
        // 用 IdentityHashMap 按节点引用身份索引每棵子树的和
        Map<TreeNode, Integer> sub = new IdentityHashMap<>();
        int mx = 0;
        if (root != null) {
            Deque<Frame> stk = new ArrayDeque<>();
            stk.push(new Frame(root, 0));
            while (!stk.isEmpty()) {
                Frame cur = stk.pop();
                TreeNode node = cur.node;
                // state == 0 时按「自身(1)->右->左」入栈模拟后序遍历
                if (cur.state == 0) {
                    stk.push(new Frame(node, 1));
                    if (node.right != null) {
                        stk.push(new Frame(node.right, 0));
                    }
                    if (node.left != null) {
                        stk.push(new Frame(node.left, 0));
                    }
                    continue;
                }
                int l = node.left == null ? 0 : sub.get(node.left);
                int r = node.right == null ? 0 : sub.get(node.right);
                // 利用已结算的左右子树和求当前子树和并更新频次
                int s = node.val + l + r;
                mx = Math.max(mx, cnt.merge(s, 1, Integer::sum));
                sub.put(node, s);
            }
        }
        List<Integer> ans = new ArrayList<>();
        for (var e : cnt.entrySet()) {
            if (e.getValue() == mx) {
                ans.add(e.getKey());
            }
        }
        return ans.stream().mapToInt(i -> i).toArray();
    }
}
