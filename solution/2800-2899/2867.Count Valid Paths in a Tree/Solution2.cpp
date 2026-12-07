// clang-format off
// ============================================================================
// 2867. 统计树中的合法路径数目 - 方法二：深度优先搜索
//
// 【算法思路】
// 使用欧拉筛（线性筛）预处理 [1, n] 内的质数表。
// 从根节点 1 做树形 DFS，每个节点返回二元组 (不含质数的向下路径数, 恰含一个质数的向下路径数)。
// 合并子树 y 到当前节点 x 时，将子树 y 与已遍历子树的「0质数 * 1质数」配对计入答案，再按 x 是否为质数更新当前节点的二元组。
//
// 【图示推演】
// 示例：n = 5, 边 (1,2),(1,3),(2,4),(2,5)，质数：2, 3, 5
// DFS(4): 非质数 => 返回 (1, 0)
// DFS(5): 质数   => 返回 (0, 1)
// DFS(2): 质数，初值 (0,1)；合并 4(1,0) 得 r+=1，v=(0,2)；合并 5(0,1) 得 r+=0，v=(0,2)
// DFS(3): 质数 => 返回 (0, 1)
// DFS(1): 非质数，初值 (1,0)；合并 2(0,2) 得 r+=2，v=(1,2)；合并 3(0,1) 得 r+=1，总计 r=4
//
// 【复杂度分析】
// - 时间复杂度 O(n)，线性筛与树形 DFS 均为线性时间。
// - 空间复杂度 O(n)，用于存储质数表、邻接表及递归栈。
// ============================================================================
// clang-format on

class Solution {
    long long mul(long long x, long long y) {
        return x * y;
    }

    pair<int, int> dfs(int x, int f, const vector<vector<int>>& con, const vector<bool>& prime, long long& r) {
        // v.first 为不含质数的路径数，v.second 为恰含一个质数的路径数
        pair<int, int> v = {!prime[x], prime[x]};
        for (int y : con[x]) {
            if (y == f) continue;
            const auto& p = dfs(y, x, con, prime, r);
            // 当前子树与已合并部分交叉配对，凑出恰含一个质数的路径
            r += mul(p.first, v.second) + mul(p.second, v.first);
            if (prime[x]) {
                // x 为质数时，只能衔接子树中不含质数的路径
                v.second += p.first;
            } else {
                v.first += p.first;
                v.second += p.second;
            }
        }
        return v;
    }

public:
    long long countPaths(int n, vector<vector<int>>& edges) {
        vector<bool> prime(n + 1, true);
        prime[1] = false;
        vector<int> all;
        for (int i = 2; i <= n; ++i) {
            if (prime[i]) {
                all.push_back(i);
            }
            for (int x : all) {
                const int temp = i * x;
                if (temp > n) {
                    break;
                }
                prime[temp] = false;
                if (i % x == 0) {
                    // 欧拉筛：保证每个合数仅被其最小质因子筛去
                    break;
                }
            }
        }
        vector<vector<int>> con(n + 1);
        for (const auto& e : edges) {
            con[e[0]].push_back(e[1]);
            con[e[1]].push_back(e[0]);
        }
        long long r = 0;
        dfs(1, 0, con, prime, r);
        return r;
    }
};