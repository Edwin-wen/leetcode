// ============================================================================
// 207. 课程表 - 方法一：拓扑排序（Kahn 算法 / BFS）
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
