// clang-format off
// ============================================================================
// 3013. 将数组分成最小总代价的子数组 II - 方法一：滑动窗口 + 双有序集合
// 【算法思路】
// 第一个子数组的首元素固定为 nums[0]，其余 k - 1 个子数组的首元素必须全部落在长度为 dist + 1 的连续滑动窗口内，问题转化为求所有长度为 dist + 1 的窗口中最小的 k - 1 个元素之和的最小值。
// 维护两个有序集合 l 与 r：l 保存当前窗口中最小的 k - 1 个元素及其总和 s（含 nums[0]），r 保存窗口内其余元素；窗口右移时删除滑出元素、插入新元素，再通过 l2r / r2l 平衡 l 的大小恰为 k - 1。
// 【图示推演】
// 以 nums = [1, 3, 2, 6, 4, 2], k = 3 (需再选 2 个), dist = 3 (窗口大小 4) 为例：
//   初始窗口 [3, 2, 6, 4]：l = {2, 3}, r = {4, 6}, s = 1 + 2 + 3 = 6
//   右移加入 2、移除 3 -> 窗口 [2, 6, 4, 2]：l = {2, 2}, r = {4, 6}, s = 1 + 2 + 2 = 5
// 所有窗口最小代价 ans = 5。
// 【复杂度分析】
// 时间复杂度 O(n log(dist))，每个元素进出有序集合常数次；空间复杂度 O(dist)。
// ============================================================================
// clang-format on

class Solution {
public:
    long long minimumCost(vector<int>& nums, int k, int dist) {
        --k;
        multiset<int> l(nums.begin() + 1, nums.begin() + dist + 2), r;
        long long s = accumulate(nums.begin(), nums.begin() + dist + 2, 0LL);
        // 将初始窗口中多余的较大元素移入右集合 r，保持 l 大小恰为 k
        while (l.size() > k) {
            int x = *l.rbegin();
            l.erase(l.find(x));
            s -= x;
            r.insert(x);
        }
        long long ans = s;
        for (int i = dist + 2; i < nums.size(); ++i) {
            // 窗口右滑：先移除滑出窗口的左端元素 nums[i - dist - 1]
            int x = nums[i - dist - 1];
            auto it = l.find(x);
            if (it != l.end()) {
                l.erase(it);
                s -= x;
            } else {
                r.erase(r.find(x));
            }
            int y = nums[i];
            // 根据与 l 最大值的大小关系将新元素插入 l 或 r，并重新平衡集合大小
            if (y < *l.rbegin()) {
                l.insert(y);
                s += y;
            } else {
                r.insert(y);
            }
            while (l.size() == k - 1) {
                int x = *r.begin();
                r.erase(r.find(x));
                l.insert(x);
                s += x;
            }
            while (l.size() == k + 1) {
                int x = *l.rbegin();
                l.erase(l.find(x));
                s -= x;
                r.insert(x);
            }
            ans = min(ans, s);
        }
        return ans;
    }
};
