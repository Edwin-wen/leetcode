// ============================================================================
// 3568. 清理教室的最少移动 - 方法一：状态压缩 BFS
// 【算法思路】
// 由于垃圾数量 cnt 较小，可用二进制掩码 mask 表示尚未收集的垃圾集合（初始全 1，收集完为 0）。
// 将状态定义为四元组 (i, j, cur_energy, mask)，使用分层 BFS 按步数扩展：遇到障碍 「X」 跳过，遇到重置点 「R」 恢复满能量 energy，否则能量减 1；遇到垃圾 「L」 则将对应位清零。
// 【图示推演】
// 以 classroom = [「S.」, 「XL」], energy = 2 为例（垃圾 (1,1) 编号 0，初始 mask = 1）：
// 步数 0: 状态 (0, 0, e=2, mask=1)
// 步数 1: (0,0) 向右 -> (0, 1, e=1, mask=1)（向下为 「X」 不可达）
// 步数 2: (0,1) 向下 -> (1, 1, e=0, mask=0)，mask == 0 触发返回，最少移动 2 次。
// 【复杂度分析】
// 时间复杂度：O(m · n · energy · 2^cnt)，每个状态最多入队一次。
// 空间复杂度：O(m · n · energy · 2^cnt)，用于四维访问标记数组与 BFS 队列。
//
// 【语言实现说明】
// Rust 版本将四维访问数组展平为一维 Vec<bool> 并通过闭包 id 映射索引，以提升缓存局部性。
// ============================================================================

use std::collections::VecDeque;

impl Solution {
    pub fn min_moves(classroom: Vec<String>, energy: i32) -> i32 {
        let m = classroom.len();
        let n = classroom[0].len();
        let e = energy as usize;
        let mut d = vec![vec![0; n]; m];
        let mut x = 0;
        let mut y = 0;
        let mut cnt = 0;
        for i in 0..m {
            let row = classroom[i].as_bytes();
            for j in 0..n {
                if row[j] == b'S' {
                    x = i;
                    y = j;
                } else if row[j] == b'L' {
                    // 为每个垃圾格分配编号用于位掩码
                    d[i][j] = cnt;
                    cnt += 1;
                }
            }
        }
        if cnt == 0 {
            return 0;
        }
        let masks = 1usize << cnt;
        // 将四维状态展平为一维布尔数组以降低内存开销
        let mut vis = vec![false; m * n * (e + 1) * masks];
        let id = |i: usize, j: usize, en: usize, mask: usize| {
            ((i * n + j) * (e + 1) + en) * masks + mask
        };
        let full = masks - 1;
        vis[id(x, y, e, full)] = true;
        // 初始状态入队：起点、满能量、全 1 掩码
        let mut q = VecDeque::from([(x, y, e, full)]);
        let dirs = [-1, 0, 1, 0, -1];
        let mut ans = 0;
        while !q.is_empty() {
            for _ in 0..q.len() {
                let (i, j, cur, mask) = q.pop_front().unwrap();
                // 所有垃圾已收集完毕，返回当前 BFS 层数
                if mask == 0 {
                    return ans;
                }
                if cur == 0 {
                    continue;
                }
                for k in 0..4 {
                    let nx = i as i32 + dirs[k];
                    let ny = j as i32 + dirs[k + 1];
                    if nx < 0 || ny < 0 {
                        continue;
                    }
                    let nx = nx as usize;
                    let ny = ny as usize;
                    if nx >= m || ny >= n {
                        continue;
                    }
                    let c = classroom[nx].as_bytes()[ny];
                    if c == b'X' {
                        continue;
                    }
                    // 踩到重置格 R 恢复满能量，否则消耗 1 点能量
                    let nxt_e = if c == b'R' { e } else { cur - 1 };
                    let mut nxt_mask = mask;
                    if c == b'L' {
                        // 踩到垃圾格 L 时将对应位清零
                        nxt_mask &= !(1 << d[nx][ny]);
                    }
                    let idx = id(nx, ny, nxt_e, nxt_mask);
                    if !vis[idx] {
                        vis[idx] = true;
                        q.push_back((nx, ny, nxt_e, nxt_mask));
                    }
                }
            }
            ans += 1;
        }
        -1
    }
}
