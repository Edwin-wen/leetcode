// ============================================================================
// 3600. 升级后最大生成树稳定性 - 方法一：二分查找 + 并查集
//
// 【算法思路】
// 生成树的稳定性是所有树边强度的最小值，具有单调性，因此可对答案稳定性 lim 进行二分查找。
// 先检验可行性与上界：将所有必选边加入并查集，若必选边成环则直接返回 -1，并记录必选边的最小强度 mn 作为二分上界；再加入所有边检查整图是否连通，不连通则返回 -1。
// 判定函数 check(lim) 中，先无代价合并所有强度 >= lim 的边，再最多消耗 k 次升级合并满足 2 * s >= lim 且能连通不同分量的边，最终判断连通分量数是否为 1。
//
// 【图示推演】
// 以 n = 3, edges = [[0,1,2,1], [1,2,3,0]], k = 1 为例：
// 必选边 [0,1] 强度 2 -> 上界 mn = 2，整图连通
// 二分检查 lim = 2：边 [0,1](2>=2) 与 [1,2](3>=2) 均无需升级即可连通全图 -> check(2) = true
// 最终返回最大稳定性 2
//
// 【复杂度分析】
// 时间复杂度 O((m * alpha(n) + n) * log M)，空间复杂度 O(n)，其中 n 为节点数，m 为边数，M 为边强度最大值。
// ============================================================================

struct UnionFind {
    p: Vec<i32>,
    sz: Vec<i32>,
    cnt: i32,
}

impl UnionFind {
    fn new(n: i32) -> Self {
        Self {
            p: (0..n).collect(),
            sz: vec![1; n as usize],
            cnt: n,
        }
    }

    fn find(&mut self, x: i32) -> i32 {
        let i = x as usize;
        if self.p[i] != x {
            self.p[i] = self.find(self.p[i]);
        }
        self.p[i]
    }

    fn union(&mut self, a: i32, b: i32) -> bool {
        let (pa, pb) = (self.find(a), self.find(b));
        if pa == pb {
            return false;
        }
        let (a, b) = (pa as usize, pb as usize);
        if self.sz[a] < self.sz[b] {
            self.p[a] = pb;
            self.sz[b] += self.sz[a];
        } else {
            self.p[b] = pa;
            self.sz[a] += self.sz[b];
        }
        self.cnt -= 1;
        true
    }
}

impl Solution {
    pub fn max_stability(n: i32, edges: Vec<Vec<i32>>, k: i32) -> i32 {
        let mut uf = UnionFind::new(n);
        let mut mn = 1_000_000;

        for e in &edges {
            if e[3] == 1 {
                mn = mn.min(e[2]);
                // 必选边不能成环，且其最小强度 mn 决定稳定性的上界
                if !uf.union(e[0], e[1]) {
                    return -1;
                }
            }
        }

        for e in &edges {
            uf.union(e[0], e[1]);
        }

        if uf.cnt > 1 {
            return -1;
        }

        let check = |lim: i32| {
            let mut uf = UnionFind::new(n);

            for e in &edges {
                // 优先无代价合并所有原始强度已达到 lim 的边
                if e[2] >= lim {
                    uf.union(e[0], e[1]);
                }
            }

            let mut rem = k;
            for e in &edges {
                // 再利用至多 k 次升级机会，合并升级后满足 2*s >= lim 的边
                if rem > 0 && e[2] * 2 >= lim && uf.union(e[0], e[1]) {
                    rem -= 1;
                }
            }

            uf.cnt == 1
        };

        let (mut l, mut r) = (1, mn);
        while l < r {
            // 在 [1, mn] 范围内二分查找最大可行稳定性
            let mid = (l + r + 1) >> 1;
            if check(mid) {
                l = mid;
            } else {
                r = mid - 1;
            }
        }

        l
    }
}
