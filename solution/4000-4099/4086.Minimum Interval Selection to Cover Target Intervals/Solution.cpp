// clang-format off
// ============================================================================
// 4086. 覆盖目标区间的最少区间 - 方法一：排序 + 贪心
// 【算法思路】
// 将可用区间与目标区间均按左端点升序排序，维护当前已覆盖到的最右端点 cur 和可用区间扫描指针 i。
// 依次处理目标区间 [l, r]：只要 cur < r，当前下一个必须被覆盖的点为 uncover = max(l, cur)；在所有左端点 <= uncover 的可用区间中贪心选取右端点最大者 nxt 推进 cur，若 nxt < uncover 或 nxt == cur 则无法覆盖返回 -1。
// 【图示推演】
// available = [[1,4],[1,7],[3,9],[5,10],[10,15]], target = [[1,3],[2,5],[7,8],[10,13]...]
// 目标 [1,3]: uncover=1 -> 左端<=1 的最大右端 nxt=7, cur=7, ans=1 (同时覆盖 [2,5])
// 目标 [7,8]: uncover=7 -> 左端<=7 的最大右端 nxt=10, cur=10, ans=2
// 目标 [10,15]: uncover=10 -> 左端<=10 的最大右端 nxt=15, cur=15, ans=3
// 【复杂度分析】
// 时间复杂度：O(n log n + m log m)，排序后双指针线性扫描，n、m 分别为两类区间数量。
// 空间复杂度：O(log n + log m)，为排序所需的栈空间。
// ============================================================================
// clang-format on

class Solution {
public:
    int minSelection(vector<vector<int>>& availableIntervals, vector<vector<int>>& targetIntervals) {
        // 将可用区间和目标区间按左端点升序排序
        sort(availableIntervals.begin(), availableIntervals.end(), [](auto& a, auto& b) { return a[0] < b[0]; });
        sort(targetIntervals.begin(), targetIntervals.end(), [](auto& a, auto& b) { return a[0] < b[0]; });
        int ans = 0, cur = 0, i = 0;
        for (auto& t : targetIntervals) {
            int l = t[0], r = t[1];
            while (cur < r) {
                // 确定当前目标区间内下一个必须被覆盖的最左实数点
                int uncover = max(l, cur);
                int nxt = cur;
                // 在所有能覆盖 uncover 的可用区间中贪心寻找最远右端点
                while (i < (int) availableIntervals.size() && availableIntervals[i][0] <= uncover) {
                    nxt = max(nxt, availableIntervals[i][1]);
                    i++;
                }
                if (nxt < uncover || nxt == cur) {
                    return -1;
                }
                cur = nxt;
                ans++;
            }
        }
        return ans;
    }
};