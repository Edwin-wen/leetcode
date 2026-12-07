// clang-format off
// ============================================================================
// 2246. 相邻字符不同的最长路径 - 方法二：树形 DP + 显式栈（迭代后序）
// 【题目描述】
// 给你一棵 树（即一个连通、无向、无环图），根节点是节点 0 ，这棵树由编号从 0 到 n - 1 的 n 个节点组成。用下标从 0 开始、长度为 n 的数组 parent 来表示这棵树，其中 parent[i] 是节点 i 的父节点，由于节点 0 是根节点，所以 parent[0] == -1 。
//
// 另给你一个字符串 s ，长度也是 n ，其中 s[i] 表示分配给节点 i 的字符。
//
// 请你找出路径上任意一对相邻节点都没有分配到相同字符的 最长路径 ，并返回该路径的长度。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：parent = [-1,0,0,1,1,2], s = "abacbe"
// 输出：3
// 解释：任意一对相邻节点字符都不同的最长路径是：0 -> 1 -> 3 。该路径的长度是 3 ，所以返回 3 。
// 可以证明不存在满足上述条件且比 3 更长的路径。
//
// 示例 2：
//
// [图示见题面]
//
// 输入：parent = [-1,0,0,0], s = "aabc"
// 输出：3
// 解释：任意一对相邻节点字符都不同的最长路径是：2 -> 0 -> 3 。该路径的长度为 3 ，所以返回 3 。
//
// 提示：
//
// - n == parent.length == s.length
//
// - 1 <= n <= 10^5
//
// - 对所有 i >= 1 ，0 <= parent[i] <= n - 1 均成立
//
// - parent[0] == -1
//
// - parent 表示一棵有效的树
//
// - s 仅由小写英文字母组成
//
// 【算法思路】
// 当树退化为长度为 10^5 的链时，递归 DFS 可能触发栈溢出，因此使用显式栈模拟后序遍历。
// 栈中存 (i, state)：state == 0 表示首次进入节点 i，将其以 state == 1 重新压栈后再压入所有子节点；state == 1 表示所有子节点已完成计算。
// 离开节点 i 时，遍历子节点 j，利用已算出的 down[j] + 1 在 s[i] != s[j] 时更新全局答案 ans 与本节点向下最长链 down[i]，最终返回 ans + 1。
// 【图示推演】
// 显式栈后序状态流转：
//   弹出 (i, 0) -> 压入 (i, 1) -> 依次压入 (j, 0) (j 为 i 的子节点)
//   子节点全部结算完 down[j] 后，弹出 (i, 1)：
//     对所有 s[i] != s[j] 的子节点 j，用 mx + (down[j] + 1) 更新 ans，记录 down[i] = mx
// 最终返回 ans + 1。
// 【复杂度分析】
// 时间复杂度：O(n)，每个节点恰好入栈、出栈两次。
// 空间复杂度：O(n)，用于存储邻接表、down 数组与显式栈。
// ============================================================================
// clang-format on

class Solution {
    public int longestPath(int[] parent, String s) {
        int n = parent.length;
        List<Integer>[] g = new List[n];
        Arrays.setAll(g, k -> new ArrayList<>());
        for (int i = 1; i < n; ++i) {
            g[parent[i]].add(i);
        }
        int[] down = new int[n];
        int ans = 0;
        Deque<int[]> stk = new ArrayDeque<>();
        stk.push(new int[] {0, 0});
        while (!stk.isEmpty()) {
            int[] cur = stk.pop();
            int i = cur[0], state = cur[1];
            // 首次访问节点 i：先压入离开标记 (i, 1)，再压入所有子节点
            if (state == 0) {
                stk.push(new int[] {i, 1});
                for (int j : g[i]) {
                    stk.push(new int[] {j, 0});
                }
            } else {
                int mx = 0;
                for (int j : g[i]) {
                    int x = down[j] + 1;
                    // 后序离开节点 i：相邻字符不同时，用 mx + x 更新全局最长边数
                    if (s.charAt(i) != s.charAt(j)) {
                        ans = Math.max(ans, mx + x);
                        mx = Math.max(mx, x);
                    }
                }
                // 记录从节点 i 向下的最长合法链长供父节点使用
                down[i] = mx;
            }
        }
        return ans + 1;
    }
}
