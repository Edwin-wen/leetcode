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
public:
    vector<int> findXSum(vector<int>& nums, int k, int x) {
        using pii = pair<int, int>;
        set<pii> l, r;
        int s = 0;
        unordered_map<int, int> cnt;
        auto add = [&](int v) {
            if (cnt[v] == 0) {
                return;
            }
            pii p = {cnt[v], v};
            // 若新元素对大于 l 中最小元素，则直接加入 top-x 集合 l 并更新和 s
            if (!l.empty() && p > *l.begin()) {
                s += p.first * p.second;
                l.insert(p);
            } else {
                r.insert(p);
            }
        };
        auto remove = [&](int v) {
            if (cnt[v] == 0) {
                return;
            }
            pii p = {cnt[v], v};
            auto it = l.find(p);
            // 若旧元素对位于 l 中，则先扣除其贡献再删除
            if (it != l.end()) {
                s -= p.first * p.second;
                l.erase(it);
            } else {
                r.erase(p);
            }
        };
        vector<int> ans;
        for (int i = 0; i < nums.size(); ++i) {
            // 右端元素入窗：先删旧频次对，更新计数后再插入新频次对
            remove(nums[i]);
            ++cnt[nums[i]];
            add(nums[i]);

            int j = i - k + 1;
            if (j < 0) {
                continue;
            }

            // l 数量不足 x 时，从 r 中取出最大元素对补入 l
            while (!r.empty() && l.size() < x) {
                pii p = *r.rbegin();
                s += p.first * p.second;
                r.erase(p);
                l.insert(p);
            }
            // l 数量超过 x 时，将 l 中最小元素对移出到 r
            while (l.size() > x) {
                pii p = *l.begin();
                s -= p.first * p.second;
                l.erase(p);
                r.insert(p);
            }
            ans.push_back(s);

            remove(nums[j]);
            --cnt[nums[j]];
            add(nums[j]);
        }
        return ans;
    }
};
