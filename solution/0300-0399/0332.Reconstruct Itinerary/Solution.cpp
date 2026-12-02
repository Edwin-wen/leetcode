// clang-format off
// ============================================================================
// 332. 重新安排行程 - 方法一：Hierholzer 算法求欧拉路径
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
public:
    vector<string> findItinerary(vector<vector<string>>& tickets) {
        // 整体逆序排序，使邻接表尾部始终为字典序最小的目的地
        sort(tickets.rbegin(), tickets.rend());
        unordered_map<string, vector<string>> g;
        for (const auto& ticket : tickets) {
            g[ticket[0]].push_back(ticket[1]);
        }
        vector<string> ans;
        auto dfs = [&](this auto&& dfs, string& f) -> void {
            // 优先弹出字典序最小的有向边递归访问
            while (!g[f].empty()) {
                string t = g[f].back();
                g[f].pop_back();
                dfs(t);
            }
            // 后序将当前机场写入答案（先记录死胡同分支）
            ans.emplace_back(f);
        };
        string f = "JFK";
        dfs(f);
        // 反转后序遍历序列得到正序欧拉路径
        reverse(ans.begin(), ans.end());
        return ans;
    }
};
