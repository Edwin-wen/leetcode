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

public class Solution {
    private class Frame {
        public TreeNode node;
        public int state;

        public Frame(TreeNode node, int state) {
            this.node = node;
            this.state = state;
        }
    }

    public int[] FindMode(TreeNode root) {
        int mx = 0;
        int cnt = 0;
        int prev = 0;
        bool has = false;
        List<int> res = new List<int>();
        if (root != null) {
            Stack<Frame> stk = new Stack<Frame>();
            stk.Push(new Frame(root, 0));
            while (stk.Count > 0) {
                Frame cur = stk.Pop();
                TreeNode node = cur.node;
                // state == 0 时将当前节点置为待处理状态 1 并先展开左孩子
                if (cur.state == 0) {
                    stk.Push(new Frame(node, 1));
                    if (node.left != null) {
                        stk.Push(new Frame(node.left, 0));
                    }
                    continue;
                }
                // 计算当前值在中序序列中的连续出现次数
                cnt = has && prev == node.val ? cnt + 1 : 1;
                // 刷新或并列收集当前已知的众数，并随后压入右子树
                if (cnt > mx) {
                    res = new List<int>(new int[] { node.val });
                    mx = cnt;
                } else if (cnt == mx) {
                    res.Add(node.val);
                }
                prev = node.val;
                has = true;
                if (node.right != null) {
                    stk.Push(new Frame(node.right, 0));
                }
            }
        }
        int[] ans = new int[res.Count];
        for (int i = 0; i < res.Count; ++i) {
            ans[i] = res[i];
        }
        return ans;
    }
}
