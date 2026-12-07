// ============================================================================
// 399. 除法求值 - 方法一：带权并查集
//
// 【题目描述】
// 给你一个变量对数组 equations 和一个实数值数组 values 作为已知条件，其中 equations[i] = [A_i, B_i] 和 values[i] 共同表示等式 A_i / B_i = values[i] 。每个 A_i 或 B_i 是一个表示单个变量的字符串。
//
// 另有一些以数组 queries 表示的问题，其中 queries[j] = [C_j, D_j] 表示第 j 个问题，请你根据已知条件找出 C_j / D_j = ? 的结果作为答案。
//
// 返回 所有问题的答案 。如果存在某个无法确定的答案，则用 -1.0 替代这个答案。如果问题中出现了给定的已知条件中没有出现的字符串，也需要用 -1.0 替代这个答案。
//
// 注意：输入总是有效的。你可以假设除法运算中不会出现除数为 0 的情况，且不存在任何矛盾的结果。
//
// 注意：未在等式列表中出现的变量是未定义的，因此无法确定它们的答案。
//
// 示例 1：
//
// 输入：equations = [["a","b"],["b","c"]], values = [2.0,3.0], queries = [["a","c"],["b","a"],["a","e"],["a","a"],["x","x"]]
// 输出：[6.00000,0.50000,-1.00000,1.00000,-1.00000]
// 解释：
// 条件：a / b = 2.0, b / c = 3.0
// 问题：a / c = ?, b / a = ?, a / e = ?, a / a = ?, x / x = ?
// 结果：[6.0, 0.5, -1.0, 1.0, -1.0 ]
// 注意：x 是未定义的 => -1.0
//
// 示例 2：
//
// 输入：equations = [["a","b"],["b","c"],["bc","cd"]], values = [1.5,2.5,5.0], queries = [["a","c"],["c","b"],["bc","cd"],["cd","bc"]]
// 输出：[3.75000,0.40000,5.00000,0.20000]
//
// 示例 3：
//
// 输入：equations = [["a","b"]], values = [0.5], queries = [["a","b"],["b","a"],["a","c"],["x","y"]]
// 输出：[0.50000,2.00000,-1.00000,-1.00000]
//
// 提示：
//
// - 1 <= equations.length <= 20
//
// - equations[i].length == 2
//
// - 1 <= A_i.length, B_i.length <= 5
//
// - values.length == equations.length
//
// - 0.0 < values[i] <= 20.0
//
// - 1 <= queries.length <= 20
//
// - queries[i].length == 2
//
// - 1 <= C_j.length, D_j.length <= 5
//
// - A_i, B_i, C_j, D_j 由小写英文字母与数字组成
//
// 【算法思路】
// 将每个变量看作并查集中的一个节点，用 p[x] 表示父节点，w[x] 表示节点 x 相对于其父节点的比值，即 x / p[x] = w[x]。
// 1）路径压缩 find(x)：若 p[x] != x，先记原父节点 origin = p[x]，递归求根 p[x] = find(p[x])，
//    同时将权值乘以原父节点到根的权值：w[x] *= w[origin]（因为 x/root = (x/origin) * (origin/root)）；
// 2）合并 union(a, b, val)（已知 a / b = val）：分别找根 pa = find(a), pb = find(b)，
//    若 pa != pb，令 p[pa] = pb，由 a/b = (w[a]*pa) / (w[b]*pb) = val 推出 pa / pb = w[b] * val / w[a]，即 w[pa] = w[b] * val / w[a]；
// 3）查询 query(c, d)：若 c 或 d 未出现过，或 find(c) != find(d)（不在同一连通分量），返回 -1.0；
//    否则二者同根，c / d = w[c] / w[d]。
//
// 【图示推演】
// 示例 equations = [[「a」,「b」], [「b」,「c」]], values = [2.0, 3.0]：
//   合并 a/b=2.0：p[a]=b, w[a]=2.0
//   合并 b/c=3.0：p[b]=c, w[b]=3.0
//   查询 a/c：find(a) 路径压缩使 p[a]=c, w[a] = w[a]*w[b] = 2.0*3.0 = 6.0，
//            find(c)=c (w[c]=1.0)，返回 w[a]/w[c] = 6.0。
//
// 【复杂度分析】
// 时间复杂度：O((N + Q) * alpha(V))，N 为等式数，Q 为查询数，V 为变量数，alpha 为反阿克曼函数；空间复杂度：O(V)。
// ============================================================================

use std::collections::HashMap;

#[derive(Debug)]
pub struct DSUNode {
    parent: String,
    weight: f64,
}

pub struct DisjointSetUnion {
    nodes: HashMap<String, DSUNode>,
}

impl DisjointSetUnion {
    pub fn new(equations: &Vec<Vec<String>>) -> DisjointSetUnion {
        let mut nodes = HashMap::new();
        for equation in equations.iter() {
            for iter in equation.iter() {
                nodes.insert(
                    iter.clone(),
                    DSUNode {
                        parent: iter.clone(),
                        weight: 1.0,
                    },
                );
            }
        }
        DisjointSetUnion { nodes }
    }

    pub fn find(&mut self, v: &String) -> String {
        let origin = self.nodes[v].parent.clone();
        if origin == *v {
            return origin;
        }

        // 递归找到根节点后执行路径压缩，并将本节点权重乘以原父节点权重
        let root = self.find(&origin);
        self.nodes.get_mut(v).unwrap().parent = root.clone();
        self.nodes.get_mut(v).unwrap().weight *= self.nodes[&origin].weight;
        root
    }

    pub fn union(&mut self, a: &String, b: &String, v: f64) {
        let pa = self.find(a);
        let pb = self.find(b);
        if pa == pb {
            return;
        }
        let (wa, wb) = (self.nodes[a].weight, self.nodes[b].weight);
        // 合并两个根节点并依据 wb * v / wa 设置新边权
        self.nodes.get_mut(&pa).unwrap().parent = pb;
        self.nodes.get_mut(&pa).unwrap().weight = (wb * v) / wa;
    }

    pub fn exist(&mut self, k: &String) -> bool {
        self.nodes.contains_key(k)
    }

    pub fn calc_value(&mut self, a: &String, b: &String) -> f64 {
        if !self.exist(a) || !self.exist(b) || self.find(a) != self.find(b) {
            -1.0
        } else {
            // 同根状态下节点权重均为相对于根的比值，故 a/b = wa / wb
            let wa = self.nodes[a].weight;
            let wb = self.nodes[b].weight;
            wa / wb
        }
    }
}

impl Solution {
    pub fn calc_equation(
        equations: Vec<Vec<String>>,
        values: Vec<f64>,
        queries: Vec<Vec<String>>,
    ) -> Vec<f64> {
        let mut dsu = DisjointSetUnion::new(&equations);
        for (i, &v) in values.iter().enumerate() {
            let (a, b) = (&equations[i][0], &equations[i][1]);
            dsu.union(a, b, v);
        }

        let mut ans = vec![];
        for querie in queries {
            let (c, d) = (&querie[0], &querie[1]);
            ans.push(dsu.calc_value(c, d));
        }
        ans
    }
}
