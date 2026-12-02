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
    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {
        int idx = m;
        List<Integer>[] groupItems = new List[n + m];
        int[] itemDegree = new int[n];
        int[] groupDegree = new int[n + m];
        List<Integer>[] itemGraph = new List[n];
        List<Integer>[] groupGraph = new List[n + m];
        Arrays.setAll(groupItems, k -> new ArrayList<>());
        Arrays.setAll(itemGraph, k -> new ArrayList<>());
        Arrays.setAll(groupGraph, k -> new ArrayList<>());
        for (int i = 0; i < n; ++i) {
            if (group[i] == -1) {
                // 将 group[i] == -1 的项目各自归入独立新组
                group[i] = idx++;
            }
            groupItems[group[i]].add(i);
        }
        for (int i = 0; i < n; ++i) {
            // 同组前驱加入项目图，跨组前驱加入小组图
            for (int j : beforeItems.get(i)) {
                if (group[i] == group[j]) {
                    ++itemDegree[i];
                    itemGraph[j].add(i);
                } else {
                    ++groupDegree[group[i]];
                    groupGraph[group[j]].add(group[i]);
                }
            }
        }
        List<Integer> items = new ArrayList<>();
        for (int i = 0; i < n + m; ++i) {
            items.add(i);
        }
        // 先进行组间拓扑排序，再逐组进行组内拓扑排序
        var groupOrder = topoSort(groupDegree, groupGraph, items);
        if (groupOrder.isEmpty()) {
            return new int[0];
        }
        List<Integer> ans = new ArrayList<>();
        for (int gi : groupOrder) {
            items = groupItems[gi];
            var itemOrder = topoSort(itemDegree, itemGraph, items);
            if (itemOrder.size() != items.size()) {
                return new int[0];
            }
            ans.addAll(itemOrder);
        }
        return ans.stream().mapToInt(Integer::intValue).toArray();
    }

    private List<Integer> topoSort(int[] degree, List<Integer>[] graph, List<Integer> items) {
        Deque<Integer> q = new ArrayDeque<>();
        for (int i : items) {
            if (degree[i] == 0) {
                q.offer(i);
            }
        }
        List<Integer> ans = new ArrayList<>();
        while (!q.isEmpty()) {
            int i = q.poll();
            ans.add(i);
            for (int j : graph[i]) {
                if (--degree[j] == 0) {
                    q.offer(j);
                }
            }
        }
        return ans.size() == items.size() ? ans : List.of();
    }
}