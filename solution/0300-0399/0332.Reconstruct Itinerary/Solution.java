// clang-format off
// ============================================================================
// 332. 重新安排行程 - 方法一：Hierholzer 算法求欧拉路径
//
// 【题目描述】
// 给你一份航线列表 tickets ，其中 tickets[i] = [from_i, to_i] 表示飞机出发和降落的机场地点。请你对该行程进行重新规划排序。
//
// 所有这些机票都属于一个从 JFK（肯尼迪国际机场）出发的先生，所以该行程必须从 JFK 开始。如果存在多种有效的行程，请你按字典排序返回最小的行程组合。
//
// - 例如，行程 ["JFK", "LGA"] 与 ["JFK", "LGB"] 相比就更小，排序更靠前。
//
// 假定所有机票至少存在一种合理的行程。且所有的机票 必须都用一次 且 只能用一次。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：tickets = [["MUC","LHR"],["JFK","MUC"],["SFO","SJC"],["LHR","SFO"]]
// 输出：["JFK","MUC","LHR","SFO","SJC"]
//
// 示例 2：
//
// [图示见题面]
//
// 输入：tickets = [["JFK","SFO"],["JFK","ATL"],["SFO","ATL"],["ATL","JFK"],["ATL","SFO"]]
// 输出：["JFK","ATL","JFK","SFO","ATL","SFO"]
// 解释：另一种有效的行程是 ["JFK","SFO","ATL","JFK","ATL","SFO"] ，但是它字典排序更大更靠后。
//
// 提示：
//
// - 1
//
// - tickets[i].length == 2
//
// - from_i.length == 3
//
// - to_i.length == 3
//
// - from_i 和 to_i 由大写英文字母组成
//
// - from_i != to_i
//
// 【算法思路】
// 每张机票对应图中的一条有向边，必须全部使用且仅用一次，即求解从「JFK」出发的有向图欧拉路径。
// 为保证返回的行程字典序最小，先将机票按目的地字典序降序排列再依次插入邻接表，使每个机场的出边列表尾部始终存放字典序最小的下一站，便于 O(1) 弹出。
// 从「JFK」开始执行 Hierholzer 深度优先搜索：不断弹出并遍历当前机场的剩余最小出边，当某机场无剩余出边时（说明遇到死胡同或该分支已走完），再将该机场后序加入答案；最后将答案数组反转即得正序欧拉路径。
//
// 【图示推演】
// 以 tickets = [[JFK,SFO],[JFK,ATL],[SFO,ATL],[ATL,JFK],[ATL,SFO]] 为例：
//   逆序建图: JFK->[SFO, ATL], ATL->[SFO, JFK], SFO->[ATL]
//   dfs(JFK) 弹 ATL -> dfs(ATL) 弹 JFK -> dfs(JFK) 弹 SFO -> dfs(SFO) 弹 ATL -> dfs(ATL) 弹 SFO -> dfs(SFO) 无边写入 SFO
//   依次回溯后序写入: [SFO, ATL, SFO, JFK, ATL, JFK]
//   反转得到最小行程: [JFK, ATL, JFK, SFO, ATL, SFO]
//
// 【复杂度分析】
// 时间复杂度：O(m log m)，其中 m 为机票数量，排序耗时 O(m log m)，Hierholzer 遍历每条边一次耗时 O(m)。
// 空间复杂度：O(m)，用于存储邻接表与递归栈。
// ============================================================================
// clang-format on

class Solution {
    private Map<String, List<String>> g = new HashMap<>();
    private List<String> ans = new ArrayList<>();

    public List<String> findItinerary(List<List<String>> tickets) {
        // 按目的地字典序降序排列，以便列表末尾对应最小目的地
        Collections.sort(tickets, (a, b) -> b.get(1).compareTo(a.get(1)));
        for (List<String> ticket : tickets) {
            g.computeIfAbsent(ticket.get(0), k -> new ArrayList<>()).add(ticket.get(1));
        }
        dfs("JFK");
        // 反转后序收集的节点序列得到最终行程
        Collections.reverse(ans);
        return ans;
    }

    private void dfs(String f) {
        // 不断移除末尾最小出边进行 Hierholzer 深搜
        while (g.containsKey(f) && !g.get(f).isEmpty()) {
            String t = g.get(f).remove(g.get(f).size() - 1);
            dfs(t);
        }
        // 无剩余出边时将当前机场后序加入结果
        ans.add(f);
    }
}