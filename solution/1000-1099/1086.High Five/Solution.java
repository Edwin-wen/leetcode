// clang-format off
// ============================================================================
// 1086. 前五科的均分 - 方法一：按学号分组 + 排序取前五
// 【算法思路】
// 先将所有成绩按学生 ID 分组收集到对应列表中。
// 由于要求结果按学生 ID 升序排列，从小到大枚举学号，对每位存在成绩的学生将其分数排序后取最高的 5 科求整数平均值。
// 【图示推演】
// 以学生 1 的成绩 [91, 92, 60, 65, 87, 100] 为例：
//   按学号分组 -> d[1] = [91, 92, 60, 65, 87, 100]
//   降序排序 -> [100, 92, 91, 87, 65, 60]
//   取前 5 科求整除均值 -> (100+92+91+87+65) / 5 = 435 / 5 = 87
// 【复杂度分析】
// 时间复杂度：O(n log n)，n 为成绩总条数，分组后对各学生成绩排序；空间复杂度：O(n)。
//
// 【语言实现说明】
// 本实现为每位学生维护一个容量为 5 的小根堆（PriorityQueue），动态保留最高的 5 科成绩，避免全量排序。
// ============================================================================
// clang-format on

class Solution {
    public int[][] highFive(int[][] items) {
        int size = 0;
        PriorityQueue[] s = new PriorityQueue[101];
        int n = 5;
        for (int[] item : items) {
            int i = item[0], score = item[1];
            if (s[i] == null) {
                ++size;
                // 为首次出现的学生初始化小根堆以维护前 5 高分
                s[i] = new PriorityQueue<>(n);
            }
            s[i].offer(score);
            // 堆大小超过 5 时弹出当前最小分，始终保留最高 5 科
            if (s[i].size() > n) {
                s[i].poll();
            }
        }
        int[][] res = new int[size][2];
        int j = 0;
        for (int i = 0; i < 101; ++i) {
            if (s[i] == null) {
                continue;
            }
            // 累加堆中 5 科成绩并整除 5 得到该学生均分
            int avg = sum(s[i]) / n;
            res[j][0] = i;
            res[j++][1] = avg;
        }
        return res;
    }

    private int sum(PriorityQueue<Integer> q) {
        int s = 0;
        while (!q.isEmpty()) {
            s += q.poll();
        }
        return s;
    }
}