// ============================================================================
// 2192. 有向无环图中一个节点的所有祖先 - 方法一：BFS
// 【算法思路】
// 根据 edges 构建有向图的邻接表 g。由于结果要求每个节点的祖先列表按升序排列，可以从 0 到 n - 1 依次枚举每个节点 s 作为祖先起点。
// 对每个起点 s 做一次图遍历（BFS），将 s 加入所有从 s 出发可达的后代节点 j 的祖先列表 ans[j] 中，并用 vis 数组避免重复访问。因为 s 是从小到大枚举的，ans[j] 天然保持升序且无重复。
// 【图示推演】
// 以边集 [[0,3],[1,3],[3,5]] 为例：
// 枚举 s=0: BFS 可达 3, 5 -> ans[3]=[0], ans[5]=[0]
// 枚举 s=1: BFS 可达 3, 5 -> ans[3]=[0,1], ans[5]=[0,1]
// 枚举 s=3: BFS 可达 5    -> ans[5]=[0,1,3]
// 所有祖先列表自然升序，无需额外排序去重
// 【复杂度分析】
// 时间复杂度：O(n * (n + m))，其中 n 为节点数，m 为边数，共执行 n 次 BFS。
// 空间复杂度：O(n + m)，用于邻接表、队列与访问标记数组（不计答案数组空间）。
// ============================================================================

public class Solution {
    private int n;
    private List<int>[] g;
    private IList<IList<int>> ans;

    public IList<IList<int>> GetAncestors(int n, int[][] edges) {
        g = new List<int>[n];
        this.n = n;
        for (int i = 0; i < n; i++) {
            g[i] = new List<int>();
        }
        foreach (var e in edges) {
            // 构建有向图邻接表 g
            g[e[0]].Add(e[1]);
        }
        ans = new List<IList<int>>();
        for (int i = 0; i < n; ++i) {
            ans.Add(new List<int>());
        }
        // 从小到大枚举每个节点作为祖先起点执行 BFS
        for (int i = 0; i < n; ++i) {
            BFS(i);
        }
        return ans;
    }

    private void BFS(int s) {
        Queue<int> q = new Queue<int>();
        q.Enqueue(s);
        bool[] vis = new bool[n];
        vis[s] = true;
        while (q.Count > 0) {
            int i = q.Dequeue();
            foreach (int j in g[i]) {
                // 用 vis 数组去重，避免同一后代重复记录祖先 s
                if (!vis[j]) {
                    vis[j] = true;
                    q.Enqueue(j);
                    // 将起点 s 追加到后代节点 j 的祖先列表
                    ans[j].Add(s);
                }
            }
        }
    }
}