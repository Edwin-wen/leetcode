// clang-format off
// ============================================================================
// 2392. 给定条件下构造矩阵 - 方法一：拓扑排序
// 【题目描述】
// 给你一个 正 整数 k ，同时给你：
//
// - 一个大小为 n 的二维整数数组 rowConditions ，其中 rowConditions[i] = [above_i, below_i] 和
//
// - 一个大小为 m 的二维整数数组 colConditions ，其中 colConditions[i] = [left_i, right_i] 。
//
// 两个数组里的整数都是 1 到 k 之间的数字。
//
// 你需要构造一个 k x k 的矩阵，1 到 k 每个数字需要 恰好出现一次 。剩余的数字都是 0 。
//
// 矩阵还需要满足以下条件：
//
// - 对于所有 0 到 n - 1 之间的下标 i ，数字 above_i 所在的 行 必须在数字 below_i 所在行的上面。
//
// - 对于所有 0 到 m - 1 之间的下标 i ，数字 left_i 所在的 列 必须在数字 right_i 所在列的左边。
//
// 返回满足上述要求的 任意 矩阵。如果不存在答案，返回一个空的矩阵。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：k = 3, rowConditions = [[1,2],[3,2]], colConditions = [[2,1],[3,2]]
// 输出：[[3,0,0],[0,0,1],[0,2,0]]
// 解释：上图为一个符合所有条件的矩阵。
// 行要求如下：
// - 数字 1 在第 1 行，数字 2 在第 2 行，1 在 2 的上面。
// - 数字 3 在第 0 行，数字 2 在第 2 行，3 在 2 的上面。
// 列要求如下：
// - 数字 2 在第 1 列，数字 1 在第 2 列，2 在 1 的左边。
// - 数字 3 在第 0 列，数字 2 在第 1 列，3 在 2 的左边。
// 注意，可能有多种正确的答案。
//
// 示例 2：
//
// 输入：k = 3, rowConditions = [[1,2],[2,3],[3,1],[2,3]], colConditions = [[2,1]]
// 输出：[]
// 解释：由前两个条件可以得到 3 在 1 的下面，但第三个条件是 3 在 1 的上面。
// 没有符合条件的矩阵存在，所以我们返回空矩阵。
//
// 提示：
//
// - 2 <= k <= 400
//
// - 1 <= rowConditions.length, colConditions.length <= 10^4
//
// - rowConditions[i].length == colConditions[i].length == 2
//
// - 1 <= above_i, below_i, left_i, right_i <= k
//
// - above_i != below_i
//
// - left_i != right_i
//
// 【算法思路】
// 行约束与列约束相互独立：每个条件 [a, b] 可视为有向边 a -> b，表示数字 a 必须排在数字 b 之前。
// 分别对 rowConditions 和 colConditions 进行 Kahn 拓扑排序，得到长度为 k 的合法行序列 row 与列序列 col；若任一拓扑序列长度不足 k（存在环），则无解返回空矩阵；否则将每个数字 v 填入其对应的 (行号, 列号) 位置。
// 【图示推演】
// 以 k = 3, rowConditions = [[1,2],[3,2]], colConditions = [[2,1],[3,2]] 为例：
//   行拓扑排序：3 -> 1 -> 2  (行号：3在第0行, 1在第1行, 2在第2行)
//   列拓扑排序：3 -> 2 -> 1  (列号：3在第0列, 2在第1列, 1在第2列)
//   构造 3x3 矩阵：ans[0][0]=3, ans[1][2]=1, ans[2][1]=2
// 【复杂度分析】
// 时间复杂度：O(k^2 + n + m)，拓扑排序耗时 O(k + n + m)，构造 k x k 矩阵耗时 O(k^2)。
// 空间复杂度：O(k + n + m)（不含返回矩阵），用于存储邻接表、入度数组与队列。
// ============================================================================
// clang-format on

class Solution {
public:
    int k;

    vector<vector<int>> buildMatrix(int k, vector<vector<int>>& rowConditions, vector<vector<int>>& colConditions) {
        this->k = k;
        // 分别对行约束与列约束执行拓扑排序
        auto row = f(rowConditions);
        auto col = f(colConditions);
        if (row.empty() || col.empty()) return {};
        vector<vector<int>> ans(k, vector<int>(k));
        vector<int> m(k + 1);
        for (int i = 0; i < k; ++i) {
            // 记录每个数字在列拓扑序列中的列下标
            m[col[i]] = i;
        }
        for (int i = 0; i < k; ++i) {
            // 按行序将每个数字放入对应的 (行, 列) 位置
            ans[i][m[row[i]]] = row[i];
        }
        return ans;
    }

    vector<int> f(vector<vector<int>>& cond) {
        vector<vector<int>> g(k + 1);
        vector<int> indeg(k + 1);
        for (auto& e : cond) {
            int a = e[0], b = e[1];
            // 建图 a -> b 并统计节点 b 的入度
            g[a].push_back(b);
            ++indeg[b];
        }
        queue<int> q;
        for (int i = 1; i < k + 1; ++i) {
            if (!indeg[i]) {
                q.push(i);
            }
        }
        vector<int> res;
        while (!q.empty()) {
            for (int n = q.size(); n; --n) {
                int i = q.front();
                res.push_back(i);
                q.pop();
                for (int j : g[i]) {
                    // 移除当前节点后，若后继节点入度归零则入队
                    if (--indeg[j] == 0) {
                        q.push(j);
                    }
                }
            }
        }
        return res.size() == k ? res : vector<int>();
    }
};