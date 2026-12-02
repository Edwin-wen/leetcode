// ============================================================================
// 2359. 找到离给定两个节点最近的节点 - 方法一：BFS + 枚举公共点
//
// 【算法思路】
// 有向图中每个节点至多一条出边（边权均为 1），分别从 node1 和 node2 出发做一次 BFS，求出到达图中每个节点的最短距离数组 d1 和 d2（不可达记为无穷大）。
// 随后按编号从小到大枚举每个节点 i，计算 max(d1[i], d2[i])，仅在严格小于当前最优距离 d 时更新答案，从而自然保证并列时返回最小节点编号。
//
// 【图示推演】
// 示例：edges = [2, 2, 3, -1], node1 = 0, node2 = 1
// 1. 从 0 出发 BFS：d1 = [0, inf, 1, 2]
// 2. 从 1 出发 BFS：d2 = [inf, 0, 1, 2]
// 3. 枚举 i=0..3 的 max(d1[i], d2[i])：[inf, inf, 1, 2] -> 最小值在 i=2 处取得
//
// 【复杂度分析】
// 时间复杂度：O(n)，建图、两次 BFS 与一次线性扫描均为 O(n)。
// 空间复杂度：O(n)，用于存储邻接表、队列和两个距离数组。
// ============================================================================

class Solution {
    func closestMeetingNode(_ edges: [Int], _ node1: Int, _ node2: Int) -> Int {
        let n = edges.count
        var g = [[Int]](repeating: [], count: n)
        for i in 0..<n {
            if edges[i] != -1 {
                g[i].append(edges[i])
            }
        }
        let inf = 1 << 30

        // 使用数组队列执行 BFS 求单源最短距离
        func f(_ i: Int) -> [Int] {
            var dist = [Int](repeating: inf, count: n)
            dist[i] = 0
            var q = [i]
            var idx = 0
            while idx < q.count {
                let i = q[idx]
                idx += 1
                for j in g[i] {
                    // 首次到达节点 j 时更新距离并追加到队列
                    if dist[j] == inf {
                        dist[j] = dist[i] + 1
                        q.append(j)
                    }
                }
            }
            return dist
        }

        let d1 = f(node1)
        let d2 = f(node2)
        var ans = -1, d = inf
        for i in 0..<n {
            let t = max(d1[i], d2[i])
            // 遍历所有节点，取两距离较大值的最小者
            if t < d {
                d = t
                ans = i
            }
        }
        return ans
    }
}
