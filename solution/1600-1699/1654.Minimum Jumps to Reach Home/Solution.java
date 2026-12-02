// clang-format off
// ============================================================================
// 1654. 到家的最少跳跃次数 - 方法一：BFS
//
// 【算法思路】
// 将跳蚤的状态表示为 (i, k)，其中 i 为当前位置，k 为方向标记（1 表示上一步往前跳，允许下一步往后跳；0 表示上一步往后跳，不能再连续往后跳）。
// 由于每步代价均为 1，使用 BFS 求从 (0, 1) 到位置 x 的最短路径；综合 a、b、x 及禁区上界，右边界取 6000 即可覆盖所有有效状态。
// 每次从队头扩展 (i + a, 1)，若 k == 1 则额外扩展 (i - b, 0)，过滤越界、禁区和已访问状态。
//
// 【图示推演】
// 示例：forbidden = [1,6,2,14,5,17,4], a = 16, b = 9, x = 7
//   步 0：队列 [(0, 1)]
//   步 1：0+16=16 合法 -> 队列 [(16, 1)]；0-9=-9 越界
//   步 2：16+16=32 -> (32, 1)；16-9=7 -> (7, 0)
//   出队 (7, 0) 命中 x = 7，返回最少步数 2
//
// 【复杂度分析】
// 时间复杂度：O(M)，其中 M = 6000 为状态位置上界，每个位置最多有 2 种方向状态。
// 空间复杂度：O(M)，队列、禁区集合与访问标记数组的空间。
// ============================================================================
// clang-format on

class Solution {
    public int minimumJumps(int[] forbidden, int a, int b, int x) {
        // 哈希集合记录禁止位置，支持 O(1) 查询
        Set<Integer> s = new HashSet<>();
        for (int v : forbidden) {
            s.add(v);
        }
        Deque<int[]> q = new ArrayDeque<>();
        q.offer(new int[] {0, 1});
        final int n = 6000;
        boolean[][] vis = new boolean[n][2];
        vis[0][1] = true;
        for (int ans = 0; !q.isEmpty(); ++ans) {
            for (int t = q.size(); t > 0; --t) {
                var p = q.poll();
                int i = p[0], k = p[1];
                if (i == x) {
                    return ans;
                }
                List<int[]> nxt = new ArrayList<>();
                // 添加前跳状态 (i + a, 1)
                nxt.add(new int[] {i + a, 1});
                if ((k & 1) == 1) {
                    // 上一步为前跳时，允许添加后跳状态 (i - b, 0)
                    nxt.add(new int[] {i - b, 0});
                }
                for (var e : nxt) {
                    int j = e[0];
                    k = e[1];
                    // 检查新状态在 [0, 6000) 内、不在禁区且未访问
                    if (j >= 0 && j < n && !s.contains(j) && !vis[j][k]) {
                        q.offer(new int[] {j, k});
                        vis[j][k] = true;
                    }
                }
            }
        }
        return -1;
    }
}