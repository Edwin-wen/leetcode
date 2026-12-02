// clang-format off
// ============================================================================
// 1687. 从仓库到码头运输箱子 - 方法二：动态规划 + 单调队列优化
//
// 【算法思路】
// 将状态转移方程 f[i] = min(f[j] - cs[j]) + cs[i-1] + 2 中仅与 j 有关的项分离为 g(j) = f[j] - cs[j]。
// 用单调递增双端队列维护合法窗口（满足件数 i - j <= maxBoxes 且重量 ws[i] - ws[j] <= maxWeight）内的候选下标 j。
// 每次先弹出队首过期下标，取队首即为最优决策点完成 O(1) 转移，再维护队尾 g(j) 单调递增并入队 i。
//
// 【图示推演】
// 以 boxes = [[1,1],[2,1],[1,1]], maxBoxes = 3, maxWeight = 3 为例：
//   初始 q=[0], f[0]-cs[0]=0
//   i=1: 队首 0 -> f[1]=0+0+2=2, g(1)=2-1=1 -> q=[0,1]
//   i=2: 队首 0 -> f[2]=1+0+2=3, g(2)=3-2=1 -> 弹出 1 入队 2, q=[0,2]
//   i=3: 队首 0 -> f[3]=2+0+2=4，返回 4
//
// 【复杂度分析】
// 时间复杂度：O(n)，每个下标至多入队出队各一次。
// 空间复杂度：O(n)，前缀和数组、DP 数组与单调队列空间。
// ============================================================================
// clang-format on

class Solution {
public:
    int boxDelivering(vector<vector<int>>& boxes, int portsCount, int maxBoxes, int maxWeight) {
        int n = boxes.size();
        long ws[n + 1];
        int f[n + 1];
        int cs[n];
        ws[0] = cs[0] = f[0] = 0;
        for (int i = 0; i < n; ++i) {
            int p = boxes[i][0], w = boxes[i][1];
            ws[i + 1] = ws[i] + w;
            if (i < n - 1) cs[i + 1] = cs[i] + (p != boxes[i + 1][0]);
        }
        deque<int> q{{0}};
        for (int i = 1; i <= n; ++i) {
            // 弹出队首超出件数上限或载重上限的过期决策点
            while (!q.empty() && (i - q.front() > maxBoxes || ws[i] - ws[q.front()] > maxWeight)) q.pop_front();
            // 队首即为 f[j]-cs[j] 最小的最优决策点，O(1) 计算 f[i]
            if (!q.empty()) f[i] = cs[i - 1] + f[q.front()] - cs[q.front()] + 2;
            if (i < n) {
                // 维护队列按 f[j]-cs[j] 单调递增后将当前下标 i 入队
                while (!q.empty() && f[q.back()] - cs[q.back()] >= f[i] - cs[i]) q.pop_back();
                q.push_back(i);
            }
        }
        return f[n];
    }
};
