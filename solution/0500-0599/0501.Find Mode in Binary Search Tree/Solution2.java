// clang-format off
// ============================================================================
// 501. 二叉搜索树中的众数 - 方法二：显式栈中序遍历
//
// 【算法思路】
// 在链表形态的深树上递归可能引发栈溢出，因此改用显式栈模拟状态机（0 表示待展开左子树，1 表示待处理当前节点并展开右子树）完成中序遍历。
// 当节点以状态 1 弹栈时按非降序列更新连续计数 cnt 与最大频次 mx，并在出现更大频次时重置结果集、相等时追加当前节点值。
//
// 【图示推演】
// 显式栈帧 (node, state)：
// 弹出 (node, 0) -> 压入 (node, 1) 与 (node->left, 0)（先左后己）
// 弹出 (node, 1) -> 更新 prev / cnt / mx / ans -> 再压入 (node->right, 0)
// 栈空时中序遍历结束，ans 即全部众数
//
// 【复杂度分析】
// 时间复杂度 O(n)，空间复杂度 O(n)。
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

    public int[] findMode(TreeNode root) {
        Integer prev = null;
        int mx = 0;
        int cnt = 0;
        List<Integer> res = new ArrayList<>();
        if (root != null) {
            Deque<Frame> stk = new ArrayDeque<>();
            stk.push(new Frame(root, 0));
            while (!stk.isEmpty()) {
                Frame cur = stk.pop();
                TreeNode node = cur.node;
                // 状态为 0 时先入栈自身(状态 1)再入栈左孩子，模拟递归调用
                if (cur.state == 0) {
                    stk.push(new Frame(node, 1));
                    if (node.left != null) {
                        stk.push(new Frame(node.left, 0));
                    }
                    continue;
                }
                // 对比中序前驱值更新连续出现次数 cnt
                cnt = prev != null && prev == node.val ? cnt + 1 : 1;
                // 根据 cnt 与 mx 比较结果重置或追加众数
                if (cnt > mx) {
                    res = new ArrayList<>(Arrays.asList(node.val));
                    mx = cnt;
                } else if (cnt == mx) {
                    res.add(node.val);
                }
                prev = node.val;
                if (node.right != null) {
                    stk.push(new Frame(node.right, 0));
                }
            }
        }
        int[] ans = new int[res.size()];
        for (int i = 0; i < res.size(); ++i) {
            ans[i] = res.get(i);
        }
        return ans;
    }
}
