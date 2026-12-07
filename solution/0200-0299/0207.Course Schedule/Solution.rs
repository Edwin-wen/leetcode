// ============================================================================
// 207. 课程表 - 方法一：拓扑排序（Kahn 算法 / BFS）
//
// 【题目描述】
// 你这个学期必须选修 numCourses 门课程，记为 0 到 numCourses - 1 。
//
// 在选修某些课程之前需要一些先修课程。 先修课程按数组 prerequisites 给出，其中 prerequisites[i] = [a_i, b_i] ，表示如果要学习课程 a_i 则 必须 先学习课程 b_i_ 。
//
// - 例如，先修课程对 [0, 1] 表示：想要学习课程 0 ，你需要先完成课程 1 。
//
// 请你判断是否可能完成所有课程的学习？如果可以，返回 true ；否则，返回 false 。
//
// 示例 1：
//
// 输入：numCourses = 2, prerequisites = [[1,0]]
// 输出：true
// 解释：总共有 2 门课程。学习课程 1 之前，你需要完成课程 0 。这是可能的。
//
// 示例 2：
//
// 输入：numCourses = 2, prerequisites = [[1,0],[0,1]]
// 输出：false
// 解释：总共有 2 门课程。学习课程 1 之前，你需要先完成课程 0 ；并且学习课程 0 之前，你还应先完成课程 1 。这是不可能的。
//
// 提示：
//
// - 1 <= numCourses <= 2000
//
// - 0 <= prerequisites.length <= 5000
//
// - prerequisites[i].length == 2
//
// - 0 <= a_i, b_i < numCourses
//
// - prerequisites[i] 中的所有课程对 互不相同
//
// 【算法思路】
// 将每门课程视作有向图顶点，先修关系 [a, b] 表示有向边 b -> a（学完 b 才能学 a），并统计每个顶点的入度 indeg[a]。
// 能否修完所有课程等价于有向图是否为有向无环图（DAG）：初始将所有入度为 0 的课程（无先修要求）加入队列。
// 不断出队课程 i，将其后继课程 j 的入度减 1，若某课程入度降为 0 则入队；最终若所有 numCourses 门课都曾出队（即图无环），返回 true。
//
// 【图示推演】
// 例：numCourses = 3, prerequisites = [[1,0], [2,1]]
//   有向图：0 -> 1 -> 2，入度：indeg = [0, 1, 1]
//   初始入队：q = [0]
//   弹出 0 (剩余 2)：1 入度减为 0 -> q = [1]
//   弹出 1 (剩余 1)：2 入度减为 0 -> q = [2]
//   弹出 2 (剩余 0)：队列空，剩余未学课程数为 0，返回 true
//
// 【复杂度分析】
// 时间复杂度：O(n + m)，其中 n 为课程数，m 为先修关系数，每个点与每条边各访问一次。
// 空间复杂度：O(n + m)，邻接表与入度数组及队列占用空间。
// ============================================================================

use std::collections::VecDeque;

impl Solution {
    pub fn can_finish(mut num_courses: i32, prerequisites: Vec<Vec<i32>>) -> bool {
        let mut g: Vec<Vec<i32>> = vec![vec![]; num_courses as usize];
        let mut indeg: Vec<i32> = vec![0; num_courses as usize];

        for p in prerequisites {
            let a = p[0] as usize;
            let b = p[1] as usize;
            // 记录先修边 b -> a 并统计 a 的入度
            g[b].push(a as i32);
            indeg[a] += 1;
        }

        let mut q: VecDeque<usize> = VecDeque::new();
        for i in 0..num_courses {
            // 将入度为 0 的起点课程全部压入双端队列
            if indeg[i as usize] == 0 {
                q.push_back(i as usize);
            }
        }

        while let Some(i) = q.pop_front() {
            // 每出队一门课则剩余待修课程减 1
            num_courses -= 1;
            for &j in &g[i] {
                let j = j as usize;
                // 消除后继课程的一项前置依赖，入度归零即入队
                indeg[j] -= 1;
                if indeg[j] == 0 {
                    q.push_back(j);
                }
            }
        }

        num_courses == 0
    }
}
