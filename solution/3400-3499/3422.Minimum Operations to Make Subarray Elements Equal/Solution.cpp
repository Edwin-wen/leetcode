// clang-format off
// ============================================================================
// 3422. 将子数组元素变为相等所需的最小操作数 - 方法一：对顶有序集合（滑动窗口中位数）
//
// 【算法思路】
// 将长度为 k 的子数组所有元素变为同一个目标值，最小总操作数在目标值为中位数时取到。
// 维护两个有序集合 l（较小半）与 r（较大半）及其元素和 s1、s2，保持 0 <= |r| - |l| <= 1，则 r 的最小元素 x 即为中位数。
// 窗口达到长度 k 时，代价为 (s2 - x * |r|) + (x * |l| - s1)；随后将滑出窗口的元素 nums[i - k + 1] 从对应集合中删除。
//
// 【图示推演】
// 示例: nums = [4, -3, 2, 1, -4, 6], k = 3
//   窗口 [4,-3,2]  -> l={-3}, r={2,4}, 中位数 x=2, 代价=(6-4)+(2-(-3))=7
//   窗口 [-3,2,1]  -> l={-3}, r={1,2}, 中位数 x=1, 代价=(3-2)+(1-(-3))=5
// 最终最小操作数为 5。
//
// 【复杂度分析】
// 时间复杂度：O(n log k)，每个元素进出有序集合及平衡调整均为 O(log k)。
// 空间复杂度：O(k)，两个有序集合共存储 k 个窗口元素。
// ============================================================================
// clang-format on

class Solution {
public:
    long long minOperations(vector<int>& nums, int k) {
        multiset<int> l, r;
        long long s1 = 0, s2 = 0, ans = 1e18;
        for (int i = 0; i < nums.size(); ++i) {
            l.insert(nums[i]);
            s1 += nums[i];
            // 先插入 l 再将 l 的最大值移入 r，保证 l 中元素均 <= r 中元素
            int y = *l.rbegin();
            l.erase(l.find(y));
            s1 -= y;
            r.insert(y);
            s2 += y;
            // 维持 |r| - |l| <= 1，确保 r 的最小值即为当前窗口中位数
            if (r.size() - l.size() > 1) {
                y = *r.begin();
                r.erase(r.find(y));
                s2 -= y;
                l.insert(y);
                s1 += y;
            }
            if (i >= k - 1) {
                long long x = *r.begin();
                // 利用两侧元素和 O(1) 计算到中位数的总距离，并移除滑出窗口的元素
                ans = min(ans, s2 - x * (int) r.size() + x * (int) l.size() - s1);
                int j = i - k + 1;
                if (r.contains(nums[j])) {
                    r.erase(r.find(nums[j]));
                    s2 -= nums[j];
                } else {
                    l.erase(l.find(nums[j]));
                    s1 -= nums[j];
                }
            }
        }
        return ans;
    }
};
