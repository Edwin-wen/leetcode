// clang-format off
// ============================================================================
// 3801. 合并有序列表的最小成本 - 方法一：状态压缩动态规划
// 【题目描述】
// 给你一个二维整数数组 lists，其中每个 lists[i] 是一个按照 非递减顺序 排序的非空整数数组。
//
// 你可以 重复 选择两个列表 a = lists[i] 和 b = lists[j]（i != j），并将它们合并。合并 a 和 b 的 成本 为：
//
// len(a) + len(b) + abs(median(a) - median(b))，其中 len 和 median 分别表示列表的长度和中位数。
//
// 合并 a 和 b 后，从 lists 中移除 a 和 b，并将新的合并后 有序列表（元素按从小到大排列）插入到 lists 中的 任意 位置。重复此过程直到只剩下 一个 列表。
//
// 返回将所有列表合并为一个有序列表所需的 最小总成本。
//
// 数组的 中位数 是指排序后位于中间的元素。如果数组元素数量为偶数，则取左侧中间元素。
//
// 示例 1：
//
// 输入: lists = [[1,3,5],[2,4],[6,7,8]]
//
// 输出: 18
//
// 解释:
//
// 合并 a = [1, 3, 5] 和 b = [2, 4]：
//
// - len(a) = 3，len(b) = 2
//
// - median(a) = 3，median(b) = 2
//
// - cost = len(a) + len(b) + abs(median(a) - median(b)) = 3 + 2 + abs(3 - 2) = 6
//
// 此时 lists 变为 [[1, 2, 3, 4, 5], [6, 7, 8]]。
//
// 合并 a = [1, 2, 3, 4, 5] 和 b = [6, 7, 8]：
//
// - len(a) = 5，len(b) = 3
//
// - median(a) = 3，median(b) = 7
//
// - cost = len(a) + len(b) + abs(median(a) - median(b)) = 5 + 3 + abs(3 - 7) = 12
//
// 此时 lists 变为 [[1, 2, 3, 4, 5, 6, 7, 8]]，总成本为 6 + 12 = 18。
//
// 示例 2：
//
// 输入: lists = [[1,1,5],[1,4,7,8]]
//
// 输出: 10
//
// 解释:
//
// 合并 a = [1, 1, 5] 和 b = [1, 4, 7, 8]：
//
// - len(a) = 3，len(b) = 4
//
// - median(a) = 1，median(b) = 4
//
// - cost = len(a) + len(b) + abs(median(a) - median(b)) = 3 + 4 + abs(1 - 4) = 10
//
// 此时 lists 变为 [[1, 1, 1, 4, 5, 7, 8]]，总成本为 10。
//
// 示例 3：
//
// 输入: lists = [[1],[3]]
//
// 输出: 4
//
// 解释:
//
// 合并 a = [1] 和 b = [3]：
//
// - len(a) = 1，len(b) = 1
//
// - median(a) = 1，median(b) = 3
//
// - cost = len(a) + len(b) + abs(median(a) - median(b)) = 1 + 1 + abs(1 - 3) = 4
//
// 此时 lists 变为 [[1, 3]]，总成本为 4。
//
// 示例 4：
//
// 输入: lists = [[1],[1]]
//
// 输出: 2
//
// 解释:
//
// 总成本为 len(a) + len(b) + abs(median(a) - median(b)) = 1 + 1 + abs(1 - 1) = 2。
//
// 提示：
//
// - 2 <= lists.length <= 12
//
// - 1 <= lists[i].length <= 500
//
// - -10^9 <= lists[i][j] <= 10^9
//
// - lists[i] 按照非递减顺序排序。
//
// - lists[i].length 的总和不超过 2000。
//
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
