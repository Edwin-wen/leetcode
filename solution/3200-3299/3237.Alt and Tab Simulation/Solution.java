// clang-format off
// ============================================================================
// 3237. Alt 和 Tab 模拟 - 方法一：哈希表 + 逆序遍历
// 【算法思路】
// 越晚被查询的窗口最终排在越前面，因此从后往前逆序遍历 queries，用布尔数组或哈希集合 s 去重，首次遇到的窗口依次加入答案数组。
// 最后正序遍历初始数组 windows，将从未出现在 queries 中的窗口按原相对顺序追加到答案末尾。
// 【图示推演】
// 示例: windows = [1, 2, 3], queries = [3, 3, 2]
// 逆序扫 queries: q=2 (未见) -> ans=[2]; q=3 (未见) -> ans=[2, 3]; q=3 (已见跳过)
// 正序扫 windows: w=1 (未见) -> ans=[2, 3, 1]; w=2,3 (已见跳过)
// 最终状态: [2, 3, 1]
// 【复杂度分析】
// 时间复杂度 O(n + m)，空间复杂度 O(n)，其中 n 和 m 分别为 windows 和 queries 的长度。
// ============================================================================
// clang-format on

class Solution {
    public int[] simulationResult(int[] windows, int[] queries) {
        int n = windows.length;
        boolean[] s = new boolean[n + 1];
        int[] ans = new int[n];
        int k = 0;
        // 逆序遍历查询，越晚被切换的窗口越靠前
        for (int i = queries.length - 1; i >= 0; --i) {
            int q = queries[i];
            // 去重记录每个窗口最后一次被切换的顺序
            if (!s[q]) {
                ans[k++] = q;
                s[q] = true;
            }
        }
        // 将从未被查询过的窗口按初始顺序追加到末尾
        for (int w : windows) {
            if (!s[w]) {
                ans[k++] = w;
            }
        }
        return ans;
    }
}
