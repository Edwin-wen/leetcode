// clang-format off
// ============================================================================
// 1438. 绝对差不超过限制的最长连续子数组 - 方法三：滑动窗口 + 双单调队列
// 【算法思路】
// 用单调递减队列 maxq 维护窗口最大值下标，单调递增队列 minq 维护窗口最小值下标。
// 右指针 r 每次右移一步并将 r 入队；若当前窗口极差超过 limit，则左指针 l 右移一步并弹出已滑出窗口的队首。窗口长度只增不减，最终 n - l 即为最长合法长度。
// 【图示推演】
// nums = [8, 2, 4, 7], limit = 4, 初始 l = 0
// r=0(8): maxq=[0], minq=[0], 差 0 <= 4
// r=1(2): maxq=[0,1], minq=[1], 差 8-2=6 > 4 -> l=1, 弹出 maxq 队首 0
// r=2(4): maxq=[2], minq=[1,2], 差 4-2=2 <= 4
// r=3(7): maxq=[3], minq=[1,2,3], 差 7-2=5 > 4 -> l=2, 弹出 minq 队首 1 -> 返回 4 - 2 = 2
// 【复杂度分析】
// 时间复杂度 O(n)，空间复杂度 O(n)，每个元素至多入队出队各一次。
// ============================================================================
// clang-format on

class Solution {
public:
    int longestSubarray(vector<int>& nums, int limit) {
        deque<int> max_q;
        deque<int> min_q;
        int n = nums.size();
        int l = 0;

        for (int r = 0; r < n; ++r) {
            // 维护单调递减队列 max_q 以获取窗口最大值
            while (!max_q.empty() && nums[max_q.back()] < nums[r]) {
                max_q.pop_back();
            }
            // 维护单调递增队列 min_q 以获取窗口最小值
            while (!min_q.empty() && nums[min_q.back()] > nums[r]) {
                min_q.pop_back();
            }
            max_q.push_back(r);
            min_q.push_back(r);

            // 极差超限时左边界右移一步（保持窗口长度非递减）并清理过期队首
            if (nums[max_q.front()] - nums[min_q.front()] > limit) {
                ++l;
                if (max_q.front() < l) {
                    max_q.pop_front();
                }
                if (min_q.front() < l) {
                    min_q.pop_front();
                }
            }
        }
        // 窗口只扩不缩，最终 n - l 即为历史最大合法窗口长度
        return n - l;
    }
};
