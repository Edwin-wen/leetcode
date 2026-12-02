// clang-format off
// ============================================================================
// 2593. 标记所有元素后数组的分数 - 方法一：优先队列（小根堆）
//
// 【算法思路】
// 1. 将所有元素以二元组 (nums[i], i) 放入小根堆，按值升序、值相等按下标升序弹出，并用布尔数组 vis 记录元素是否已被标记。
// 2. 每次弹出堆顶最小未标记元素 (x, i)，将 x 累加到总分 ans，同时标记位置 i 及其左右相邻位置 i-1、i+1。
// 3. 随后惰性清理堆顶：若堆顶元素已被标记则不断弹出，直到堆顶未标记或堆为空。
//
// 【图示推演】
// 示例: nums = [2, 1, 3, 4, 5, 2]
// 小根堆按 (值, 下标) 排序: (1,1), (2,0), (2,5), (3,2), (4,3), (5,4)
// 弹出 (1,1): ans=1，标记 0,1,2；清理已标记的 (2,0)
// 弹出 (2,5): ans=3，标记 4,5；清理已标记的 (3,2)
// 弹出 (4,3): ans=7，标记 2,3,4；清理 (5,4) 结束，返回 7
//
// 【复杂度分析】
// 时间复杂度：O(n log n)，空间复杂度：O(n)。
// ============================================================================
// clang-format on

class Solution {
public:
    long long findScore(vector<int>& nums) {
        int n = nums.size();
        vector<bool> vis(n);
        using pii = pair<int, int>;
        // 建立按 (值, 下标) 排序的小根堆
        priority_queue<pii, vector<pii>, greater<pii>> q;
        for (int i = 0; i < n; ++i) {
            q.emplace(nums[i], i);
        }
        long long ans = 0;
        while (!q.empty()) {
            auto [x, i] = q.top();
            q.pop();
            // 累加当前最小未标记元素并标记自身与相邻位置
            ans += x;
            vis[i] = true;
            if (i + 1 < n) {
                vis[i + 1] = true;
            }
            if (i - 1 >= 0) {
                vis[i - 1] = true;
            }
            // 惰性弹出堆顶已被标记的元素
            while (!q.empty() && vis[q.top().second]) {
                q.pop();
            }
        }
        return ans;
    }
};