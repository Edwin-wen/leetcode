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
    public List<String> findAllRecipes(
        String[] recipes, List<List<String>> ingredients, String[] supplies) {
        Map<String, List<String>> g = new HashMap<>();
        Map<String, Integer> indeg = new HashMap<>();
        // 构建原材料指向菜品的邻接表，并记录每道菜的入度
        for (int i = 0; i < recipes.length; ++i) {
            for (String v : ingredients.get(i)) {
                g.computeIfAbsent(v, k -> new ArrayList<>()).add(recipes[i]);
            }
            indeg.put(recipes[i], ingredients.get(i).size());
        }
        Deque<String> q = new ArrayDeque<>();
        // 初始原材料入队启动 BFS 拓扑排序
        for (String s : supplies) {
            q.offer(s);
        }
        List<String> ans = new ArrayList<>();
        while (!q.isEmpty()) {
            for (int n = q.size(); n > 0; --n) {
                String i = q.pollFirst();
                for (String j : g.getOrDefault(i, Collections.emptyList())) {
                    indeg.put(j, indeg.get(j) - 1);
                    // 菜品 j 入度降为 0 时可制作，加入答案并入队解锁其他菜品
                    if (indeg.get(j) == 0) {
                        ans.add(j);
                        q.offer(j);
                    }
                }
            }
        }
        return ans;
    }
}