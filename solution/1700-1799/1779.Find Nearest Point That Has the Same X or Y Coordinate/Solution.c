// clang-format off
// ============================================================================
// 1779. 找到最近的有相同 X 或 Y 坐标的点 - 方法一：直接遍历
//
// 【算法思路】
// 顺序遍历数组 points，判断点 (a, b) 是否满足有效条件 a == x 或 b == y。
// 对每个有效点计算其与 (x, y) 的曼哈顿距离 d = |a - x| + |b - y|。
// 仅当 d 严格小于当前最小距离 mi 时更新 mi 与下标 ans，从而自动保证相同最小距离时返回下标最小者。
//
// 【图示推演】
// 以 x=3, y=4, points = [[1,2],[3,1],[2,4],[2,3],[4,4]] 为例：
//   i=0 [1,2]: 无效
//   i=1 [3,1]: 有效，d = |3-3|+|1-4| = 3 -> mi=3, ans=1
//   i=2 [2,4]: 有效，d = |2-3|+|4-4| = 1 < 3 -> mi=1, ans=2
//   i=4 [4,4]: 有效，d = 1 不严格小于 1 -> 保持 ans=2
//
// 【复杂度分析】
// 时间复杂度：O(n)，仅需遍历 points 一次。
// 空间复杂度：O(1)，仅使用常数级变量。
// ============================================================================
// clang-format on

int nearestValidPoint(int x, int y, int** points, int pointsSize, int* pointsColSize) {
    int ans = -1;
    int min = INT_MAX;
    for (int i = 0; i < pointsSize; i++) {
        int* point = points[i];
        // 过滤既不同 x 也不同 y 的无效点
        if (point[0] != x && point[1] != y) {
            continue;
        }
        // 计算有效点到 (x, y) 的曼哈顿距离
        int d = abs(x - point[0]) + abs(y - point[1]);
        // 严格小于时更新最小距离与下标，保证同距离取最小下标
        if (d < min) {
            min = d;
            ans = i;
        }
    }
    return ans;
}