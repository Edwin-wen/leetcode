// clang-format off
// ============================================================================
// 1719. 重构一棵树的方案数 - 方法一：按度数排序 + 父节点合法性校验
//
// 【算法思路】
// 在有根树中，任意节点 x 的邻接集合 v[x]（含自身）必为其父节点 y 的邻接集合 v[y]（含自身）的子集，因此必有 deg(y) >= deg(x)。
// 将所有出现过的节点按度数升序排列；对每个节点 x，在其右侧（度数不小于 x）寻找第一个与 x 相邻的节点 y 作为其父节点。
// 校验 v[x] 中所有节点是否都与 y 相邻：若存在不相邻则无法成树返回 0；若无父节点的根节点数 > 1 也返回 0；若存在父子度数相等（deg(x) == deg(y)），二者可互换，方案数 > 1 返回 2，否则唯一返回 1。
//
// 【图示推演】
// 例：pairs = [[1,2], [2,3], [1,3]]
//   各点度数：deg(1)=2, deg(2)=2, deg(3)=2，排序后 nodes = [1, 2, 3]
//   x=1 -> 右侧首个邻接点 y=2，deg(1)==deg(2) 标记 equal=true，校验 v[1]⊆v[2] 通过
//   x=2 -> 右侧首个邻接点 y=3，deg(2)==deg(3) 标记 equal=true，校验 v[2]⊆v[3] 通过
//   x=3 -> 右侧无邻接点，作为根 root=1
//   最终 root == 1 且 equal == true -> 返回 2（存在多种重构方案）
//
// 【复杂度分析】
// - 时间复杂度：O(m + n^2)，其中 n 为节点数（<= 500），m 为 pairs 长度，校验每个节点的邻接集合总计 O(m) 次查表。
// - 空间复杂度：O(V^2)，其中 V = 510，用于存储邻接矩阵 g 与邻接表 v。
// ============================================================================
// clang-format on

class Solution {
    public int checkWays(int[][] pairs) {
        boolean[][] g = new boolean[510][510];
        List<Integer>[] v = new List[510];
        Arrays.setAll(v, k -> new ArrayList<>());
        for (int[] p : pairs) {
            int x = p[0], y = p[1];
            g[x][y] = true;
            g[y][x] = true;
            v[x].add(y);
            v[y].add(x);
        }
        List<Integer> nodes = new ArrayList<>();
        for (int i = 0; i < 510; ++i) {
            if (!v[i].isEmpty()) {
                nodes.add(i);
                // 标记自身连通，便于后续统一做子集校验
                g[i][i] = true;
            }
        }
        // 按节点度数升序排列
        nodes.sort(Comparator.comparingInt(a -> v[a].size()));
        boolean equal = false;
        int root = 0;
        for (int i = 0; i < nodes.size(); ++i) {
            int x = nodes.get(i);
            int j = i + 1;
            // 在右侧寻找首个与 x 相邻的节点作为候选父节点 y
            for (; j < nodes.size() && !g[x][nodes.get(j)]; ++j)
                ;
            if (j < nodes.size()) {
                int y = nodes.get(j);
                // 父子度数相等则两者可互换，标记多解
                if (v[x].size() == v[y].size()) {
                    equal = true;
                }
                for (int z : v[x]) {
                    // 校验 x 的所有邻居是否也与父节点 y 相邻
                    if (!g[y][z]) {
                        return 0;
                    }
                }
            } else {
                ++root;
            }
        }
        if (root > 1) {
            return 0;
        }
        return equal ? 2 : 1;
    }
}