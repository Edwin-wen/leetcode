// clang-format off
// ============================================================================
// 2307. 检查方程中的矛盾之处 - 方法一：带权并查集
// 【算法思路】
// 先将每个变量名映射为从 0 开始的整数编号，用带权并查集维护连通关系，其中 w[x] 表示父节点/根节点与 x 的比值（即 root / x = w[x]）。
// 在路径压缩 find(x) 时，按乘法规则更新 w[x] *= w[p[x]]，保持权值相对于根节点的正确性。
// 遍历每条等式 a / b = v：若 a、b 不连通则合并集合并令 w[pb] = v * w[a] / w[b]；若已连通则校验 |v * w[a] - w[b]| >= 1e-5，若超出误差则存在矛盾。
// 【图示推演】
// equations = [[「le」,「et」], [「le」,「code」], [「code」,「et」]], values = [2, 5, 0.5]
// 1. le/et=2: 合并 p[et]=le, w[et] = 2 * 1 / 1 = 2
// 2. le/code=5: 合并 p[code]=le, w[code] = 5 * 1 / 1 = 5
// 3. code/et=0.5: 同根 le, 校验 |0.5 * w[code] - w[et]| = |0.5*5 - 2| = 0.5 >= 1e-5 => 矛盾返回 true
// 【复杂度分析】
// 时间复杂度：O(n * α(n))，n 为等式数量，α 为反阿克曼函数。
// 空间复杂度：O(n)，哈希表、父节点数组与权值数组均为线性空间。
// ============================================================================
// clang-format on

class Solution {
    private int[] p;
    private double[] w;

    public boolean checkContradictions(List<List<String>> equations, double[] values) {
        Map<String, Integer> d = new HashMap<>();
        int n = 0;
        for (var e : equations) {
            for (var s : e) {
                if (!d.containsKey(s)) {
                    // 将变量字符串映射为从 0 开始的整数编号
                    d.put(s, n++);
                }
            }
        }
        p = new int[n];
        w = new double[n];
        for (int i = 0; i < n; ++i) {
            p[i] = i;
            w[i] = 1.0;
        }
        final double eps = 1e-5;
        for (int i = 0; i < equations.size(); ++i) {
            int a = d.get(equations.get(i).get(0)), b = d.get(equations.get(i).get(1));
            int pa = find(a), pb = find(b);
            double v = values[i];
            if (pa != pb) {
                p[pb] = pa;
                // 不同连通块执行合并，更新 pb 相对 pa 的权值比
                w[pb] = v * w[a] / w[b];
            // 同属一连通块时校验比值误差，超阈值即返回存在矛盾
            } else if (Math.abs(v * w[a] - w[b]) >= eps) {
                return true;
            }
        }
        return false;
    }

    private int find(int x) {
        if (p[x] != x) {
            int root = find(p[x]);
            // 路径压缩过程中累乘原父节点权值
            w[x] *= w[p[x]];
            p[x] = root;
        }
        return p[x];
    }
}