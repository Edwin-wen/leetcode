// ============================================================================
// 1101. 彼此熟识的最早时间 - 方法二：排序 + 按秩（大小）合并并查集
// 【算法思路】
// 与方法一相同，先将日志按时间戳升序排序，再依次合并结交的两人并维护剩余连通分量数 n。
// 本方法将并查集封装为独立的 UnionFind 类，同时结合路径压缩与按集合大小合并（小树挂到大树下），union 仅在真正发生合并时返回 true，进一步保证树高平衡。
// 【图示推演】
// 以 n=4, logs=[[1,0,1], [2,2,3], [3,0,2]] 为例：
//   t=1 unite(0,1) 返回 true -> n=3, size[root]=2
//   t=2 unite(2,3) 返回 true -> n=2, size[root]=2
//   t=3 unite(0,2) 返回 true -> n=1 -> 全体连通，返回 3
// 【复杂度分析】
// 时间复杂度：O(m log m + m * α(n))，m 为日志条数；空间复杂度：O(n)，存储父节点与集合大小数组。
// ============================================================================

struct UnionFind {
    p: Vec<usize>,
    size: Vec<usize>,
}

impl UnionFind {
    fn new(n: usize) -> Self {
        let p: Vec<usize> = (0..n).collect();
        let size = vec![1; n];
        UnionFind { p, size }
    }

    fn find(&mut self, x: usize) -> usize {
        if self.p[x] != x {
            // 路径压缩查找根节点
            self.p[x] = self.find(self.p[x]);
        }
        self.p[x]
    }

    fn union(&mut self, a: usize, b: usize) -> bool {
        let pa = self.find(a);
        let pb = self.find(b);
        if pa == pb {
            false
        // 按集合大小合并，将较小集合挂到较大集合下以控制树高
        } else if self.size[pa] > self.size[pb] {
            self.p[pb] = pa;
            self.size[pa] += self.size[pb];
            true
        } else {
            self.p[pa] = pb;
            self.size[pb] += self.size[pa];
            true
        }
    }
}

impl Solution {
    pub fn earliest_acq(logs: Vec<Vec<i32>>, n: i32) -> i32 {
        let mut logs = logs;
        logs.sort_by(|a, b| a[0].cmp(&b[0]));
        let mut uf = UnionFind::new(n as usize);
        let mut n = n;
        for log in logs {
            let t = log[0];
            let x = log[1] as usize;
            let y = log[2] as usize;
            // 若成功合并不同连通块则将剩余块数减 1，降为 1 时返回时间戳
            if uf.union(x, y) {
                n -= 1;
                if n == 1 {
                    return t;
                }
            }
        }
        -1
    }
}
