// clang-format off
// ============================================================================
// 1792. 最大平均通过率 - 方法一：优先队列（增量大根堆）
//
// 【算法思路】
// 班级总数固定，最大化平均通过率等价于最大化所有班级的通过率之和。
// 向当前为 (a, b) 的班级增加 1 名必过学生，通过率增量为 delta(a, b) = (a + 1) / (b + 1) - a / b，且该增量随学生数增加严格递减（凸性）。
// 因此用大根堆维护各班级的「下一次加入学生的通过率增量」，循环 extraStudents 次，每次弹出增量最大的班级将 a、b 各加 1 后重新入堆，最后求平均通过率。
//
// 【图示推演】
// 以 classes = [[1,2], [3,5], [2,2]], extraStudents = 2 为例：
//   初始增量：(1,2)->0.167, (3,5)->0.067, (2,2)->0.0
//   第 1 名学生分给 (1,2) -> 变为 (2,3)，新增量 3/4 - 2/3 = 0.083 仍最大
//   第 2 名学生分给 (2,3) -> 变为 (3,4)
//   最终平均通过率 = (3/4 + 3/5 + 2/2) / 3 = 0.78333
//
// 【复杂度分析】
// 时间复杂度：O((n + extraStudents) log n)，其中 n 为班级数。
// 空间复杂度：O(n)，优先队列存储 n 个班级状态。
// ============================================================================
// clang-format on

class Solution {
public:
    double maxAverageRatio(vector<vector<int>>& classes, int extraStudents) {
        priority_queue<tuple<double, int, int>> pq;
        for (auto& e : classes) {
            int a = e[0], b = e[1];
            // 计算给该班级增加一名必过学生带来的通过率增量并入大根堆
            double x = (double) (a + 1) / (b + 1) - (double) a / b;
            pq.push({x, a, b});
        }
        while (extraStudents--) {
            // 贪心取出当前增量最大的班级，分配一名学生后更新增量重新入堆
            auto [_, a, b] = pq.top();
            pq.pop();
            a++;
            b++;
            double x = (double) (a + 1) / (b + 1) - (double) a / b;
            pq.push({x, a, b});
        }
        double ans = 0;
        while (pq.size()) {
            auto [_, a, b] = pq.top();
            pq.pop();
            ans += (double) a / b;
        // 累加最终所有班级的通过率并求平均值
        }
        return ans / classes.size();
    }
};