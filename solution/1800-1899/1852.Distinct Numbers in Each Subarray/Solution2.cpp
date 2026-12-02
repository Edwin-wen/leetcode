// clang-format off
// ============================================================================
// 1852. 每个子数组的数字种类数 - 方法二：定长滑动窗口 + 计数数组
//
// 【算法思路】
// 1. 题目中元素值范围较小（<= 10^5），可用定长计数数组 cnt 代替哈希表以消除哈希开销，同时用变量 v 实时维护当前窗口的不同数字种类数。
// 2. 右端元素进入窗口时，若 ++cnt[nums[i]] == 1，说明出现新种类，令 v++。
// 3. 左端元素移出窗口时，若 --cnt[nums[i-k]] == 0，说明该种类完全离开窗口，令 v--，随后记录 v。
//
// 【图示推演】
// 以 nums = [1, 2, 3, 2], k = 3 为例：
//   初始 [1,2,3]: cnt[1]=1, cnt[2]=1, cnt[3]=1 -> v = 3
//   右移 [2,3,2]: ++cnt[2]==2(v不变); --cnt[1]==0(v减1) -> v = 2
//   返回 [3, 2]
//
// 【复杂度分析】
// - 时间复杂度：O(n)，其中 n 为数组长度。
// - 空间复杂度：O(M)，其中 M = max(nums) <= 10^5。
// ============================================================================
// clang-format on

class Solution {
public:
    vector<int> distinctNumbers(vector<int>& nums, int k) {
        int m = *max_element(begin(nums), end(nums));
        // 以最大值为界开辟计数数组替代哈希表
        int cnt[m + 1];
        memset(cnt, 0, sizeof(cnt));
        int n = nums.size();
        int v = 0;
        vector<int> ans(n - k + 1);
        for (int i = 0; i < k; ++i) {
            // 频次由 0 变 1 时种类数 v 加 1
            if (++cnt[nums[i]] == 1) {
                ++v;
            }
        }
        ans[0] = v;
        for (int i = k; i < n; ++i) {
            if (++cnt[nums[i]] == 1) {
                ++v;
            }
            // 频次由 1 变 0 时种类数 v 减 1
            if (--cnt[nums[i - k]] == 0) {
                --v;
            }
            ans[i - k + 1] = v;
        }
        return ans;
    }
};