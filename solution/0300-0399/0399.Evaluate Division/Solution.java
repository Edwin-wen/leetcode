// clang-format off
// ============================================================================
// 399. 除法求值 - 方法一：带权并查集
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
// clang-format on

class Solution {
    private Map<String, String> p;
    private Map<String, Double> w;

    public double[] calcEquation(
        List<List<String>> equations, double[] values, List<List<String>> queries) {
        int n = equations.size();
        p = new HashMap<>();
        w = new HashMap<>();
        for (List<String> e : equations) {
            p.put(e.get(0), e.get(0));
            p.put(e.get(1), e.get(1));
            w.put(e.get(0), 1.0);
            w.put(e.get(1), 1.0);
        }
        for (int i = 0; i < n; ++i) {
            List<String> e = equations.get(i);
            String a = e.get(0), b = e.get(1);
            String pa = find(a), pb = find(b);
            if (Objects.equals(pa, pb)) {
                continue;
            }
            // 合并两变量所在集合，并根据 a/b = values[i] 计算根间比值
            p.put(pa, pb);
            w.put(pa, w.get(b) * values[i] / w.get(a));
        }
        int m = queries.size();
        double[] ans = new double[m];
        for (int i = 0; i < m; ++i) {
            String c = queries.get(i).get(0), d = queries.get(i).get(1);
            // 变量不存在或不连通时返回 -1.0，连通时通过 find 压缩后直接计算 w[c] / w[d]
            ans[i] = !p.containsKey(c) || !p.containsKey(d) || !Objects.equals(find(c), find(d))
                ? -1.0
                : w.get(c) / w.get(d);
        }
        return ans;
    }

    private String find(String x) {
        if (!Objects.equals(p.get(x), x)) {
            String origin = p.get(x);
            // 路径压缩过程中同步将 w[x] 更新为相对集合根节点的乘积权值
            p.put(x, find(p.get(x)));
            w.put(x, w.get(x) * w.get(origin));
        }
        return p.get(x);
    }
}