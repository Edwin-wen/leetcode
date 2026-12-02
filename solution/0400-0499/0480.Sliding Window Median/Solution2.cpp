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
public:
    vector<double> medianSlidingWindow(vector<int>& nums, int k) {
        multiset<int> l, r;
        int n = nums.size();
        vector<double> ans;
        for (int i = 0; i < n; ++i) {
            // 新元素先入右半集合 r 再把 r 最小值移入 l，保证 l 中所有元素 <= r 中所有元素
            r.insert(nums[i]);
            l.insert(*r.begin());
            r.erase(r.begin());
            // 若左半集合元素过多，将 l 最大值移回 r 维持平衡
            while (l.size() - r.size() > 1) {
                r.insert(*l.rbegin());
                l.erase(prev(l.end()));
            }
            int j = i - k + 1;
            if (j >= 0) {
                // 窗口满 k 个元素后计算中位数，并直接从 l 或 r 中删除滑出窗口的左端元素
                ans.push_back(k % 2 ? *l.rbegin() : ((double) *l.rbegin() + *r.begin()) / 2);
                auto it = l.find(nums[j]);
                if (it != l.end()) {
                    l.erase(it);
                } else {
                    r.erase(r.find(nums[j]));
                }
            }
        }
        return ans;
    }
};
