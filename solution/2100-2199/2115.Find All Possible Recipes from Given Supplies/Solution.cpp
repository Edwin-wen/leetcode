// clang-format off
// ============================================================================
// 2115. 从给定原材料中找到所有可以做出的菜 - 方法一：拓扑排序
// 【算法思路】
// 将每种原材料与每道菜视作有向图节点：若菜 a 需要原材料 v，则连一条有向边 v -> a，并记录菜 a 的入度 indeg[a] 为其所需原材料种数。
// 初始拥有的 supplies 均为可直接使用的节点，全部加入 BFS 队列 q。
// 不断从队列取出可用材料 i，遍历所有依赖 i 的菜 j 并令 indeg[j] 减一；当 indeg[j] 降为 0 时说明 j 的全部原料均已就绪，将 j 加入答案并入队作为新的可用材料。
// 【图示推演】
// 示例: recipes = [「bread」, 「sandwich」], ingredients = [[「yeast」, 「flour」], [「bread」, 「meat」]]
// supplies = [「yeast」, 「flour」, 「meat」]
// 建图: yeast->bread, flour->bread, bread->sandwich, meat->sandwich; indeg: bread=2, sandwich=2
// 出队 yeast, flour -> indeg[bread] 降至 0 -> 做成 bread 并入队; 出队 meat -> indeg[sandwich]=1
// 出队 bread -> indeg[sandwich] 降至 0 -> 做成 sandwich -> 返回 [「bread」, 「sandwich」]
// 【复杂度分析】
// 时间复杂度：O(V + E)，其中 V 为菜品与原材料总数，E 为所有依赖边总数。
// 空间复杂度：O(V + E)，用于存储有向邻接表、入度表与队列。
// ============================================================================
// clang-format on

class Solution {
public:
    vector<string> findAllRecipes(vector<string>& recipes, vector<vector<string>>& ingredients, vector<string>& supplies) {
        unordered_map<string, vector<string>> g;
        unordered_map<string, int> indeg;
        // 建立原材料到菜品的有向依赖图，并统计每道菜所需原料数作为入度
        for (int i = 0; i < recipes.size(); ++i) {
            for (auto& v : ingredients[i]) {
                g[v].push_back(recipes[i]);
            }
            indeg[recipes[i]] = ingredients[i].size();
        }
        queue<string> q;
        // 将所有初始拥有的原材料加入拓扑排序队列
        for (auto& s : supplies) {
            q.push(s);
        }
        vector<string> ans;
        while (!q.empty()) {
            for (int n = q.size(); n; --n) {
                auto i = q.front();
                q.pop();
                for (auto j : g[i]) {
                    // 当某道菜入度归零时说明原料齐备，加入答案并作为新原料入队
                    if (--indeg[j] == 0) {
                        ans.push_back(j);
                        q.push(j);
                    }
                }
            }
        }
        return ans;
    }
};