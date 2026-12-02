// clang-format off
// ============================================================================
// 480. 滑动窗口中位数 - 方法二：双有序集合（平衡树）
//
// 【算法思路】
// 利用支持 O(log k) 插入与按值删除的有序多重集合（如 C++ multiset、Python SortedList、Java TreeMap、Go 红黑树、TS Treap）分别维护较小的一半 l 与较大的一半 r。
// 每读入新元素 x：先将其插入右侧集合 r，再把 r 的最小值移入左侧集合 l；若 l.size - r.size > 1，则把 l 的最大值移回 r，保持 l.size == r.size 或 l.size == r.size + 1。
// 当窗口达到长度 k 后，按 k 的奇偶性取 l 最大值或 (l 最大值 + r 最小值) / 2 计入答案，随后直接从 l 或 r 中删除滑出窗口的元素 nums[i - k + 1]。
//
// 【图示推演】
// 以 nums = [1, 3, -1, -3], k = 3 为例：
// i=0(1): r={1} -> 移入 l={1}, r={}
// i=1(3): r={3} -> l={1,3} (差2) -> 移最大到 r: l={1}, r={3}
// i=2(-1): r={-1,3} -> 移最小到 l: l={-1,1}, r={3} -> 窗满得中位数 1 -> 删 nums[0]=1 -> l={-1}, r={3}
// i=3(-3): r={-3,3} -> l={-3,-1}, r={3} -> 窗满得中位数 -1。
//
// 【复杂度分析】
// 时间复杂度：O(n log k)，每次插入、迁移、删最值及按值删除均为 O(log k)。
// 空间复杂度：O(k)，两个有序集合中共只保留当前窗口的 k 个元素。
// ============================================================================
// clang-format on

class Solution {
    public double[] medianSlidingWindow(int[] nums, int k) {
        TreeMap<Integer, Integer> l = new TreeMap<>();
        TreeMap<Integer, Integer> r = new TreeMap<>();
        int n = nums.length;
        double[] ans = new double[n - k + 1];
        int lSize = 0, rSize = 0;
        for (int i = 0; i < n; ++i) {
            // 利用 TreeMap 计数模拟多重有序集合：先入 r 再迁移最小键到 l
            r.merge(nums[i], 1, Integer::sum);
            int x = r.firstKey();
            if (r.merge(x, -1, Integer::sum) == 0) {
                r.remove(x);
            }
            l.merge(x, 1, Integer::sum);
            ++lSize;
            // 当左集合元素数比右集合多超过 1 个时，将左集合最大键迁回 r
            while (lSize - rSize > 1) {
                x = l.lastKey();
                if (l.merge(x, -1, Integer::sum) == 0) {
                    l.remove(x);
                }
                r.merge(x, 1, Integer::sum);
                --lSize;
                ++rSize;
            }
            int j = i - k + 1;
            if (j >= 0) {
                // 窗口形成后直接读取 l 最大键或两树端点均值，并删除窗口左边界元素
                ans[j] = k % 2 == 1 ? l.lastKey() : ((double) l.lastKey() + r.firstKey()) / 2;
                if (l.containsKey(nums[j])) {
                    if (l.merge(nums[j], -1, Integer::sum) == 0) {
                        l.remove(nums[j]);
                    }
                    --lSize;
                } else {
                    if (r.merge(nums[j], -1, Integer::sum) == 0) {
                        r.remove(nums[j]);
                    }
                    --rSize;
                }
            }
        }
        return ans;
    }
}
