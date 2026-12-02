// clang-format off
// ============================================================================
// 2225. 找出输掉零场或一场比赛的玩家 - 方法一：哈希表 + 排序
// 【算法思路】
// 使用映射 cnt 统计每位参赛玩家输掉的比赛场次：遍历每场比赛 [winner, loser] 时，若 winner 未出现则初始化其败场为 0，并将 loser 的败场加 1。
// 遍历统计结果，将败场为 0 的玩家放入 ans[0]，败场为 1 的玩家放入 ans[1]。
// 最后确保两个结果列表均按玩家编号升序排列并返回。
// 【图示推演】
// 以 matches = [[1,3],[2,3],[3,6],[5,6],[4,5]] 为例：
// 统计败场 cnt: {1:0, 2:0, 3:2, 4:0, 5:1, 6:2}
// 筛选 v < 2：
//   v=0 -> ans[0] = [1, 2, 4]
//   v=1 -> ans[1] = [5]
// 升序返回 [[1, 2, 4], [5]]。
// 【复杂度分析】
// 时间复杂度：O(n log n)，其中 n 为比赛场次数，瓶颈在于对玩家编号排序（或有序映射插入）。
// 空间复杂度：O(n)，用于存储所有参赛玩家的败场计数。
// ============================================================================
// clang-format on

class Solution {
    public List<List<Integer>> findWinners(int[][] matches) {
        Map<Integer, Integer> cnt = new HashMap<>();
        for (var e : matches) {
            // 胜者若首次出现，初始化其败场数为 0
            cnt.putIfAbsent(e[0], 0);
            // 败者的败场数加 1
            cnt.merge(e[1], 1, Integer::sum);
        }
        List<List<Integer>> ans = List.of(new ArrayList<>(), new ArrayList<>());
        for (var e : cnt.entrySet()) {
            // 将败场为 0 或 1 的玩家分别加入对应列表
            if (e.getValue() < 2) {
                ans.get(e.getValue()).add(e.getKey());
            }
        }
        // 对两个结果列表按玩家编号升序排序
        Collections.sort(ans.get(0));
        Collections.sort(ans.get(1));
        return ans;
    }
}