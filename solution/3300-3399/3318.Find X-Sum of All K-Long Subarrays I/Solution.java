// clang-format off
// ============================================================================
// 3318. 计算子数组的 x-sum I - 方法一：哈希表 + 有序集合
//
// 【算法思路】
// 使用哈希表 cnt 统计当前滑动窗口内各元素的出现频次，并维护两个按 (频次, 数值) 升序排列的有序集合：l 存放当前窗口中频次最高的至多 x 种元素，r 存放其余元素，同时用变量 s 动态维护集合 l 中所有元素的加权和 (频次 * 数值)。
// 窗口滑入或滑出元素 v 时，需遵循「先从集合中移除旧 (cnt[v], v) -> 更新 cnt[v] -> 将新 (cnt[v], v) 插入集合」的顺序，以保证有序集合内元素唯一且有序。
// 当窗口长度达到 k 时，通过在 l 和 r 之间迁移边界元素使 |l| 调整至 min(x, 不同元素数)，此时 s 即为当前窗口的 x-sum。
//
// 【图示推演】
// 以 nums = [1,1,2,2,3,4], k = 6, x = 2 为例：
//   窗口 [1,1,2,2,3,4] 频次对：(2,2), (2,1), (1,4), (1,3)
//   调整后 l = {(2,1), (2,2)}，r = {(1,3), (1,4)}
//   s = 2*1 + 2*2 = 6 -> answer[0] = 6
//   滑出 1、滑入 2 后：1 变为 (1,1) 落入 r，2 变为 (3,2) 留在 l，(1,4) 补入 l -> s = 3*2 + 1*4 = 10
//
// 【复杂度分析】
// 时间复杂度：O(n log k)，每个元素进出窗口各触发常数次有序集合的插入与删除。
// 空间复杂度：O(n)，哈希表与有序集合最多存储 O(k) <= O(n) 个不同元素。
// ============================================================================
// clang-format on

class Solution {
    private TreeSet<int[]> l = new TreeSet<>((a, b) -> a[0] == b[0] ? a[1] - b[1] : a[0] - b[0]);
    private TreeSet<int[]> r = new TreeSet<>(l.comparator());
    private Map<Integer, Integer> cnt = new HashMap<>();
    private int s;

    public int[] findXSum(int[] nums, int k, int x) {
        int n = nums.length;
        int[] ans = new int[n - k + 1];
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
            // l 数量不足 x 时，从 r 尾部取出最大元素对补入 l
            while (!r.isEmpty() && l.size() < x) {
                var p = r.pollLast();
                s += p[0] * p[1];
                l.add(p);
            }
            // l 数量超过 x 时，将 l 头部最小元素对移出到 r
            while (l.size() > x) {
                var p = l.pollFirst();
                s -= p[0] * p[1];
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
            s -= p[0] * p[1];
        } else {
            r.remove(p);
        }
    }

    private void add(int v) {
        if (!cnt.containsKey(v)) {
            return;
        }
        var p = new int[] {cnt.get(v), v};
        // 若新元素对大于 l 中最小元素，则直接加入 l 并累加贡献
        if (!l.isEmpty() && l.comparator().compare(l.first(), p) < 0) {
            l.add(p);
            s += p[0] * p[1];
        } else {
            r.add(p);
        }
    }
}
