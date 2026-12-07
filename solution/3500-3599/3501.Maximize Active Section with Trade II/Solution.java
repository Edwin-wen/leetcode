// clang-format off
// ============================================================================
// 3501. 操作后最大活跃区段数 II - 方法一：ST 表
// 【算法思路】
// 与 I 题相同，一次合法操作的净收益等于查询子串 s[L..R] 内某两段被 「1」 隔开的连续 「0」 的长度之和，答案即为整串 「1」 的总数 active 加上区间内最大净收益。
// 预处理所有连续 「0」 段的 (起始位置, 长度) 存入 zeros，并用 idx[i] 记录位置 i 左侧（含自身）最近的 「0」 段编号；对相邻两段 「0」 的长度之和建立稀疏表（ST 表），支持 O(1) 区间最大值查询。
// 回答查询 [L, R] 时分四种候选情况取最大值：1) 完全落在 [L, R] 内部的相邻 「0」 段对（ST 表 O(1) 查询）；2) 左端点 L 截断的残段与右端点 R 截断的残段恰好相邻；3) 左残段与其右侧第一个完整 「0」 段配对；4) 右残段与其左侧最后一个完整 「0」 段配对。
// 【图示推演】
// 以 s = 「0100」, queries = [[0,3], [0,2], [1,3]] 为例（active = 1）：
//   zeros = [(0,1), (2,2)]，相邻段和 st[0] = [1+2=3]
//   查询 [0,3]：左残段 cntL=1 (段0)，右残段 cntR=2 (段1)，相邻 -> 1 + 1 + 2 = 4
//   查询 [0,2]：左残段 cntL=1 (段0)，右残段 cntR=1 (段1)，相邻 -> 1 + 1 + 1 = 3
//   查询 [1,3]：区间内仅有 1 段 「0」 -> 无法交易 -> 返回 active = 1。
// 【复杂度分析】
// 时间复杂度：O(n log n + q)，其中 n 为字符串长度，q 为查询次数，建 ST 表 O(n log n)，每次查询 O(1)。
// 空间复杂度：O(n log n)，用于存储 「0」 段信息及 ST 表。
// ============================================================================
// clang-format on

class Solution {
    public List<Integer> maxActiveSectionsAfterTrade(String s, int[][] queries) {
        int n = s.length();
        int active = 0;
        for (int i = 0; i < n; ++i) {
            if (s.charAt(i) == '1') {
                ++active;
            }
        }
        List<Integer> ans = new ArrayList<>();
        if (s.indexOf('0') < 0) {
            for (int i = 0; i < queries.length; ++i) {
                ans.add(active);
            }
            return ans;
        }

        int[][] zeros = new int[n][2];
        int z = 0;
        int[] idx = new int[n];
        for (int i = 0; i < n; ++i) {
            if (s.charAt(i) == '0') {
                if (i > 0 && s.charAt(i - 1) == '0') {
                    ++zeros[z - 1][1];
                } else {
                    zeros[z][0] = i;
                    zeros[z++][1] = 1;
                }
            }
            // 扫描统计所有连续 「0」 段的 (起点, 长度) 及前缀最近段编号 idx
            idx[i] = z - 1;
        }

        int m = z - 1;
        int K = m > 0 ? 32 - Integer.numberOfLeadingZeros(m) : 0;
        int[][] st = new int[Math.max(K, 1)][Math.max(m, 0)];
        for (int i = 0; i < m; ++i) {
            // 对相邻 「0」 段长度之和建立 ST 表
            st[0][i] = zeros[i][1] + zeros[i + 1][1];
        }
        for (int k = 1; k < K; ++k) {
            for (int i = 0; i + (1 << k) <= m; ++i) {
                st[k][i] = Math.max(st[k - 1][i], st[k - 1][i + (1 << (k - 1))]);
            }
        }

        for (int[] q : queries) {
            int L = q[0], R = q[1];
            int iL = idx[L], iR = idx[R];
            int cntL = iL < 0 ? -1 : zeros[iL][1] - (L - zeros[iL][0]);
            int cntR = iR < 0 ? -1 : R - zeros[iR][0] + 1;
            int start = iL + 1;
            int end = iR - (s.charAt(R) == '0' ? 1 : 0);
            int best = active;
            if (start < end) {
                // 分别用 ST 表查询内部完整段对，并补充判断左右边界残段的三种配对情况
                best = Math.max(best, active + query(st, m, start, end - 1));
            }
            if (s.charAt(L) == '0' && s.charAt(R) == '0' && iL + 1 == iR) {
                best = Math.max(best, active + cntL + cntR);
            }
            if (s.charAt(L) == '0' && iL + 1 < iR + (s.charAt(R) == '1' ? 1 : 0)) {
                best = Math.max(best, active + cntL + zeros[iL + 1][1]);
            }
            if (s.charAt(R) == '0' && iL < iR - 1) {
                best = Math.max(best, active + cntR + zeros[iR - 1][1]);
            }
            ans.add(best);
        }
        return ans;
    }

    private int query(int[][] st, int m, int l, int r) {
        if (l > r || m <= 0) {
            return 0;
        }
        int k = 31 - Integer.numberOfLeadingZeros(r - l + 1);
        return Math.max(st[k][l], st[k][r - (1 << k) + 1]);
    }
}
