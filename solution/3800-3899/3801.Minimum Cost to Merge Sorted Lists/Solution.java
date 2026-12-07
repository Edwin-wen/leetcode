// clang-format off
// ============================================================================
// 3801. 合并有序列表的最小成本 - 方法一：状态压缩动态规划
// 【算法思路】
// 任意子集 i 合并后的总长度 cnt[i] 和左中位数 med[i] 仅由子集本身决定，与合并顺序无关。
// 先收集所有去重排序后的候选值 vals；对每个非空子集 i，通过二分 vals 并在各有序列表中用 upper_bound 统计 <= vals[mid] 的元素总数，求出第 (cnt[i] + 1) / 2 小的元素即 med[i]。
// 定义 f[i] 表示将子集 i 合并为一个列表的最小代价：单元素集合 f[i] = 0；否则枚举 i 的非空真子集 j（令 k = i ^ j，取 j <= k 去重），状态转移为 f[i] = min(f[j] + f[k] + |med[j] - med[k]|) + cnt[i]。
// 【图示推演】
// 以 lists = [[1,3,5], [2,4], [6,7,8]] 为例（二进制位 0, 1, 2）：
// 单集: f[001]=0(med=3), f[010]=0(med=2), f[100]=0(med=7)
// 合并 {0,1} -> f[011] = 0 + 0 + |3-2| + 5 = 6, med[011] = 3
// 合并 {0,1} 与 {2} -> f[111] = f[011] + f[100] + |3-7| + 8 = 6 + 0 + 4 + 8 = 18
// 【复杂度分析】
// 时间复杂度：O(3^n + 2^n * n * log V * log L)，其中 n <= 12 为列表数，V 为不同元素个数，L 为单列表最大长度。
// 空间复杂度：O(2^n + V)，用于存储子集长度、中位数与 DP 数组。
// ============================================================================
// clang-format on

class Solution {
    public long minMergeCost(int[][] lists) {
        int n = lists.length;
        int tot = 0;
        for (int[] v : lists) {
            tot += v.length;
        }
        int[] vals = new int[tot];
        int p = 0;
        for (int[] v : lists) {
            for (int x : v) {
                vals[p++] = x;
            }
        }
        Arrays.sort(vals);
        int m = 0;
        for (int i = 0; i < tot; ++i) {
            if (m == 0 || vals[i] != vals[m - 1]) {
                vals[m++] = vals[i];
            }
        }
        int[] cnt = new int[1 << n];
        int[] med = new int[1 << n];
        for (int i = 1; i < 1 << n; ++i) {
            for (int j = 0; j < n; ++j) {
                if ((i >> j & 1) == 1) {
                    cnt[i] += lists[j].length;
                }
            }
            int need = (cnt[i] + 1) / 2;
            int l = 0, r = m - 1;
            // 二分值域 vals 求解子集 i 的第 (cnt[i]+1)/2 小元素
            while (l < r) {
                int mid = (l + r) >> 1;
                int le = 0;
                for (int b = i; b > 0; b &= b - 1) {
                    int id = Integer.numberOfTrailingZeros(b);
                    // 累加子集内各有序列表中 <= vals[mid] 的元素数量
                    le += upperBound(lists[id], vals[mid]);
                    if (le >= need) {
                        break;
                    }
                }
                if (le >= need) {
                    r = mid;
                } else {
                    l = mid + 1;
                }
            }
            med[i] = vals[l];
        }

        long[] f = new long[1 << n];
        Arrays.fill(f, Long.MAX_VALUE / 4);
        for (int i = 1; i < 1 << n; ++i) {
            if (Integer.bitCount(i) == 1) {
                f[i] = 0;
                continue;
            }
            // 枚举子集 i 的真子集 j 及其补集 k，转移更新 f[i]
            for (int j = (i - 1) & i; j > 0; j = (j - 1) & i) {
                int k = i ^ j;
                if (j <= k) {
                    f[i] = Math.min(f[i], f[j] + f[k] + Math.abs(med[j] - med[k]));
                }
            }
            // 补上最后一次合并的长度代价 cnt[i]
            f[i] += cnt[i];
        }
        return f[(1 << n) - 1];
    }

    private int upperBound(int[] a, int x) {
        int l = 0, r = a.length;
        while (l < r) {
            int mid = (l + r) >> 1;
            if (a[mid] <= x) {
                l = mid + 1;
            } else {
                r = mid;
            }
        }
        return l;
    }
}
