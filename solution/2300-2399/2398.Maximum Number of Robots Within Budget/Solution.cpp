// clang-format off
// ============================================================================
// 2398. 预算内的最多机器人数目 - 方法一：双指针 + 单调队列
// 【算法思路】
// 连续子数组 [l, r] 的总开销为 max(chargeTimes[l..r]) + (r - l + 1) * sum(runningCosts[l..r])，该开销随区间扩张单调不减，因此可用滑动窗口维护最长合法区间。
// 右指针 r 向右扩张时，累加运行开销 s，并用单调递减双端队列 q 维护窗口内 chargeTimes 的最大值下标；若总开销超过 budget，则不断弹出过期队头并右移左指针 l，每步更新最大窗口长度。
// 【图示推演】
// 以 chargeTimes = [3, 6, 1, 3, 4], runningCosts = [2, 1, 3, 4, 5], budget = 25 为例：
//   r=0: 窗口[0,0], max=3, s=2, 开销=3+1*2=5 <= 25   -> ans=1
//   r=1: 窗口[0,1], max=6, s=3, 开销=6+2*3=12 <= 25  -> ans=2
//   r=2: 窗口[0,2], max=6, s=6, 开销=6+3*6=24 <= 25  -> ans=3
//   r=3: 窗口[0,3], max=6, s=10, 开销=46 > 25 -> 收缩 l 至 2，窗口[2,3] 开销=3+2*7=17 <= 25
//   r=4: 窗口[2,4], 开销超预算 -> 收缩至 [3,4]，最终 ans = 3
// 【复杂度分析】
// 时间复杂度：O(n)，每个下标至多入队和出队各一次，左右指针均单调右移。
// 空间复杂度：O(n)，单调队列最多存储 n 个下标。
// ============================================================================
// clang-format on

class Solution {
public:
    int maximumRobots(vector<int>& chargeTimes, vector<int>& runningCosts, long long budget) {
        deque<int> q;
        long long s = 0;
        int ans = 0;
        int n = chargeTimes.size();
        for (int l = 0, r = 0; r < n; ++r) {
            s += runningCosts[r];
            // 维护单调递减队列，弹出队尾小于等于当前充电时间的下标
            while (q.size() && chargeTimes[q.back()] <= chargeTimes[r]) {
                q.pop_back();
            }
            q.push_back(r);
            // 当前窗口总开销超过预算时，收缩左边界并同步移除过期队头
            while (q.size() && (r - l + 1) * s + chargeTimes[q.front()] > budget) {
                if (q.front() == l) {
                    q.pop_front();
                }
                s -= runningCosts[l++];
            }
            // 更新预算内的最大连续机器人数量
            ans = max(ans, r - l + 1);
        }
        return ans;
    }
};
