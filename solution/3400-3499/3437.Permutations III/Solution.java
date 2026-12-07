// clang-format off
// ============================================================================
// 3437. 全排列 III - 方法一：回溯
//
// 【算法思路】
// 按位置从左到右枚举 1..n 填入当前排列 t，用 vis 数组标记已使用的数字；由于按升序枚举 j，自然保证输出按字典序排列。
// 填第 i 个位置时，要求 j 未使用且满足 i == 0 或 t[i - 1] 与 j 奇偶性不同，不满足则剪枝跳过；当 i == n 时将当前排列拷贝加入结果。
//
// 【图示推演】
// 示例: n = 3 的回溯搜索树:
//   i=0 选 1 -> i=1 仅可选偶 2 -> i=2 选 3 -> 收录 [1, 2, 3]
//   i=0 选 2 -> i=1 选 1 -> i=2 剩 3(同奇剪枝); 选 3 -> 剩 1(同奇剪枝)
//   i=0 选 3 -> i=1 仅可选偶 2 -> i=2 选 1 -> 收录 [3, 2, 1]
// 结果: [[1, 2, 3], [3, 2, 1]]
//
// 【复杂度分析】
// 时间复杂度：O(n * n!)，最坏情况遍历所有交替排列，拷贝每个排列需 O(n)。
// 空间复杂度：O(n)，递归栈与 vis/t 辅助数组占用 O(n)（不计返回值）。
// ============================================================================
// clang-format on

class Solution {
    private List<int[]> ans = new ArrayList<>();
    private boolean[] vis;
    private int[] t;
    private int n;

    public int[][] permute(int n) {
        this.n = n;
        t = new int[n];
        vis = new boolean[n + 1];
        dfs(0);
        return ans.toArray(new int[0][]);
    }

    private void dfs(int i) {
        // 所有位置填满后克隆收录当前交替排列
        if (i >= n) {
            ans.add(t.clone());
            return;
        }
        for (int j = 1; j <= n; ++j) {
            // 剪枝：仅选择未使用且与前一位奇偶性不同的数字 j
            if (!vis[j] && (i == 0 || t[i - 1] % 2 != j % 2)) {
                vis[j] = true;
                t[i] = j;
                dfs(i + 1);
                // 递归返回后撤销访问标记
                vis[j] = false;
            }
        }
    }
}
