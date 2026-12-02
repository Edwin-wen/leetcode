// clang-format off
// ============================================================================
// 1203. 项目管理 - 方法一：两层拓扑排序
// 【算法思路】
// 1. 先为所有不属于任何小组（group[i] == -1）的项目各自新建独立小组编号，使每个项目都归属于唯一小组，并将依赖关系拆分为「组内项目边」与「跨组小组边」两张有向图。
// 2. 先对小组图做 Kahn 拓扑排序得到合法组序；再按组序对每组内部的项目做拓扑排序并依次拼接结果，若任一层存在环（排序长度不足）则无解返回空列表。
// 【图示推演】
// 无组项目各分配新组号 m, m+1, ...
// 跨组依赖 j->i (group[j]!=group[i]) => 组图加边 group[j]->group[i]
// 同组依赖 j->i (group[j]==group[i]) => 项目图加边 j->i
// 先拓扑排序所有小组 -> 再逐组拓扑排序组内项目 -> 拼接即得满足邻接与依赖的解
// 【复杂度分析】
// 时间复杂度：O(n + m + E)，E 为依赖边总数；空间复杂度：O(n + m + E)。
// ============================================================================
// clang-format on

class Solution {
public:
    vector<int> sortItems(int n, int m, vector<int>& group, vector<vector<int>>& beforeItems) {
        int idx = m;
        vector<vector<int>> groupItems(n + m);
        vector<int> itemDegree(n);
        vector<int> groupDegree(n + m);
        vector<vector<int>> itemGraph(n);
        vector<vector<int>> groupGraph(n + m);
        for (int i = 0; i < n; ++i) {
            if (group[i] == -1) {
                // 为无小组项目分配独立的新小组编号
                group[i] = idx++;
            }
            groupItems[group[i]].push_back(i);
        }
        for (int i = 0; i < n; ++i) {
            for (int j : beforeItems[i]) {
                if (group[i] == group[j]) {
                    ++itemDegree[i];
                    // 同组依赖建项目内有向边，跨组依赖建小组间有向边
                    itemGraph[j].push_back(i);
                } else {
                    ++groupDegree[group[i]];
                    groupGraph[group[j]].push_back(group[i]);
                }
            }
        }
        vector<int> items(n + m);
        iota(items.begin(), items.end(), 0);
        auto topoSort = [](vector<vector<int>>& graph, vector<int>& degree, vector<int>& items) -> vector<int> {
            queue<int> q;
            for (int& i : items) {
                if (degree[i] == 0) {
                    q.push(i);
                }
            }
            vector<int> ans;
            while (!q.empty()) {
                int i = q.front();
                q.pop();
                ans.push_back(i);
                for (int& j : graph[i]) {
                    if (--degree[j] == 0) {
                        q.push(j);
                    }
                }
            }
            return ans.size() == items.size() ? ans : vector<int>();
        };
        // 先对小组图拓扑排序，再按组序对每组内项目拓扑排序
        auto groupOrder = topoSort(groupGraph, groupDegree, items);
        if (groupOrder.empty()) {
            return vector<int>();
        }
        vector<int> ans;
        for (int& gi : groupOrder) {
            items = groupItems[gi];
            auto itemOrder = topoSort(itemGraph, itemDegree, items);
            if (items.size() != itemOrder.size()) {
                return vector<int>();
            }
            ans.insert(ans.end(), itemOrder.begin(), itemOrder.end());
        }
        return ans;
    }
};