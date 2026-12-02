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
    public double maxAverageRatio(int[][] classes, int extraStudents) {
        // 构建按「加入一名学生后的通过率增量」降序排列的大根堆
        PriorityQueue<double[]> pq = new PriorityQueue<>((a, b) -> {
            double x = (a[0] + 1) / (a[1] + 1) - a[0] / a[1];
            double y = (b[0] + 1) / (b[1] + 1) - b[0] / b[1];
            return Double.compare(y, x);
        });
        for (var e : classes) {
            pq.offer(new double[] {e[0], e[1]});
        }
        while (extraStudents-- > 0) {
            // 贪心为增量最大的班级分配一名额外学生并重新入堆
            var e = pq.poll();
            double a = e[0] + 1, b = e[1] + 1;
            pq.offer(new double[] {a, b});
        }
        double ans = 0;
        while (!pq.isEmpty()) {
            var e = pq.poll();
            // 累加所有班级的最终通过率并求平均
            ans += e[0] / e[1];
        }
        return ans / classes.length;
    }
}