// clang-format off
// ============================================================================
// 2385. 感染二叉树需要的总时间 - 方法二：显式栈
// 【题目描述】
// 给你一棵二叉树的根节点 root ，二叉树中节点的值 互不相同 。另给你一个整数 start 。在第 0 分钟，感染 将会从值为 start 的节点开始爆发。
//
// 每分钟，如果节点满足以下全部条件，就会被感染：
//
// - 节点此前还没有感染。
//
// - 节点与一个已感染节点相邻。
//
// 返回感染整棵树需要的分钟数。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：root = [1,5,3,null,4,10,6,9,2], start = 3
// 输出：4
// 解释：节点按以下过程被感染：
// - 第 0 分钟：节点 3
// - 第 1 分钟：节点 1、10、6
// - 第 2 分钟：节点5
// - 第 3 分钟：节点 4
// - 第 4 分钟：节点 9 和 2
// 感染整棵树需要 4 分钟，所以返回 4 。
//
// 示例 2：
//
// [图示见题面]
//
// 输入：root = [1], start = 1
// 输出：0
// 解释：第 0 分钟，树中唯一一个节点处于感染状态，返回 0 。
//
// 提示：
//
// - 树中节点的数目在范围 [1, 10^5] 内
//
// - 1 <= Node.val <= 10^5
//
// - 每个节点的值 互不相同
//
// - 树中必定存在值为 start 的节点
//
// 【算法思路】
// 当二叉树退化为长度 10^5 的链时，递归 DFS 可能导致调用栈溢出，因此用显式栈迭代完成建图与求最大深度。
// 第一趟显式栈先序遍历二叉树并建立无向邻接表 g；第二趟显式栈从 start 出发模拟后序遍历（state=0 入栈子节点，state=1 汇总子节点最大深度 + 1）。
// 【图示推演】
// 显式栈后序状态流转 (node, fa, state)：
//   弹出 (u, fa, 0) -> 重新压入 (u, fa, 1)，再压入所有非 fa 邻接点 (v, u, 0)
//   当所有子节点 v 计算完 dist[v] 后，弹出 (u, fa, 1)
//   更新 dist[u] = max(1 + dist[v])，最终返回 dist[start]
// 【复杂度分析】
// 时间复杂度：O(n)，每个节点入栈出栈常数次，每条边遍历常数次。
// 空间复杂度：O(n)，用于存储邻接表、显式栈及距离映射 dist。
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
        TreeNode fa;

        Frame(TreeNode node, TreeNode fa) {
            this.node = node;
            this.fa = fa;
        }
    }

    public int amountOfTime(TreeNode root, int start) {
        Map<Integer, List<Integer>> g = new HashMap<>();
        Deque<Frame> stk = new ArrayDeque<>();
        if (root != null) {
            stk.push(new Frame(root, null));
        }
        while (!stk.isEmpty()) {
            Frame cur = stk.pop();
            TreeNode node = cur.node;
            TreeNode fa = cur.fa;
            if (fa != null) {
                // 显式栈先序遍历，双向添加父子邻接边
                g.computeIfAbsent(node.val, k -> new ArrayList<>()).add(fa.val);
                g.computeIfAbsent(fa.val, k -> new ArrayList<>()).add(node.val);
            }
            if (node.right != null) {
                stk.push(new Frame(node.right, node));
            }
            if (node.left != null) {
                stk.push(new Frame(node.left, node));
            }
        }
        Map<Integer, Integer> dist = new HashMap<>();
        Deque<int[]> walk = new ArrayDeque<>();
        walk.push(new int[] {start, -1, 0});
        while (!walk.isEmpty()) {
            int[] cur = walk.pop();
            int node = cur[0], fa = cur[1], state = cur[2];
            List<Integer> nxts = g.getOrDefault(node, List.of());
            if (state == 0) {
                // 进入节点时压入退出帧 state=1 及各子邻接点
                walk.push(new int[] {node, fa, 1});
                for (int i = nxts.size() - 1; i >= 0; --i) {
                    int nxt = nxts.get(i);
                    if (nxt != fa) {
                        walk.push(new int[] {nxt, node, 0});
                    }
                }
            } else {
                int best = 0;
                for (int nxt : nxts) {
                    if (nxt != fa) {
                        // 退出节点时汇总子节点最大距离并记录到 dist
                        best = Math.max(best, 1 + dist.get(nxt));
                    }
                }
                dist.put(node, best);
            }
        }
        return dist.get(start);
    }
}
