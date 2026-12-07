// clang-format off
// ============================================================================
// 3835. 开销小于等于 K 的子数组数目 - 方法一：双端队列 + 枚举 + 双指针
//
// 【算法思路】
// 子数组开销 cost = (max - min) * len，当子数组向右扩展或向左扩展时，极差 (max - min) 与长度 len 均单调不减，因此若 [l, r] 合法，则其任意子数组均合法。
// 使用滑动窗口（枚举右端点 r，维护最小合法左端点 l）配合两个单调双端队列：q1 单调递减维护窗口最大值下标，q2 单调递增维护窗口最小值下标。当窗口开销 > k 时不断右移 l 并弹出队首过期下标；随后以 r 结尾的合法子数组共有 r - l + 1 个，累加至答案。
//
// 【图示推演】
// 以 nums = [1, 3, 2], k = 4 为例：
//   r=0(x=1): 窗口[0,0], cost=0<=4 -> ans += 1 (ans=1)
//   r=1(x=3): 窗口[0,1], cost=(3-1)*2=4<=4 -> ans += 2 (ans=3)
//   r=2(x=2): 窗口[0,2], cost=(3-1)*3=6>4 -> 左移 l=1, 窗口[1,2], cost=(3-2)*2=2<=4 -> ans += 2 (ans=5)。
//
// 【复杂度分析】
// - 时间复杂度：O(n)，每个下标至多入队、出队各一次。
// - 空间复杂度：O(n)，两个单调队列最多各存储 n 个下标。
// ============================================================================
// clang-format on

class Solution {
public:
    long long countSubarrays(vector<int>& nums, long long k) {
        long long ans = 0;
        deque<int> q1, q2;
        int l = 0;

        for (int r = 0; r < nums.size(); r++) {
            int x = nums[r];

            // 维护单调递减队列 q1，队首即为当前窗口最大值下标
            while (!q1.empty() && nums[q1.back()] <= x) {
                q1.pop_back();
            }
            while (!q2.empty() && nums[q2.back()] >= x) {
                q2.pop_back();
            }
            q1.push_back(r);
            q2.push_back(r);

            // 当前窗口开销超过 k 时右移左端点 l，并同步淘汰过期队首
            while (l < r && (long long) (nums[q1.front()] - nums[q2.front()]) * (r - l + 1) > k) {
                l++;
                if (q1.front() < l) {
                    q1.pop_front();
                }
                if (q2.front() < l) {
                    q2.pop_front();
                }
            }

            // 以 r 结尾且左端点在 [l, r] 内的所有子数组均合法，共 r - l + 1 个
            ans += r - l + 1;
        }
        return ans;
    }
};
