// clang-format off
// ============================================================================
// 3321. 计算子数组的 x-sum II - 方法一：哈希表 + 有序集合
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
