// ============================================================================
// 1792. 最大平均通过率 - 方法一：优先队列（增量大根堆）
//
// 【题目描述】
// 一所学校里有一些班级，每个班级里有一些学生，现在每个班都会进行一场期末考试。给你一个二维数组 classes ，其中 classes[i] = [pass_i, total_i] ，表示你提前知道了第 i 个班级总共有 total_i 个学生，其中只有 pass_i 个学生可以通过考试。
//
// 给你一个整数 extraStudents ，表示额外有 extraStudents 个聪明的学生，他们 一定 能通过任何班级的期末考。你需要给这 extraStudents 个学生每人都安排一个班级，使得 所有 班级的 平均 通过率 最大 。
//
// 一个班级的 通过率 等于这个班级通过考试的学生人数除以这个班级的总人数。平均通过率 是所有班级的通过率之和除以班级数目。
//
// 请你返回在安排这 extraStudents 个学生去对应班级后的 最大 平均通过率。与标准答案误差范围在 10^-5 以内的结果都会视为正确结果。
//
// 示例 1：
//
// 输入：classes = [[1,2],[3,5],[2,2]], extraStudents = 2
// 输出：0.78333
// 解释：你可以将额外的两个学生都安排到第一个班级，平均通过率为 (3/4 + 3/5 + 2/2) / 3 = 0.78333 。
//
// 示例 2：
//
// 输入：classes = [[2,4],[3,9],[4,5],[2,10]], extraStudents = 4
// 输出：0.53485
//
// 提示：
//
// - 1
//
// - classes[i].length == 2
//
// - 1
//
// - 1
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

use std::cmp::Ordering;
use std::collections::BinaryHeap;

impl Solution {
    pub fn max_average_ratio(classes: Vec<Vec<i32>>, extra_students: i32) -> f64 {
        struct Node {
            gain: f64,
            a: i32,
            b: i32,
        }

        impl PartialEq for Node {
            fn eq(&self, other: &Self) -> bool {
                self.gain == other.gain
            }
        }
        impl Eq for Node {}

        impl PartialOrd for Node {
            fn partial_cmp(&self, other: &Self) -> Option<Ordering> {
                self.gain.partial_cmp(&other.gain)
            }
        }
        impl Ord for Node {
            fn cmp(&self, other: &Self) -> Ordering {
                self.partial_cmp(other).unwrap()
            }
        }

        fn calc_gain(a: i32, b: i32) -> f64 {
            // 计算给 (a, b) 班级增加一名必过学生后的通过率增量
            (a + 1) as f64 / (b + 1) as f64 - a as f64 / b as f64
        }

        let n = classes.len() as f64;
        let mut pq = BinaryHeap::new();

        for c in classes {
            let a = c[0];
            let b = c[1];
            pq.push(Node {
                gain: calc_gain(a, b),
                a,
                b,
            });
        }

        let mut extra = extra_students;
        while extra > 0 {
            // 贪心从大根堆取出增量最大的班级并分配一名学生
            if let Some(mut node) = pq.pop() {
                node.a += 1;
                node.b += 1;
                node.gain = calc_gain(node.a, node.b);
                pq.push(node);
            }
            extra -= 1;
        }

        let mut sum = 0.0;
        while let Some(node) = pq.pop() {
            // 汇总所有班级最终通过率并求均值
            sum += node.a as f64 / node.b as f64;
        }

        sum / n
    }
}
