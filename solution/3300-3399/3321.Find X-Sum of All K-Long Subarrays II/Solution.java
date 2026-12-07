// clang-format off
// ============================================================================
// 3321. 计算子数组的 x-sum II - 方法一：哈希表 + 有序集合
//
// 【题目描述】
// 给你一个由 n 个整数组成的数组 nums，以及两个整数 k 和 x。
//
// 数组的 x-sum 计算按照以下步骤进行：
//
// - 统计数组中所有元素的出现次数。
//
// - 仅保留出现频率最高的前 x 种元素。如果两种元素的出现次数相同，则数值 较大 的元素被认为出现次数更多。
//
// - 计算结果数组的和。
//
// 注意，如果数组中的不同元素少于 x 个，则其 x-sum 是数组的元素总和。
//
// 返回一个长度为 n - k + 1 的整数数组 answer，其中 answer[i] 是 子数组 nums[i..i + k - 1] 的 x-sum。
//
// 子数组 是数组内的一个连续 非空 的元素序列。
//
// 示例 1：
//
// 输入：nums = [1,1,2,2,3,4,2,3], k = 6, x = 2
//
// 输出：[6,10,12]
//
// 解释：
//
// - 对于子数组 [1, 1, 2, 2, 3, 4]，只保留元素 1 和 2。因此，answer[0] = 1 + 1 + 2 + 2。
//
// - 对于子数组 [1, 2, 2, 3, 4, 2]，只保留元素 2 和 4。因此，answer[1] = 2 + 2 + 2 + 4。注意 4 被保留是因为其数值大于出现其他出现次数相同的元素（3 和 1）。
//
// - 对于子数组 [2, 2, 3, 4, 2, 3]，只保留元素 2 和 3。因此，answer[2] = 2 + 2 + 2 + 3 + 3。
//
// 示例 2：
//
// 输入：nums = [3,8,7,8,7,5], k = 2, x = 2
//
// 输出：[11,15,15,15,12]
//
// 解释：
//
// 由于 k == x，answer[i] 等于子数组 nums[i..i + k - 1] 的总和。
//
// 提示：
//
// - nums.length == n
//
// - 1 <= n <= 10^5
//
// - 1 <= nums[i] <= 10^9
//
// - 1 <= x <= k <= nums.length
//
// 【算法思路】
// 本题与 3318 题题意相同，但数据规模扩大到 n <= 10^5 且元素值可达 10^9，需要用 64 位整数维护答案并在 O(log k) 时间内动态更新滑动窗口的 top-x 元素。
// 使用哈希表 cnt 统计窗口内各元素频次，两个按 (频次, 数值) 升序排列的有序集合 l（维护前 x 大）和 r（维护其余元素），以及 64 位整数 s 实时记录 l 中所有元素的加权和 (频次 * 数值)。
// 每次元素入窗或出窗时，先按旧频次从集合删除，更新 cnt 后再按新频次插入；窗口满 k 个元素时平衡 l 和 r 的大小至 |l| = min(x, 不同元素数)，即可直接记录 s。
//
// 【图示推演】
// 以 nums = [1,1,2,2,3,4], k = 6, x = 2 为例：
//   频次对按 (cnt, val) 排序：(1,3) < (1,4) < (2,1) < (2,2)
//   维护划分：r = {(1,3), (1,4)} | l = {(2,1), (2,2)}
//   s = 2*1 + 2*2 = 6 -> 记录 answer[0] = 6
//   窗口右移时通过 O(log k) 增删与边界迁移，在线性扫描中完成全部窗口求解。
//
// 【复杂度分析】
// 时间复杂度：O(n log k)，每个元素入窗和出窗各触发常数次有序集合操作。
// 空间复杂度：O(n)，哈希表与两个有序集合共占用 O(k) <= O(n) 空间。
// ============================================================================
// clang-format on

class Solution {
    private TreeSet<int[]> l = new TreeSet<>((a, b) -> a[0] == b[0] ? a[1] - b[1] : a[0] - b[0]);
    private TreeSet<int[]> r = new TreeSet<>(l.comparator());
    private Map<Integer, Integer> cnt = new HashMap<>();
    private long s;

    public long[] findXSum(int[] nums, int k, int x) {
        int n = nums.length;
        long[] ans = new long[n - k + 1];
        for (int i = 0; i < n; ++i) {
            int v = nums[i];
            // 右端元素入窗：先删旧频次对，更新计数后再插入新频次对
            remove(v);
            cnt.merge(v, 1, Integer::sum);
            add(v);
            int j = i - k + 1;
            if (j < 0) {
                continue;
            }
            // l 数量不足 x 时，从 r 尾部弹出最大元素对补入 l
            while (!r.isEmpty() && l.size() < x) {
                var p = r.pollLast();
                s += 1L * p[0] * p[1];
                l.add(p);
            }
            // l 数量超过 x 时，将 l 头部最小元素对移出到 r
            while (l.size() > x) {
                var p = l.pollFirst();
                s -= 1L * p[0] * p[1];
                r.add(p);
            }
            ans[j] = s;

            remove(nums[j]);
            cnt.merge(nums[j], -1, Integer::sum);
            add(nums[j]);
        }
        return ans;
    }

    private void remove(int v) {
        if (!cnt.containsKey(v)) {
            return;
        }
        var p = new int[] {cnt.get(v), v};
        if (l.contains(p)) {
            l.remove(p);
            s -= 1L * p[0] * p[1];
        } else {
            r.remove(p);
        }
    }

    private void add(int v) {
        if (!cnt.containsKey(v)) {
            return;
        }
        var p = new int[] {cnt.get(v), v};
        // 若新元素对大于 l 中最小元素，则加入 l 并以 long 累加贡献
        if (!l.isEmpty() && l.comparator().compare(l.first(), p) < 0) {
            l.add(p);
            s += 1L * p[0] * p[1];
        } else {
            r.add(p);
        }
    }
}
