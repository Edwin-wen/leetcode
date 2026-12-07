// clang-format off
// ============================================================================
// 3310. 移除可疑的方法 - 方法一：两次 DFS
// 【题目描述】
// 你正在维护一个项目，该项目有 n 个方法，编号从 0 到 n - 1。
//
// 给你两个整数 n 和 k，以及一个二维整数数组 invocations，其中 invocations[i] = [a_i, b_i] 表示方法 a_i 调用了方法 b_i。
//
// 已知如果方法 k 存在一个已知的 bug。那么方法 k 以及它直接或间接调用的任何方法都被视为 可疑方法 ，我们需要从项目中移除这些方法。
//
// 只有当一组方法没有被这组之外的任何方法调用时，这组方法才能被移除。
//
// 返回一个数组，包含移除所有 可疑方法 后剩下的所有方法。你可以以任意顺序返回答案。如果无法移除 所有 可疑方法，则 不 移除任何方法。
//
// 示例 1:
//
// 输入: n = 4, k = 1, invocations = [[1,2],[0,1],[3,2]]
//
// 输出: [0,1,2,3]
//
// 解释:
//
// [图示见题面]
//
// 方法 2 和方法 1 是可疑方法，但它们分别直接被方法 3 和方法 0 调用。由于方法 3 和方法 0 不是可疑方法，我们无法移除任何方法，故返回所有方法。
//
// 示例 2:
//
// 输入: n = 5, k = 0, invocations = [[1,2],[0,2],[0,1],[3,4]]
//
// 输出: [3,4]
//
// 解释:
//
// [图示见题面]
//
// 方法 0、方法 1 和方法 2 是可疑方法，且没有被任何其他方法直接调用。我们可以移除它们。
//
// 示例 3:
//
// 输入: n = 3, k = 2, invocations = [[1,2],[0,1],[2,0]]
//
// 输出: []
//
// 解释:
//
// [图示见题面]
//
// 所有方法都是可疑方法。我们可以移除它们。
//
// 提示:
//
// - 1 <= n <= 10^5
//
// - 0 <= k <= n - 1
//
// - 0 <= invocations.length <= 2 * 10^5
//
// - invocations[i] == [a_i, b_i]
//
// - 0 <= a_i, b_i <= n - 1
//
// - a_i != b_i
//
// - invocations[i] != invocations[j]
//
// 【算法思路】
// 首先建有向图 g（a -> b）和无向图 f（a <-> b）。第一次从 k 出发沿有向图 g 做 DFS，标记所有直接或间接被 k 调用的可疑方法 suspicious。
// 若存在非可疑方法调用了可疑方法，则整组可疑方法都无法移除；等价地，第二次从所有非可疑节点出发沿无向图 f 做 DFS，将所有可达节点撤销可疑标记（置为 false），最终返回所有未被标记为可疑的方法。
// 【图示推演】
// n = 4, k = 1, invocations = [[1,2],[0,1],[3,2]]
// 第一次 DFS(g, 1): 沿有向边 1->2，suspicious = {1, 2}
// 第二次 DFS(f, 0): 0 非可疑，沿无向边 0-1-2-3 撤销 {1, 2} 的可疑标记
// 最终剩余所有方法 [0, 1, 2, 3]
// 【复杂度分析】
// 时间复杂度：O(n + m)，其中 n 为方法数，m 为调用关系数，两次 DFS 各遍历全图一次。
// 空间复杂度：O(n + m)，用于存储有向图、无向图及递归栈。
// ============================================================================
// clang-format on

class Solution {
    private boolean[] suspicious;
    private boolean[] vis;
    private List<Integer>[] f;
    private List<Integer>[] g;

    public List<Integer> remainingMethods(int n, int k, int[][] invocations) {
        suspicious = new boolean[n];
        vis = new boolean[n];
        f = new List[n];
        g = new List[n];
        Arrays.setAll(f, i -> new ArrayList<>());
        Arrays.setAll(g, i -> new ArrayList<>());
        for (var e : invocations) {
            // 同时建立无向图 f 和有向图 g
            int a = e[0], b = e[1];
            f[a].add(b);
            f[b].add(a);
            g[a].add(b);
        }
        dfs(k);
        for (int i = 0; i < n; ++i) {
            if (!suspicious[i] && !vis[i]) {
                dfs2(i);
            }
        }
        List<Integer> ans = new ArrayList<>();
        for (int i = 0; i < n; ++i) {
            if (!suspicious[i]) {
                ans.add(i);
            }
        }
        return ans;
    }

    // 第一次 DFS：沿有向调用边标记所有可疑方法
    private void dfs(int i) {
        suspicious[i] = true;
        for (int j : g[i]) {
            if (!suspicious[j]) {
                dfs(j);
            }
        }
    }

    // 第二次 DFS：从非可疑方法沿无向边扩散，撤销可疑标记
    private void dfs2(int i) {
        vis[i] = true;
        for (int j : f[i]) {
            if (!vis[j]) {
                suspicious[j] = false;
                dfs2(j);
            }
        }
    }
}
