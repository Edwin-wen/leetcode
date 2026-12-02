// clang-format off
// ============================================================================
// 1642. 可以到达的最远建筑 - 方法一：贪心 + 优先队列（小根堆）
// 【算法思路】
// 从建筑 i 移动到 i + 1 时，只有上坡（d = heights[i+1] - heights[i] > 0）才消耗资源。梯子可以跨越任意高度差，因此贪心策略是将梯子留给最大的若干次爬升，较小的爬升用砖块填补。
// 使用小根堆维护当前已决定使用梯子跨越的高度差：每遇到上坡就将高度差 d 入堆；当堆大小超过 ladders 时，弹出堆顶最小的高度差改用砖块抵扣。
// 若剩余砖块 bricks < 0，说明无法到达 i + 1，直接返回当前下标 i；若顺利遍历结束，返回 n - 1。
// 【图示推演】
// heights = [4, 2, 7, 6, 9, 14, 12], bricks = 5, ladders = 1
// i=0->1: 4>=2 免费
// i=1->2: d=5 入堆 [5] (len<=1)
// i=3->4: d=3 入堆 [3,5] (len>1) -> 弹出 3 用砖, bricks=5-3=2, 堆=[5]
// i=4->5: d=5 入堆 [5,5] (len>1) -> 弹出 5 用砖, bricks=2-5=-3 < 0 -> 返回 i=4
// 【复杂度分析】
// 时间复杂度：O(n log L)，其中 n 为建筑数，L = min(n, ladders) 为堆的最大容量。
// 空间复杂度：O(L)，用于维护小根堆。
// ============================================================================
// clang-format on

class Solution {
public:
    int furthestBuilding(vector<int>& heights, int bricks, int ladders) {
        // 小根堆保存当前用梯子跨越的爬升高度差
        priority_queue<int, vector<int>, greater<int>> q;
        int n = heights.size();
        for (int i = 0; i < n - 1; ++i) {
            int a = heights[i], b = heights[i + 1];
            int d = b - a;
            if (d > 0) {
                q.push(d);
                // 梯子数量不足时，将最小爬升改为消耗砖块
                if (q.size() > ladders) {
                    bricks -= q.top();
                    q.pop();
                    // 砖块耗尽，无法继续前进到下一栋建筑
                    if (bricks < 0) {
                        return i;
                    }
                }
            }
        }
        return n - 1;
    }
};