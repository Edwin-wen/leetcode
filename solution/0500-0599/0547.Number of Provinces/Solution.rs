// ============================================================================
// 547. 省份数量 - 方法一：深度优先搜索 (DFS)
//
// 【题目描述】
// 有 n 个城市，其中一些彼此相连，另一些没有相连。如果城市 a 与城市 b 直接相连，且城市 b 与城市 c 直接相连，那么城市 a 与城市 c 间接相连。
//
// 省份 是一组直接或间接相连的城市，组内不含其他没有相连的城市。
//
// 给你一个 n x n 的矩阵 isConnected ，其中 isConnected[i][j] = 1 表示第 i 个城市和第 j 个城市直接相连，而 isConnected[i][j] = 0 表示二者不直接相连。
//
// 返回矩阵中 省份 的数量。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：isConnected = [[1,1,0],[1,1,0],[0,0,1]]
// 输出：2
//
// 示例 2：
//
// [图示见题面]
//
// 输入：isConnected = [[1,0,0],[0,1,0],[0,0,1]]
// 输出：3
//
// 提示：
//
// - 1
//
// - n == isConnected.length
//
// - n == isConnected[i].length
//
// - isConnected[i][j] 为 1 或 0
//
// - isConnected[i][i] == 1
//
// - isConnected[i][j] == isConnected[j][i]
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

impl Solution {
    fn dfs(is_connected: &mut Vec<Vec<i32>>, vis: &mut Vec<bool>, i: usize) {
        // 将当前城市标记为已访问
        vis[i] = true;
        // 跳过已访问或不相连的城市，递归搜索连通城市
        for j in 0..is_connected.len() {
            if vis[j] || is_connected[i][j] == 0 {
                continue;
            }
            Self::dfs(is_connected, vis, j);
        }
    }

    pub fn find_circle_num(mut is_connected: Vec<Vec<i32>>) -> i32 {
        let n = is_connected.len();
        let mut vis = vec![false; n];
        let mut res = 0;
        for i in 0..n {
            // 已访问城市直接跳过；否则新增省份并深搜染完该连通块
            if vis[i] {
                continue;
            }
            res += 1;
            Self::dfs(&mut is_connected, &mut vis, i);
        }
        res
    }
}
