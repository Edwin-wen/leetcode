// clang-format off
// ============================================================================
// 2977. 转换字符串的最小成本 II - 方法二：字典树 + Floyd 算法 + 动态规划
//
// 【算法思路】
// 预处理阶段与方法一相同：用字典树为 original 和 changed 中的所有子串编号，再用 Floyd 算法计算任意两个编号之间的最小转换代价 g。
// 将自顶向下的记忆化搜索改写为自底向上的迭代动态规划，避免长串递归栈开销：令 f[i] 表示转换后缀 source[i..] 到 target[i..] 的最小成本，初始化 f[n] = 0。
// 倒序枚举 i = n - 1..0：若 source[i] == target[i] 先取 f[i + 1]，再同步沿字典树匹配 source[i..j] 与 target[i..j]，用 g[p.v][q.v] + f[j + 1] 更新 f[i]。
//
// 【图示推演】
// 倒序 DP 状态转移方向：
//   f[n] = 0
//   对 i = n - 1 递减到 0：
//     若 source[i] == target[i] -> f[i] = min(f[i], f[i + 1])
//     沿字典树同步匹配 j >= i   -> f[i] = min(f[i], g[id(s[i..j])][id(t[i..j])] + f[j + 1])
//   最终若 f[0] >= inf 返回 -1，否则返回 f[0]
//
// 【复杂度分析】
// 时间复杂度：O(m^3 + n^2 + m * L)，Floyd 耗时 O(m^3)，迭代 DP 耗时 O(n^2)。
// 空间复杂度：O(m^2 + m * L + n)，存储 Floyd 矩阵、字典树与 DP 数组 f。
// ============================================================================
// clang-format on

class Node {
public:
    Node* children[26];
    int v = -1;
    Node() {
        fill(children, children + 26, nullptr);
    }
};

class Solution {
private:
    const long long inf = 1LL << 60;
    Node* root = new Node();
    int idx = 0;

    vector<vector<long long>> g;

    int insert(const string& w) {
        Node* node = root;
        for (char c : w) {
            int i = c - 'a';
            if (node->children[i] == nullptr) {
                node->children[i] = new Node();
            }
            node = node->children[i];
        }
        if (node->v < 0) {
            node->v = idx++;
        }
        return node->v;
    }

public:
    long long minimumCost(string source, string target, vector<string>& original, vector<string>& changed, vector<int>& cost) {
        int m = cost.size();
        g = vector<vector<long long>>(m << 1, vector<long long>(m << 1, inf));
        for (int i = 0; i < (int) g.size(); ++i) {
            g[i][i] = 0;
        }
        for (int i = 0; i < m; ++i) {
            int x = insert(original[i]);
            int y = insert(changed[i]);
            g[x][y] = min(g[x][y], static_cast<long long>(cost[i]));
        }
        for (int k = 0; k < idx; ++k) {
            for (int i = 0; i < idx; ++i) {
                if (g[i][k] >= inf) {
                    continue;
                }
                for (int j = 0; j < idx; ++j) {
                    // Floyd 算法求任意两编号子串间的最小转换代价
                    g[i][j] = min(g[i][j], g[i][k] + g[k][j]);
                }
            }
        }
        int n = source.size();
        // 倒序动态规划：f[i] 表示转换后缀 source[i..] 的最小代价
        vector<long long> f(n + 1, inf);
        f[n] = 0;
        for (int i = n - 1; i >= 0; --i) {
            long long res = source[i] == target[i] ? f[i + 1] : inf;
            Node* p = root;
            Node* q = root;
            // 双指针同步沿字典树匹配 source[i..j] 与 target[i..j]
            for (int j = i; j < n; ++j) {
                p = p->children[source[j] - 'a'];
                q = q->children[target[j] - 'a'];
                if (p == nullptr || q == nullptr) {
                    break;
                }
                if (p->v < 0 || q->v < 0) {
                    continue;
                }
                long long w = g[p->v][q->v];
                if (w < inf) {
                    // 利用已算出的后缀状态 f[j + 1] 进行状态转移
                    res = min(res, w + f[j + 1]);
                }
            }
            f[i] = res;
        }
        return f[0] >= inf ? -1 : f[0];
    }
};
