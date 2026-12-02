// clang-format off
// ============================================================================
// 1438. 绝对差不超过限制的最长连续子数组 - 方法二：二分查找 + 单调队列
// 【算法思路】
// 合法子数组长度具有单调性：若存在长度为 k 的合法子数组，则必存在更短的合法子数组，因此可二分答案长度 k。
// 判定函数 check(k) 使用两个单调双端队列分别维护定长 k 滑动窗口的最大值与最小值下标，检查是否存在某窗口满足 max - min <= limit。
// 【图示推演】
// nums = [10, 1, 2, 4, 7, 2], limit = 5, 二分区间 [1, 6]
// mid = 4: 检查长 4 窗口 -> [2, 4, 7, 2] 极差 7 - 2 = 5 <= 5 -> check(4) = true, l = 4
// mid = 5: 检查长 5 窗口 -> [10,1,2,4,7](9), [1,2,4,7,2](6) 均 > 5 -> check(5) = false, r = 4
// 最终返回 l = 4
// 【复杂度分析】
// 时间复杂度 O(n log n)，空间复杂度 O(n)，其中 n 为数组长度。
// ============================================================================
// clang-format on

class Solution {
public:
    int longestSubarray(vector<int>& nums, int limit) {
        auto check = [&](int k) {
            deque<int> min_q;
            deque<int> max_q;
            for (int i = 0; i < nums.size(); ++i) {
                // 弹出已滑出长度为 k 窗口的最小值队列队首
                if (!min_q.empty() && i - min_q.front() + 1 > k) {
                    min_q.pop_front();
                }
                if (!max_q.empty() && i - max_q.front() + 1 > k) {
                    max_q.pop_front();
                }
                // 维护单调递增队列 min_q 与单调递减队列 max_q
                while (!min_q.empty() && nums[min_q.back()] >= nums[i]) {
                    min_q.pop_back();
                }
                while (!max_q.empty() && nums[max_q.back()] <= nums[i]) {
                    max_q.pop_back();
                }
                min_q.push_back(i);
                max_q.push_back(i);
                // 窗口满 k 个元素且极差不超过 limit，说明长度 k 可行
                if (i >= k - 1 && nums[max_q.front()] - nums[min_q.front()] <= limit) {
                    return true;
                }
            }
            return false;
        };
        int l = 1, r = nums.size();
        while (l < r) {
            // 上取整二分查找最大可行窗口长度
            int mid = (l + r + 1) >> 1;
            if (check(mid)) {
                l = mid;
            } else {
                r = mid - 1;
            }
        }
        return l;
    }
};