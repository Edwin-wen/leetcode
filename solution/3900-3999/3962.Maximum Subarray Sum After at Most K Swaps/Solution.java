// clang-format off
// ============================================================================
// 3962. 至多 K 次交换后最大子数组和 - 方法一：枚举子数组 + 树状数组
//
// 【题目描述】
// 给你一个整数数组 nums 和一个整数 k。
//
// 你可以对数组执行 至多 k 次交换操作。
//
// 在一次交换操作中，你可以选择任意两个下标 i 和 j 并交换 nums[i] 和 nums[j]。
//
// 返回一个整数，表示在执行交换后 可能的最大 子数组 和。
//
// 示例 1：
//
// 输入： nums = [1,-1,0,2], k = 1
//
// 输出： 3
//
// 解释：
//
// - 我们可以交换下标 1 和 3，得到数组 [1, 2, 0, -1]。
//
// - 子数组 [1, 2] 的和为 3，这是在至多 k = 1 次交换后可能的最大子数组和。
//
// 示例 2：
//
// 输入： nums = [4,3,2,4], k = 2
//
// 输出： 13
//
// 解释：
//
// 在至多 k = 2 次交换后，可能的最大子数组和是整个数组的和，即 13。
//
// 示例 3：
//
// 输入： nums = [-1,-2], k = 0
//
// 输出： -1
//
// 解释：
//
// - 允许进行 k = 0 次交换。
//
// - 可能的子数组为 [-1]、[-2] 和 [-1, -2]，其和分别为 -1、-2 和 -3。
//
// - 在这些和中，最大值为 -1。
//
// 提示：
//
// - 1 <= nums.length <= 1500
//
// - -10^5 <= nums[i] <= 10^5
//
// - 0 <= k <= nums.length
//
// 【算法思路】
// 对数组值域离散化后，用两棵树状数组分别维护当前子数组「段内」与「段外」各离散值的频次与元素和，支持 O(log n) 时间内查询第 k 小值及前 k 小/大元素和。
// 固定左端点 l 并向右扩展右端点 r，每次将 nums[r] 从段外移入段内并累加区间和 window。
// 由于将段内最小值与段外最大值配对交换的收益单调递减，在 [1, min(k, inCnt, outCnt)] 上二分最大有效交换次数 best，用段外前 best 大之和减去段内前 best 小之和更新答案。
//
// 【图示推演】
// 示例：nums = [1, -1, 0, 2], k = 1，离散化值域 values = [-1, 0, 1, 2]
// 枚举子数组 [0..1] = [1, -1]，window = 0，段内 = {-1, 1}，段外 = {0, 2}
// 交换上限 limit = min(1, 2, 2) = 1，二分 mid = 1：
//   段内第 1 小 = -1 < 段外第 1 大 = 2 -> best = 1
// 候选和 = window + 2 - (-1) = 3，遍历所有区间后最大值为 3
//
// 【复杂度分析】
// - 时间复杂度：O(n^2 log^2 n)，枚举 O(n^2) 个子数组，每次二分 O(log n) 配合树状数组倍增查询 O(log n)。
// - 空间复杂度：O(n)，离散化数组与两棵树状数组均占用 O(n) 空间。
// ============================================================================
// clang-format on

class Fenwick {
    int n;
    int[] count;
    long[] sum;

    Fenwick(int n) {
        this.n = n;
        count = new int[n + 1];
        sum = new long[n + 1];
    }

    void add(int idx, int cnt, long val) {
        ++idx;
        while (idx <= n) {
            count[idx] += cnt;
            sum[idx] += val;
            idx += idx & -idx;
        }
    }

    int prefixCount(int idx) {
        int res = 0;
        while (idx > 0) {
            res += count[idx];
            idx -= idx & -idx;
        }
        return res;
    }

    long prefixSum(int idx) {
        long res = 0;
        while (idx > 0) {
            res += sum[idx];
            idx -= idx & -idx;
        }
        return res;
    }

    // 树状数组上倍增查找第 k 小元素对应的离散化下标
    int kth(int k) {
        int idx = 0;
        for (int bit = Integer.highestOneBit(n); bit > 0; bit >>= 1) {
            int next = idx + bit;
            if (next <= n && count[next] < k) {
                idx = next;
                k -= count[next];
            }
        }
        return idx;
    }

    // 计算前 k 小元素之和：完整前缀加上第 k 小值剩余部分
    long sumSmallest(int k, int[] values) {
        if (k <= 0) {
            return 0;
        }
        int pos = kth(k);
        int before = prefixCount(pos);
        return prefixSum(pos) + (long) (k - before) * values[pos];
    }

    // 总和减去前 (total - k) 小元素之和，即得前 k 大元素之和
    long sumLargest(int k, int[] values) {
        int total = prefixCount(n);
        if (k <= 0) {
            return 0;
        }
        if (k >= total) {
            return prefixSum(n);
        }
        return prefixSum(n) - sumSmallest(total - k, values);
    }
}

class Solution {
    public long maxSum(int[] nums, int k) {
        int n = nums.length;
        int[] sorted = nums.clone();
        // 对值域排序去重完成离散化，将原数组映射为值域下标
        Arrays.sort(sorted);
        int m = 0;
        for (int i = 0; i < n; ++i) {
            if (i == 0 || sorted[i] != sorted[i - 1]) {
                sorted[m++] = sorted[i];
            }
        }
        int[] values = Arrays.copyOf(sorted, m);
        int[] idx = new int[n];
        for (int i = 0; i < n; ++i) {
            idx[i] = Arrays.binarySearch(values, nums[i]);
        }

        long ans = Long.MIN_VALUE;
        for (int l = 0; l < n; ++l) {
            Fenwick inside = new Fenwick(m);
            Fenwick outside = new Fenwick(m);
            for (int i = 0; i < n; ++i) {
                outside.add(idx[i], 1, nums[i]);
            }
            long window = 0;
            for (int r = l; r < n; ++r) {
                // 右端点右移时将 nums[r] 从段外树状数组移入段内树状数组
                outside.add(idx[r], -1, -nums[r]);
                inside.add(idx[r], 1, nums[r]);
                window += nums[r];
                int inCnt = r - l + 1;
                int outCnt = n - inCnt;
                int limit = Math.min(k, Math.min(inCnt, outCnt));
                if (limit == 0) {
                    ans = Math.max(ans, window);
                    continue;
                }
                int lo = 1;
                int hi = limit;
                int best = 0;
                // 二分最大有效交换次数：段内第 mid 小严格小于段外第 mid 大时仍有正收益
                while (lo <= hi) {
                    int mid = (lo + hi) >>> 1;
                    int small = inside.kth(mid);
                    int large = outside.kth(outCnt - mid + 1);
                    if (values[small] < values[large]) {
                        best = mid;
                        lo = mid + 1;
                    } else {
                        hi = mid - 1;
                    }
                }
                if (best == 0) {
                    ans = Math.max(ans, window);
                } else {
                    // 将段内最小的 best 个数替换为段外最大的 best 个数并更新最优解
                    long cand = window + outside.sumLargest(best, values)
                        - inside.sumSmallest(best, values);
                    ans = Math.max(ans, cand);
                }
            }
        }
        return ans;
    }
}
