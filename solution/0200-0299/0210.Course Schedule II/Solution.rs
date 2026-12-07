// ============================================================================
// 210. 课程表 II - 方法一：拓扑排序（Kahn 算法 / BFS）
//
// 【题目描述】
// 现在你总共有 numCourses 门课需要选，记为 0 到 numCourses - 1。给你一个数组 prerequisites ，其中 prerequisites[i] = [a_i, b_i] ，表示在选修课程 a_i 前 必须 先选修 b_i 。
//
// - 例如，想要学习课程 0 ，你需要先完成课程 1 ，我们用一个匹配来表示：[0,1] 。
//
// 返回你为了学完所有课程所安排的学习顺序。可能会有多个正确的顺序，你只要返回 任意一种 就可以了。如果不可能完成所有课程，返回 一个空数组 。
//
// 示例 1：
//
// 输入：numCourses = 2, prerequisites = [[1,0]]
// 输出：[0,1]
// 解释：总共有 2 门课程。要学习课程 1，你需要先完成课程 0。因此，正确的课程顺序为 [0,1] 。
//
// 示例 2：
//
// 输入：numCourses = 4, prerequisites = [[1,0],[2,0],[3,1],[3,2]]
// 输出：[0,2,1,3]
// 解释：总共有 4 门课程。要学习课程 3，你应该先完成课程 1 和课程 2。并且课程 1 和课程 2 都应该排在课程 0 之后。
// 因此，一个正确的课程顺序是 [0,1,2,3] 。另一个正确的排序是 [0,2,1,3] 。
//
// 示例 3：
//
// 输入：numCourses = 1, prerequisites = []
// 输出：[0]
//
// 提示：
//
// - 1 <= numCourses <= 2000
//
// - 0 <= prerequisites.length <= numCourses * (numCourses - 1)
//
// - prerequisites[i].length == 2
//
// - 0 <= a_i, b_i < numCourses
//
// - a_i != b_i
//
// - 所有[a_i, b_i] 互不相同
//
// 【算法思路】
// 将先修关系 [a, b] 建为有向边 b -> a，并记录每门课程的入度 indeg[a]（前置依赖数）。
// 将所有入度为 0 的课程放入队列，它们没有任何先修要求，可直接修读并作为拓扑序起点。
// 不断出队课程 i 并记录到结果序列 ans 中，同时将 i 的后继课程入度减 1；若后继课程入度归零则入队。最终若收集满 numCourses 门课则返回 ans，否则存在环返回空数组。
//
// 【图示推演】
// 例：numCourses = 4, prerequisites = [[1,0],[2,0],[3,1],[3,2]]
//   邻接边：0 -> {1, 2}, 1 -> {3}, 2 -> {3}；入度：[0, 1, 1, 2]
//   初始队列：[0]
//   出队 0 -> ans=[0], 1 和 2 入度减为 0 入队 -> q=[1, 2]
//   出队 1 -> ans=[0,1], 3 入度减为 1
//   出队 2 -> ans=[0,1,2], 3 入度减为 0 入队 -> q=[3]
//   出队 3 -> ans=[0,1,2,3]，长度等于 4，返回 [0, 1, 2, 3]
//
// 【复杂度分析】
// 时间复杂度：O(n + m)，其中 n 为课程数，m 为先修关系数。
// 空间复杂度：O(n + m)，邻接表、入度数组和队列所需空间。
// ============================================================================

impl Solution {
    pub fn find_order(num_courses: i32, prerequisites: Vec<Vec<i32>>) -> Vec<i32> {
        let n = num_courses as usize;
        let mut adjacency = vec![vec![]; n];
        let mut entry = vec![0; n];
        // init
        for iter in prerequisites.iter() {
            let (a, b) = (iter[0], iter[1]);
            // 添加有向边 b -> a 并递增目标节点入度
            adjacency[b as usize].push(a);
            entry[a as usize] += 1;
        }
        // construct deque & reslut
        let mut deque = std::collections::VecDeque::new();
        for index in 0..n {
            // 将入度为 0 的初始节点加入双端队列
            if entry[index] == 0 {
                deque.push_back(index);
            }
        }
        let mut result = vec![];
        // bfs
        while !deque.is_empty() {
            let head = deque.pop_front().unwrap();
            // 把出队课程记录进最终拓扑排序序列
            result.push(head as i32);
            // update degree of entry
            for &out_entry in adjacency[head].iter() {
                // 减少后继课程入度，降为 0 时压入队列
                entry[out_entry as usize] -= 1;
                if entry[out_entry as usize] == 0 {
                    deque.push_back(out_entry as usize);
                }
            }
        }
        if result.len() == n {
            result
        } else {
            vec![]
        }
    }
}
