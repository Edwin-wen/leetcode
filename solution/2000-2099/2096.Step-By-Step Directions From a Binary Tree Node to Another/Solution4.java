// clang-format off
// ============================================================================
// 2096. 从二叉树一个节点到另一个节点每一步的方向 - 方法四：显式栈对齐根路径
//
// 【算法思路】
// 1. 结合方法二与方法三的优点：省去单独求 LCA 的步骤，同时用显式栈替代递归 DFS，彻底避免退化链树导致的栈溢出。
// 2. 用三态显式栈（state 0 探左、state 1 改右、state 2 回溯）从 root 分别求出到 startValue 与 destValue 的方向串 pathToStart 和 pathToDest。
// 3. 跳过二者的最长公共前缀 i，返回 len(pathToStart) - i 个 'U' 拼接 pathToDest[i:]。
//
// 【图示推演】
// 显式栈从 root 分别求出:
//   pathToStart = 「...」 (root -> start)
//   pathToDest  = 「...」 (root -> dest)
// 跳过相同前缀 [0..i-1] (即 root -> LCA)
// 拼接: 'U' * (len(pathToStart) - i) + pathToDest[i:]
//
// 【复杂度分析】
// 时间复杂度：O(n)，两次显式栈遍历及一次线性前缀比较。
// 空间复杂度：O(n)，显式栈与路径数组最坏占用 O(n) 空间。
// ============================================================================
// clang-format on

class Solution {
    private static class Frame {
        TreeNode node;
        int state;

        Frame(TreeNode node, int state) {
            this.node = node;
            this.state = state;
        }
    }

    public String getDirections(TreeNode root, int startValue, int destValue) {
        StringBuilder pathToStart = new StringBuilder();
        StringBuilder pathToDest = new StringBuilder();
        dfs(root, startValue, pathToStart);
        dfs(root, destValue, pathToDest);
        int i = 0;
        // 对齐两条从根出发的路径，跳过最长公共前缀
        while (i < pathToStart.length() && i < pathToDest.length()
            && pathToStart.charAt(i) == pathToDest.charAt(i)) {
            ++i;
        }
        return "U".repeat(pathToStart.length() - i) + pathToDest.substring(i);
    }

    private boolean dfs(TreeNode start, int x, StringBuilder path) {
        Deque<Frame> stk = new ArrayDeque<>();
        stk.push(new Frame(start, 0));
        while (!stk.isEmpty()) {
            Frame cur = stk.pop();
            TreeNode node = cur.node;
            if (cur.state == 0) {
                if (node == null) {
                    continue;
                }
                if (node.val == x) {
                    return true;
                }
                // 显式栈先尝试左子树，并压入状态 1 等待必要时切换右子树
                path.append('L');
                stk.push(new Frame(node, 1));
                stk.push(new Frame(node.left, 0));
            } else if (cur.state == 1) {
                // 左子树未找到目标，将方向改为 'R' 并探索右子树
                path.setCharAt(path.length() - 1, 'R');
                stk.push(new Frame(node, 2));
                stk.push(new Frame(node.right, 0));
            } else {
                path.deleteCharAt(path.length() - 1);
            }
        }
        return false;
    }
}
