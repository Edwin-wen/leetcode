// clang-format off
// ============================================================================
// 2477. 到达首都的最少油耗 - 方法一：贪心 + DFS
// 【算法思路】
// 所有代表最终都向首都（节点 0）汇合，为了使总油耗最少，贪心策略是让每个子树内的代表尽量先汇聚到子树根节点再拼车向上行驶。
// 从根节点 0 开始自底向上进行 DFS，统计以每个节点 a 为根的子树人数 sz（初始为 1，包含自身）。
// 对于节点 a 的每个子节点 b，设其子树人数为 t，这 t 个人通过边 (b, a) 向上移动至少需要 ceil(t / seats) 辆车（即消耗等量升数的汽油），将其累加到答案并将 t 汇入 sz。
// 【图示推演】
// 示例: roads = [[3,1],[3,2],[1,0],[0,4],[0,5],[4,6]], seats = 2
// 树形结构 (根 0): 0-1-3-2, 0-4-6, 0-5
//   2->3: t=1 -> ceil(1/2)=1; 3->1: t=2 -> ceil(2/2)=1; 1->0: t=3 -> ceil(3/2)=2
//   6->4: t=1 -> ceil(1/2)=1; 4->0: t=2 -> ceil(2/2)=1
//   5->0: t=1 -> ceil(1/2)=1
// 总油耗 = 1 + 1 + 2 + 1 + 1 + 1 = 7。
// 【复杂度分析】
// 时间复杂度：O(n)，其中 n 为城市数量，建图与一次 DFS 遍历均访问每个节点一次。
// 空间复杂度：O(n)，邻接表与递归调用栈占用 O(n) 空间。
// ============================================================================
// clang-format on

class Solution {
public:
    long long minimumFuelCost(vector<vector<int>>& roads, int seats) {
        int n = roads.size() + 1;
        vector<int> g[n];
        for (auto& e : roads) {
            int a = e[0], b = e[1];
            g[a].emplace_back(b);
            g[b].emplace_back(a);
        }
        long long ans = 0;
        function<int(int, int)> dfs = [&](int a, int fa) {
            int sz = 1;
            for (int b : g[a]) {
                if (b != fa) {
                    // 递归计算子节点 b 的子树总人数 t
                    int t = dfs(b, a);
                    // 子树 b 的 t 人拼车通过边 (b, a) 至少消耗 ceil(t/seats) 升油
                    ans += (t + seats - 1) / seats;
                    // 将子节点人数汇入当前节点子树人数
                    sz += t;
                }
            }
            return sz;
        };
        dfs(0, -1);
        return ans;
    }
};
