// ============================================================================
// 733. 图像渲染 - 方法二：广度优先搜索 (BFS)
//
// 【算法思路】
// 先检查初始颜色 oc = image[sr][sc] 是否已等于 color，若相等直接返回避免死循环。
// 将起点 (sr, sc) 染色为 color 并入队，随后不断弹出队首坐标，检查上下左右四个邻居。
// 若邻居在网格范围内且颜色仍为 oc，则在入队前立刻将其染色为 color（入队即标记，防止同一格子被多次入队）。
//
// 【图示推演】
// image = [[1,1,1],[1,1,0],[1,0,1]], (1,1) 染 2 入队
// 第 1 层弹出 (1,1): 同色邻居 (0,1), (1,0) 染 2 入队
// 第 2 层弹出 (0,1),(1,0): 邻居 (0,0), (0,2), (2,0) 染 2 入队
// 第 3 层弹出剩余节点无新同色邻居，队列清空 -> [[2,2,2],[2,2,0],[2,0,1]]
//
// 【复杂度分析】
// 时间复杂度 O(mn)，空间复杂度 O(mn)（队列空间），其中 m、n 为图像行数和列数。
// ============================================================================

use std::collections::VecDeque;

impl Solution {
    pub fn flood_fill(mut image: Vec<Vec<i32>>, sr: i32, sc: i32, color: i32) -> Vec<Vec<i32>> {
        let m = image.len();
        let n = image[0].len();
        let (sr, sc) = (sr as usize, sc as usize);

        // 初始颜色与目标颜色相同时直接返回图像
        if image[sr][sc] == color {
            return image;
        }

        let oc = image[sr][sc];
        image[sr][sc] = color;

        // 起点已事先改色，将其推入双端队列作为 BFS 第一层
        let mut q = VecDeque::new();
        q.push_back((sr, sc));

        let dirs = [-1, 0, 1, 0, -1];

        while let Some((i, j)) = q.pop_front() {
            for k in 0..4 {
                let x = i as isize + dirs[k] as isize;
                let y = j as isize + dirs[k + 1] as isize;

                if x >= 0 && x < m as isize && y >= 0 && y < n as isize {
                    let (x, y) = (x as usize, y as usize);
                    // 遇到合法的原色邻格时，入队同时改色以防止重复入队
                    if image[x][y] == oc {
                        q.push_back((x, y));
                        image[x][y] = color;
                    }
                }
            }
        }

        image
    }
}
