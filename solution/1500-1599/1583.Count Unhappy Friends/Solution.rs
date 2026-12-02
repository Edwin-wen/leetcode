// ============================================================================
// 1583. 统计不开心的朋友 - 方法一：枚举
//
// 【算法思路】
// 1. 预处理亲近度排名表 d[i][j]（值越小越亲近）与配对表 p[x] = y、p[y] = x。
// 2. 枚举每位朋友 x 及其搭档 y = p[x]，只遍历在 x 的偏好列表中排在 y 之前的朋友 u（即满足 x 更喜欢 u）。
// 3. 记 u 的搭档为 v = p[u]，若 d[u][x] < d[u][v]（u 也更喜欢 x），则 x 不开心，ans 加 1 并立即跳出内层循环。
//
// 【图示推演】
// n = 4, preferences = [[1,2,3],[3,2,0],[3,1,0],[1,2,0]], pairs = [[0,1],[2,3]]
// x=1(搭档0, d[1][0]=2): 枚举排在 0 前的 u=3(搭档2) -> d[3][1]=0 < d[3][2]=1 -> 1 不开心!
// x=3(搭档2, d[3][2]=1): 枚举排在 2 前的 u=1(搭档0) -> d[1][3]=0 < d[1][0]=2 -> 3 不开心!
// x=0, 2 均无满足条件的 u -> 返回 2
//
// 【复杂度分析】
// - 时间复杂度：O(n^2)，其中 n 为朋友数量，预处理与枚举均为平方级。
// - 空间复杂度：O(n^2)，用于存储亲近度排名表 d。
// ============================================================================

impl Solution {
    pub fn unhappy_friends(n: i32, preferences: Vec<Vec<i32>>, pairs: Vec<Vec<i32>>) -> i32 {
        let n = n as usize;
        let mut d = vec![vec![0usize; n]; n];
        for i in 0..n {
            for j in 0..(n - 1) {
                let friend = preferences[i][j] as usize;
                // d[i][j] 记录朋友 j 在 i 的偏好列表中的排名（越小越亲近）
                d[i][friend] = j;
            }
        }

        let mut p = vec![0usize; n];
        for e in pairs {
            let x = e[0] as usize;
            let y = e[1] as usize;
            p[x] = y;
            p[y] = x;
        }

        let mut ans = 0;

        for x in 0..n {
            let y = p[x];
            // 仅枚举在 x 心中比搭档 y 更亲近的朋友 u
            for i in 0..d[x][y] {
                let u = preferences[x][i] as usize;
                let v = p[u];
                // 若 u 对 x 的亲近度也高于 u 对其搭档 v，则 x 不开心
                if d[u][x] < d[u][v] {
                    ans += 1;
                    break;
                }
            }
        }

        ans
    }
}
