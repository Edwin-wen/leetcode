// ============================================================================
// 1971. 寻找图中是否存在路径 - 方法三：并查集
//
// 【算法思路】
// 1. 本题仅需判断无向图中两点是否连通，无需输出具体路径，适合使用并查集维护连通分量。
// 2. 遍历每条边 [u, v]，调用 union(u, v) 合并两端点所在集合（配合路径压缩与按秩/按大小合并）。
// 3. 最终只需判断 find(source) == find(destination) 即可。
//
// 【图示推演】
// 示例：n = 3, edges = [[0,1],[1,2],[2,0]], source = 0, destination = 2
//   union(0, 1) -> {0, 1}, {2}
//   union(1, 2) -> {0, 1, 2}
//   find(0) == find(2) -> 返回 true
//
// 【复杂度分析】
// 时间复杂度：O(n + m * α(n))，其中 α 为反阿克曼函数，近似线性。
// 空间复杂度：O(n)，仅需存储并查集的父节点与集合大小数组，无需建邻接表。
// ============================================================================

struct UnionFind {
    p: Vec<usize>,
    size: Vec<usize>,
}

impl UnionFind {
    fn new(n: usize) -> Self {
        let p = (0..n).collect();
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

    fn union(&mut self, a: usize, b: usize) {
        let pa = self.find(a);
        let pb = self.find(b);
        if pa != pb {
            if self.size[pa] > self.size[pb] {
                self.p[pb] = pa;
                self.size[pa] += self.size[pb];
            } else {
                self.p[pa] = pb;
                self.size[pb] += self.size[pa];
            }
        }
    }
}

impl Solution {
    pub fn valid_path(n: i32, edges: Vec<Vec<i32>>, source: i32, destination: i32) -> bool {
        let n = n as usize;
        let mut uf = UnionFind::new(n);

        for e in edges {
            let u = e[0] as usize;
            let v = e[1] as usize;
            // 将无向边两端点合并到同一连通分量
            uf.union(u, v);
        }

        // 判断起点与终点是否属于同一连通分量
        uf.find(source as usize) == uf.find(destination as usize)
    }
}
