// clang-format off
// ============================================================================
// 547. 省份数量 - 方法一：深度优先搜索 (DFS)
//
// 【算法思路】
// 将 n 个城市视作无向图的 n 个顶点，邻接矩阵 isConnected[i][j] == 1 表示城市 i 与 j 之间存在一条无向边，每个「省份」恰好对应图中的一个连通分量。
// 使用布尔数组 vis 记录每个城市是否已被访问；外层遍历城市 i = 0..n-1，每当遇到未访问城市 i，说明发现了一个新的省份，答案 ans 加 1。
// 随后从 i 出发执行 DFS，将所有与 i 直接或间接连通的城市全部标记为 vis = true，确保同一省份不会被重复计数。
//
// 【图示推演】
// 示例：isConnected = [[1,1,0], [1,1,0], [0,0,1]]（边 0-1，城市 2 孤立）
// i=0 (未访问): ans=1，dfs(0) 标记 vis[0]=true -> 发现边 0-1 -> dfs(1) 标记 vis[1]=true
// i=1 (已访问): 跳过
// i=2 (未访问): ans=2，dfs(2) 标记 vis[2]=true -> 最终返回 ans = 2
//
// 【复杂度分析】
// - 时间复杂度：O(n^2)，每个城市进入 DFS 一次，每次遍历邻接矩阵的一整行，总耗时 O(n^2)。
// - 空间复杂度：O(n)，访问标记数组 vis 与递归栈深度均为 O(n)。
// ============================================================================
// clang-format on

class Solution {
public:
    int findCircleNum(vector<vector<int>>& isConnected) {
        int n = isConnected.size();
        int ans = 0;
        bool vis[n];
        memset(vis, false, sizeof(vis));
        auto dfs = [&](this auto&& dfs, int i) -> void {
            // 标记当前城市已归入当前省份
            vis[i] = true;
            // 扫描所有与城市 i 相连且未访问的城市并继续深搜
            for (int j = 0; j < n; ++j) {
                if (!vis[j] && isConnected[i][j]) {
                    dfs(j);
                }
            }
        };
        for (int i = 0; i < n; ++i) {
            // 发现尚未归类的城市即新增一个省份并染遍其连通块
            if (!vis[i]) {
                dfs(i);
                ++ans;
            }
        }
        return ans;
    }
};
