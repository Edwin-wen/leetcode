// clang-format off
// ============================================================================
// 685. 冗余连接 II - 方法一：入度统计 + 并查集
//
// 【算法思路】
// 合法有根树满足根节点入度为 0、其余节点入度为 1 且无环。向树中添加一条有向边后只会出现两种结构异常：
// 1) 存在某个节点入度变为 2（附加边指向非根节点），可能无环也可能同时存在有向环；此时记录指向该节点的两条边下标 dup[0] 与 dup[1]。尝试忽略较后的边 dup[1]，用并查集检查其余边是否成环：若成环说明必须删较早的 dup[0]，否则直接删较后的 dup[1]。
// 2) 所有节点入度均不超过 1（附加边指向根节点），此时图中必定存在有向环；直接按无向并查集方式依次加边，首次导致连通冲突的边即为答案。
//
// 【图示推演】
// 情形 A（入度为 2 且有环）：edges = [[2,1], [3,1], [4,2], [1,4]]
//     4 -> 2 -> 1 <- 3, 且 1 -> 4（环 1-4-2-1）
// 入度为 2 的节点是 1，两条入边为 dup[0]=[2,1] 与 dup[1]=[3,1]
// 尝试跳过 dup[1]=[3,1]：剩余 [2,1], [4,2], [1,4] 仍在并查集中成环 -> 必须删 dup[0]=[2,1]
// 情形 B（无入度 2，必成环）：edges = [[1,2], [2,3], [3,4], [4,1], [1,5]] -> [4,1] 触发并查集冲突 -> 返回 [4,1]
//
// 【复杂度分析】
// - 时间复杂度：O(n log n)，统计入度 O(n)，并查集至多遍历一遍边集。
// - 空间复杂度：O(n)，用于存储入度数组 ind、冲突边下标 dup 与并查集数组 p。
// ============================================================================
// clang-format on

class Solution {
public:
    vector<int> findRedundantDirectedConnection(vector<vector<int>>& edges) {
        int n = edges.size();
        // 统计每个节点的入度，用于判断是否存在双入边冲突
        vector<int> ind(n);
        for (const auto& e : edges) {
            ++ind[e[1] - 1];
        }
        vector<int> dup;
        // 记录指向入度为 2 节点的那两条边的下标（按出现先后）
        for (int i = 0; i < n; ++i) {
            if (ind[edges[i][1] - 1] == 2) {
                dup.push_back(i);
            }
        }
        vector<int> p(n);
        iota(p.begin(), p.end(), 0);
        function<int(int)> find = [&](int x) {
            return x == p[x] ? x : p[x] = find(p[x]);
        };
        // 情形一：存在入度为 2 的节点，优先尝试跳过靠后的边 dup[1]
        if (!dup.empty()) {
            for (int i = 0; i < n; ++i) {
                if (i == dup[1]) {
                    continue;
                }
                int pu = find(edges[i][0] - 1);
                // 若跳过 dup[1] 后仍检测到环，说明环由 dup[0] 引起，返回 dup[0]
                int pv = find(edges[i][1] - 1);
                if (pu == pv) {
                    return edges[dup[0]];
                }
                p[pu] = pv;
            }
            return edges[dup[1]];
        }
        for (int i = 0;; ++i) {
            // 情形二：无入度为 2 的节点，顺序加边找出首次成环的有向边
            int pu = find(edges[i][0] - 1);
            int pv = find(edges[i][1] - 1);
            if (pu == pv) {
                return edges[i];
            }
            p[pu] = pv;
        }
    }
};
