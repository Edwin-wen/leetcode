// clang-format off
// ============================================================================
// 3261. 统计满足 K 约束的子字符串数量 II - 方法一：滑动窗口 + 前缀和
// 【算法思路】
// 用滑动窗口 [i, j] 预处理两项信息：d[i] 表示以 i 为左端点时右侧第一个不满足 k 约束的位置（初始为 n），pre[j+1] 表示右端点在 [0, j] 内的所有合法子串总数。
// 回答查询 [l, r] 时，令 p = min(r + 1, d[l])：右端点落在 [l, p - 1] 的所有子串左端点均不会越过 l，构成等差数列共 (p - l + 1) * (p - l) / 2 个；右端点落在 [p, r] 的子串其最左合法起点必 >= l，总数直接由 pre[r + 1] - pre[p] 在 O(1) 内得到。
// 【图示推演】
// 以 s = 「010101」, k = 1, query = [1, 4] 为例：
// 每个左端点的首个非法右端 d = [3, 4, 5, 6, 6, 6]
// 右端点合法数: [1, 2, 3, 3, 3, 3]，前缀和 pre = [0, 1, 3, 6, 9, 12, 15]
// p = min(5, d[1]=4) = 4 -> a = (4-1+1)*(4-1)/2 = 6, b = pre[5] - pre[4] = 3 -> 答案 9。
// 【复杂度分析】
// 时间复杂度 O(n + q)，空间复杂度 O(n)，其中 n 为字符串长度，q 为查询次数。
// ============================================================================
// clang-format on

class Solution {
    public long[] countKConstraintSubstrings(String s, int k, int[][] queries) {
        int[] cnt = new int[2];
        int n = s.length();
        int[] d = new int[n];
        Arrays.fill(d, n);
        long[] pre = new long[n + 1];
        for (int i = 0, j = 0; j < n; ++j) {
            cnt[s.charAt(j) - '0']++;
            while (cnt[0] > k && cnt[1] > k) {
                // 记录左端点 i 对应的首个非法右端点 j
                d[i] = j;
                cnt[s.charAt(i++) - '0']--;
            }
            // 累加右端点为 j 的合法子串数量到前缀和
            pre[j + 1] = pre[j] + j - i + 1;
        }
        int m = queries.length;
        long[] ans = new long[m];
        for (int i = 0; i < m; ++i) {
            int l = queries[i][0], r = queries[i][1];
            // 以 p 为界分别用等差数列与前缀和 O(1) 回答查询
            int p = Math.min(r + 1, d[l]);
            long a = (1L + p - l) * (p - l) / 2;
            long b = pre[r + 1] - pre[p];
            ans[i] = a + b;
        }
        return ans;
    }
}
