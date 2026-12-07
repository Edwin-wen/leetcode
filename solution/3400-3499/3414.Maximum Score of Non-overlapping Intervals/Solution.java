// clang-format off
// ============================================================================
// 3414. 不重叠区间的最大得分 - 方法一：排序 + 二分查找 + 动态规划
//
// 【题目描述】
// 给你一个二维整数数组 intervals，其中 intervals[i] = [l_i, r_i, weight_i]。区间 i 的起点为 l_i，终点为 r_i，权重为 weight_i。你最多可以选择 4 个互不重叠 的区间。所选择区间的 得分 定义为这些区间权重的总和。
//
// 返回一个至多包含 4 个下标且 字典序最小 的数组，表示从 intervals 中选中的互不重叠且得分最大的区间。
//
// 如果两个区间没有任何重叠点，则称二者 互不重叠 。特别地，如果两个区间共享左边界或右边界，也认为二者重叠。
//
// 示例 1：
//
// 输入： intervals = [[1,3,2],[4,5,2],[1,5,5],[6,9,3],[6,7,1],[8,9,1]]
//
// 输出： [2,3]
//
// 解释：
//
// 可以选择下标为 2 和 3 的区间，其权重分别为 5 和 3。
//
// 示例 2：
//
// 输入： intervals = [[5,8,1],[6,7,7],[4,7,3],[9,10,6],[7,8,2],[11,14,3],[3,5,5]]
//
// 输出： [1,3,5,6]
//
// 解释：
//
// 可以选择下标为 1、3、5 和 6 的区间，其权重分别为 7、6、3 和 5。
//
// 提示：
//
// - 1 <= intervals.length <= 5 * 10^4
//
// - intervals[i].length == 3
//
// - intervals[i] = [l_i, r_i, weight_i]
//
// - 1 <= l_i <= r_i <= 10^9
//
// - 1 <= weight_i <= 10^9
//
// 【算法思路】
// 将每个区间附加原始下标后按左端点升序排序，并用二分查找预处理 nxt[i]，表示第一个左端点严格大于区间 i 右端点的位置（端点重合视为重叠）。
// 定义 f[i][k] 表示从排序后第 i 个区间起最多选 k 个不重叠区间的最大权重和，g[i][k] 记录对应的字典序最小原始下标有序列表。
// 倒序转移：不选第 i 个区间继承 (f[i+1][k], g[i+1][k])；选第 i 个区间则从 (f[nxt[i]][k-1], g[nxt[i]][k-1]) 转移并有序插入当前原始下标，权重更大或同权字典序更小时更新。
//
// 【图示推演】
// 排序后区间 (l, r, w, orig_idx) 与 nxt[i] 转移示意:
//   i=0 [1,3,2,0] -> nxt[0]=2 ([4,5] 起不重叠)
//   i=1 [1,5,5,2] -> nxt[1]=3 ([6,9] 起不重叠)
//   转移 f[i][k] = max(不选: f[i+1][k], 选: f[nxt[i]][k-1] + w_i)
//   同分时比较升序原始下标序列 g[i][k]，最终返回 g[0][4]
//
// 【复杂度分析】
// 时间复杂度：O(n log n)，排序与 n 次二分均为 O(n log n)，DP 状态数 4n 且下标列表长度不超过 4。
// 空间复杂度：O(n)，用于存储排序数组、nxt 数组及 DP 状态表。
// ============================================================================
// clang-format on

class Solution {
    public int[] maximumWeight(List<List<Integer>> intervals) {
        int n = intervals.size();
        int[][] arr = new int[n][4];
        for (int i = 0; i < n; ++i) {
            List<Integer> e = intervals.get(i);
            arr[i] = new int[] {e.get(0), e.get(1), e.get(2), i};
        }
        // 附加原始下标后按左端点、右端点升序排序
        Arrays.sort(arr,
            (a, b) -> a[0] != b[0] ? Integer.compare(a[0], b[0]) : Integer.compare(a[1], b[1]));
        int[] nxt = new int[n];
        for (int i = 0; i < n; ++i) {
            // 二分查找首个左端点严格大于当前右端点的不重叠区间 nxt[i]
            nxt[i] = search(arr, arr[i][1], i + 1);
        }
        long[][] f = new long[n + 1][5];
        int[][][] g = new int[n + 1][5][];
        for (int k = 0; k < 5; ++k) {
            g[n][k] = new int[0];
        }
        for (int i = n - 1; i >= 0; --i) {
            g[i][0] = new int[0];
            for (int k = 1; k < 5; ++k) {
                long s1 = f[i + 1][k];
                int[] a1 = g[i + 1][k];
                long s2 = f[nxt[i]][k - 1] + arr[i][2];
                // 将当前原始下标有序插入方案数组，保持升序便于字典序比较
                int[] a2 = insert(g[nxt[i]][k - 1], arr[i][3]);
                // 优先取权重更大者，权重相同时取下标序列字典序更小者
                if (s2 > s1 || (s2 == s1 && less(a2, a1))) {
                    f[i][k] = s2;
                    g[i][k] = a2;
                } else {
                    f[i][k] = s1;
                    g[i][k] = a1;
                }
            }
        }
        return g[0][4];
    }

    private int search(int[][] arr, int x, int l) {
        int r = arr.length;
        while (l < r) {
            int mid = (l + r) >> 1;
            if (arr[mid][0] > x) {
                r = mid;
            } else {
                l = mid + 1;
            }
        }
        return l;
    }

    private int[] insert(int[] a, int x) {
        int n = a.length;
        int[] b = new int[n + 1];
        int i = 0;
        while (i < n && a[i] < x) {
            b[i] = a[i];
            ++i;
        }
        b[i] = x;
        while (i < n) {
            b[i + 1] = a[i];
            ++i;
        }
        return b;
    }

    private boolean less(int[] a, int[] b) {
        int m = Math.min(a.length, b.length);
        for (int i = 0; i < m; ++i) {
            if (a[i] != b[i]) {
                return a[i] < b[i];
            }
        }
        return a.length < b.length;
    }
}
