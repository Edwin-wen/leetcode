// clang-format off
// ============================================================================
// 2763. 所有子数组中不平衡数字之和 - 方法一：枚举 + 有序集合
// 【算法思路】
// 1. 固定子数组左端点 i，向右枚举右端点 j，用有序集合维护 nums[i..j] 中的元素，并增量维护当前不平衡数 cnt。
// 2. 插入 x = nums[j] 前，在有序集合中查找其后继 k（首个 >= x）与前驱 h（最大 < x）：
//    - 若 k 存在且 k - x > 1，新增 1 个间隔；若 h 存在且 x - h > 1，新增 1 个间隔；
//    - 若 h 与 k 同时存在且 k - h > 1，说明原间隔被 x 拆开，需减去 1。
// 3. 将 x 插入集合并把 cnt 累加到答案 ans。
// 【图示推演】
// 例: nums = [2, 3, 1, 4], 固定 i=1 (从 3 开始)
// j=1 (3): s={3}, cnt=0 -> ans+=0
// j=2 (1): 后继 k=3, 3-1>1 -> cnt=1, s={1,3} -> ans+=1
// j=3 (4): 前驱 h=3, 4-3=1 -> cnt=1, s={1,3,4} -> ans+=1
// 【复杂度分析】
// 时间复杂度：O(n^2 log n)；空间复杂度：O(n)，其中 n 为数组长度。
// ============================================================================
// clang-format on

class Solution {
public:
    int sumImbalanceNumbers(vector<int>& nums) {
        int n = nums.size();
        int ans = 0;
        for (int i = 0; i < n; ++i) {
            multiset<int> s;
            int cnt = 0;
            for (int j = i; j < n; ++j) {
                // 查找首个大于等于 nums[j] 的后继元素位置
                auto it = s.lower_bound(nums[j]);
                // 若新元素与后继差值大于 1，不平衡数加 1
                if (it != s.end() && *it - nums[j] > 1) {
                    ++cnt;
                }
                if (it != s.begin() && nums[j] - *prev(it) > 1) {
                    ++cnt;
                }
                // 若原前驱与后继之间存在大于 1 的间隔，插入新元素后该旧间隔被拆开，减 1
                if (it != s.end() && it != s.begin() && *it - *prev(it) > 1) {
                    --cnt;
                }
                s.insert(nums[j]);
                ans += cnt;
            }
        }
        return ans;
    }
};