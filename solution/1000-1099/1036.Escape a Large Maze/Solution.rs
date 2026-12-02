// ============================================================================
// 1036. 逃离大迷宫 - 方法一：DFS
//
// 【算法思路】
// 网格规模达 10^6 x 10^6，但障碍数 k = |blocked| <= 200。k 个障碍贴着网格角落斜向排列时，最多能围住 k*(k-1)/2 <= k^2/2 个方格。
// 因此分别从 source 和 target 出发做深度优先搜索：若中途遇到对方，或访问的方格数超过 m = k^2 / 2（说明已突破最大可能包围圈），则该端未被围死；两端均未被围死时必然可达。
//
// 【图示推演】
// 假设 |blocked| = k，最大包围面积出现在角落直角三角形：
//   (0,0) . . X
//   . . X
//   . X          面积 <= k*(k-1)/2 < k^2/2
// 双向 DFS：source 能访问 > m 格（或直达 target）且 target 能访问 > m 格（或直达 source）=> true
//
// 【复杂度分析】
// - 时间复杂度：O(k^2)，其中 k 为 blocked 的长度，每次 DFS 最多访问 k^2 / 2 + 1 个格子。
// - 空间复杂度：O(k^2)，哈希集合与递归栈最多存储 O(k^2) 个坐标状态。
// ============================================================================

use std::collections::HashSet;

impl Solution {
    pub fn is_escape_possible(blocked: Vec<Vec<i32>>, source: Vec<i32>, target: Vec<i32>) -> bool {
        const N: i64 = 1_000_000;
        // k 个障碍最多能围住的格子数上界为 k^2 / 2
        let m = (blocked.len() * blocked.len()) as i64 / 2;

        let f = |i: i64, j: i64| -> i64 { i * N + j };

        let mut s: HashSet<i64> = HashSet::new();
        for b in &blocked {
            s.insert(f(b[0] as i64, b[1] as i64));
        }

        fn dfs(
            sx: i64,
            sy: i64,
            tx: i64,
            ty: i64,
            s: &HashSet<i64>,
            m: i64,
            vis: &mut HashSet<i64>,
        ) -> bool {
            static DIRS: [i64; 5] = [-1, 0, 1, 0, -1];
            let key = sx * 1_000_000 + sy;
            vis.insert(key);
            // 已访问格子数超过最大包围面积，说明未被围死
            if vis.len() as i64 > m {
                return true;
            }
            for k in 0..4 {
                let x = sx + DIRS[k];
                let y = sy + DIRS[k + 1];
                let key = x * 1_000_000 + y;
                if x >= 0 && x < 1_000_000 && y >= 0 && y < 1_000_000 {
                    if x == tx && y == ty {
                        return true;
                    }
                    if !s.contains(&key) && vis.insert(key) && dfs(x, y, tx, ty, s, m, vis) {
                        return true;
                    }
                }
            }
            false
        }

        // 必须同时验证 source 与 target 双方均未被围死
        dfs(
            source[0] as i64,
            source[1] as i64,
            target[0] as i64,
            target[1] as i64,
            &s,
            m,
            &mut HashSet::new(),
        ) && dfs(
            target[0] as i64,
            target[1] as i64,
            source[0] as i64,
            source[1] as i64,
            &s,
            m,
            &mut HashSet::new(),
        )
    }
}
