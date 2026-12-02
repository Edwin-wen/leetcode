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
public:
    bool checkContradictions(vector<vector<string>>& equations, vector<double>& values) {
        unordered_map<string, int> d;
        int n = 0;
        for (auto& e : equations) {
            for (auto& s : e) {
                if (!d.count(s)) {
                    // 为每个首次出现的变量分配连续整数编号
                    d[s] = n++;
                }
            }
        }
        vector<int> p(n);
        iota(p.begin(), p.end(), 0);
        vector<double> w(n, 1.0);
        function<int(int)> find = [&](int x) -> int {
            if (p[x] != x) {
                int root = find(p[x]);
                // 路径压缩时累乘父节点权值，维护相对根节点的比值
                w[x] *= w[p[x]];
                p[x] = root;
            }
            return p[x];
        };
        for (int i = 0; i < equations.size(); ++i) {
            int a = d[equations[i][0]], b = d[equations[i][1]];
            double v = values[i];
            int pa = find(a), pb = find(b);
            if (pa != pb) {
                p[pb] = pa;
                // 合并两个连通分量，推导并更新 pb 相对新根 pa 的权值
                w[pb] = v * w[a] / w[b];
            // 两点已连通，检查实测比值与当前等式误差是否超过 1e-5
            } else if (fabs(v * w[a] - w[b]) >= 1e-5) {
                return true;
            }
        }
        return false;
    }
};