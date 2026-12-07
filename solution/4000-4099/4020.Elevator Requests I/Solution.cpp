// clang-format off
// ============================================================================
// 4020. 电梯请求 I - 方法一：模拟
// 【算法思路】
// 电梯初始位于 0 层且必须严格按 requests 顺序移动，每秒移动 1 层。
// 首段从 0 层到 requests[0] 耗时为 requests[0]，此后相邻请求之间的耗时为 |requests[i] - requests[i-1]|，线性累加即可。
// 【图示推演】
// requests = [2, 1, 4, 3]
// 0 -> 2: |2 - 0| = 2
// 2 -> 1: |1 - 2| = 1
// 1 -> 4: |4 - 1| = 3
// 4 -> 3: |3 - 4| = 1 -> 总时间 = 2 + 1 + 3 + 1 = 7
// 【复杂度分析】
// 时间复杂度 O(m)，空间复杂度 O(1)，m 为请求数量。
// ============================================================================
// clang-format on

class Solution {
public:
    int elevatorRequests(int n, vector<int>& requests) {
        // 从 0 层移动到首个请求楼层的耗时
        int ans = requests[0];
        for (int i = 1; i < requests.size(); ++i) {
            // 累加相邻两次请求之间的楼层距离
            ans += abs(requests[i - 1] - requests[i]);
        }
        return ans;
    }
};