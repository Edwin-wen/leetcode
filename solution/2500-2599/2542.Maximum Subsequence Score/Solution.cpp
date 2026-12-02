// clang-format off
// ============================================================================
// 2542. 最大子序列的分数 - 方法一：按 nums2 降序排序 + 小根堆
// 【算法思路】
// 将 (nums2[i], nums1[i]) 打包并按 nums2 降序排序。从左到右扫描时，当前元素的 nums2[i] 一定是已扫描集合中的最小值，因此只需从当前及之前的元素中选出最大的 k 个 nums1[j] 求和即可最大化分数。
// 使用小根堆 q 维护当前已选的最多 k 个 nums1 值及其总和 s：每加入一个元素，当堆大小达到 k 时，用 s * nums2[i] 更新最大分数 ans，然后弹出堆顶最小值（为后续元素腾出位置并保持堆中始终是最大的 k-1 个值）。
// 【图示推演】
// 以 nums1 = [1, 3, 3, 2], nums2 = [2, 1, 3, 4], k = 3 为例：
//   按 nums2 降序排序：[(4,2), (3,3), (2,1), (1,3)]
//   加入 (4,2): 堆 [2], s=2
//   加入 (3,3): 堆 [2,3], s=5
//   加入 (2,1): 堆 [1,2,3], s=6 -> ans=max(0, 6*2)=12 -> 弹出 1，s=5
//   加入 (1,3): 堆 [2,3,3], s=8 -> ans=max(12, 8*1)=12 -> 返回 12。
// 【复杂度分析】
// 时间复杂度：O(n log n)，排序与堆操作；空间复杂度：O(n)。
// ============================================================================
// clang-format on

class Solution {
public:
    long long maxScore(vector<int>& nums1, vector<int>& nums2, int k) {
        int n = nums1.size();
        vector<pair<int, int>> nums(n);
        for (int i = 0; i < n; ++i) {
            nums[i] = {-nums2[i], nums1[i]};
        }
        // 按 nums2 降序排序（存入 -nums2[i] 利用默认升序）
        sort(nums.begin(), nums.end());
        // 小根堆维护当前最大的 k 个 nums1 元素
        priority_queue<int, vector<int>, greater<int>> q;
        long long ans = 0, s = 0;
        for (auto& [a, b] : nums) {
            s += b;
            q.push(b);
            if (q.size() == k) {
                // 堆满 k 个元素时，以当前 nums2 为最小值更新最大分数并弹出最小堆顶
                ans = max(ans, s * -a);
                s -= q.top();
                q.pop();
            }
        }
        return ans;
    }
};