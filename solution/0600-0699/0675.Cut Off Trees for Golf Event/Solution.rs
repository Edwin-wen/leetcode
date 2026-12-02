// ============================================================================
// 675. 为高尔夫比赛砍树 - 方法一：排序 + A* 最短路搜索
//
// 【算法思路】
// 题目要求从 (0, 0) 出发，必须严格按照树高从低到高的顺序砍完所有高度 > 1 的树，且每棵树高度互不相同。因此可以先把所有树收集起来按高度升序排列，总最少步数就等于依次从起点走到第 1 棵树、第 1 棵树走到第 2 棵树……直到最后一棵树的最短路径长度之和；若任意两棵树之间不可达，直接返回 -1。
// 求网格上两点 (start -> end) 的最短步数时，采用 A* 启发式搜索加速：用小根堆代替普通队列，堆中存储优先级 prio = 已走步数 dist + 启发函数 f(state, end)，其中 f 为当前格到目标格的曼哈顿距离 |r1 - r2| + |c1 - c2|。
// 由于曼哈顿距离永远不超过网格上的真实最短步数（满足可采纳性），当目标点 end 首次从堆顶弹出时，即可保证此时 dist[end] 为最短步数。
//
// 【图示推演】
// 示例：forest = [[1, 2, 3], [0, 0, 4], [7, 6, 5]]
// 按树高排序目标点：(0,1)[2] -> (0,2)[3] -> (1,2)[4] -> (2,2)[5] -> (2,1)[6] -> (2,0)[7]
// 依次累加每段最短步数：
// (0,0)->(0,1): 1步 | (0,1)->(0,2): 1步 | (0,2)->(1,2): 1步
// (1,2)->(2,2): 1步 | (2,2)->(2,1): 1步 | (2,1)->(2,0): 1步 -> 总计 6 步
//
// 【复杂度分析】
// - 时间复杂度：O(m^2 * n^2 * log(mn))（最坏情况），共有至多 mn 棵树，每次 A* 搜索最多遍历 mn 个格子并进行堆操作；若用普通 BFS（如 Rust 实现）则为 O(m^2 * n^2)。
// - 空间复杂度：O(m * n)，用于存储距离表、树列表及搜索队列。
//
// 【语言实现说明】
// Rust 版本采用标准 BFS（VecDeque + HashSet）逐层搜索相邻树之间的无权最短路，未使用 A* 优先队列与曼哈顿估价函数。
// ============================================================================

use std::collections::HashSet;
use std::collections::VecDeque;

const DIRS: [[i32; 2]; 4] = [[-1, 0], [1, 0], [0, -1], [0, 1]];

impl Solution {
    pub fn cut_off_tree(forest: Vec<Vec<i32>>) -> i32 {
        let (row, col) = (forest.len() as i32, forest[0].len() as i32);

        // 使用标准队列 BFS 按层扩展求解网格上两点间的最短步数
        let bfs = |start: i32, end: i32| -> i32 {
            let mut queue = VecDeque::new();
            let mut vis = HashSet::new();
            queue.push_back(start);
            vis.insert(start);
            let mut step = 0;
            while !queue.is_empty() {
                let n = queue.len();
                for _ in 0..n {
                    let state = queue.pop_front().unwrap();
                    // BFS 首次抵达终点时，当前扩展层数 step 即为最短路
                    if state == end {
                        return step;
                    }
                    for k in 0..4 {
                        let x = state / col + DIRS[k][0];
                        let y = (state % col) + DIRS[k][1];
                        let nxt = x * col + y;
                        if x >= 0
                            && x < row
                            && y >= 0
                            && y < col
                            && forest[x as usize][y as usize] != 0
                            && !vis.contains(&nxt)
                        {
                            queue.push_back(nxt);
                            vis.insert(nxt);
                        }
                    }
                }
                step += 1;
            }
            -1
        };

        let mut trees = Vec::new();
        for i in 0..row {
            for j in 0..col {
                let height = forest[i as usize][j as usize];
                if height > 1 {
                    trees.push((height, i * col + j));
                }
            }
        }
        // 收集所有树按高度升序排列，随后依次累加每段 BFS 最短路
        trees.sort();

        let (mut ans, mut start) = (0, 0);
        for t in &trees {
            let end = t.1;
            let step = bfs(start, end);
            if step == -1 {
                return -1;
            }
            ans += step;
            start = end;
        }
        ans
    }
}
