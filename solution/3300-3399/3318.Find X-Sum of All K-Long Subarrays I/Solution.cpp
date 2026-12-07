// clang-format off
// ============================================================================
// 3318. 计算子数组的 x-sum I - 方法一：哈希表 + 有序集合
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
// - 1 <= n == nums.length <= 50
//
// - 1 <= nums[i] <= 50
//
// - 1 <= x <= k <= nums.length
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
