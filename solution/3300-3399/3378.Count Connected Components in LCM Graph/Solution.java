// clang-format off
// ============================================================================
// 3378. 统计最小公倍数图中的连通块数目 - 方法一：倍数枚举 + 并查集
// 【题目描述】
// 给你一个长度为 n 的整数数组 nums 和一个 正 整数 threshold 。
//
// 有一张 n 个节点的图，其中第 i 个节点的值为 nums[i] 。如果两个节点对应的值满足 lcm(nums[i], nums[j]) <= threshold ，那么这两个节点在图中有一条 无向 边连接。
//
// 请你返回这张图中 连通块 的数目。
//
// 一个 连通块 指的是一张图中的一个子图，子图中任意两个节点都存在路径相连，且子图中没有任何一个节点与子图以外的任何节点有边相连。
//
// lcm(a, b) 的意思是 a 和 b 的 最小公倍数 。
//
// 示例 1：
//
// 输入：nums = [2,4,8,3,9], threshold = 5
//
// 输出：4
//
// 解释：
//
// [图示见题面]
//
// 四个连通块分别为 (2, 4) ，(3) ，(8) ，(9) 。
//
// 示例 2：
//
// 输入：nums = [2,4,8,3,9,12], threshold = 10
//
// 输出：2
//
// 解释：
//
// [图示见题面]
//
// 两个连通块分别为 (2, 3, 4, 8, 9) 和 (12) 。
//
// 提示：
//
// - 1 <= nums.length <= 10^5
//
// - 1 <= nums[i] <= 10^9
//
// - nums 中所有元素互不相同。
//
// - 1 <= threshold <= 2 * 10^5
//
// 【算法思路】
// 若两数 a, b 满足 lcm(a, b) <= threshold，则它们的公倍数 m = lcm(a, b) 也在 [1, threshold] 范围内。因此无需两两枚举数对，只需将数组中每个不超过 threshold 的数 num 与其所有倍数 j = num, 2*num, ... <= threshold 在并查集中合并。
// 所有大于 threshold 的数无法与任何其他数连边，各自独立成为一个连通块；最后统计所有元素在并查集中的不同根节点数（大于 threshold 的数直接计入）即可。
// 【图示推演】
// 示例: nums = [2, 4, 8, 3, 9], threshold = 5
// num=2: 合并 (2, 2), (2, 4)
// num=4: 合并 (4, 4); num=3: 合并 (3, 3)
// num=8, 9 > 5: 各自独立成块
// 最终不同连通块: {2, 4}, {3}, {8}, {9} -> 返回 4
// 【复杂度分析】
// 时间复杂度：O((n + threshold * log(threshold)) * alpha(threshold))，调和级数枚举倍数。空间复杂度：O(threshold)。
// ============================================================================
// clang-format on

class DSU {
    private Map<Integer, Integer> parent;
    private Map<Integer, Integer> rank;

    public DSU(int n) {
        parent = new HashMap<>();
        rank = new HashMap<>();
        for (int i = 0; i <= n; i++) {
            parent.put(i, i);
            rank.put(i, 0);
        }
    }

    public void makeSet(int v) {
        parent.put(v, v);
        rank.put(v, 1);
    }

    // 带路径压缩的并查集 find 操作
    public int find(int x) {
        if (parent.get(x) != x) {
            parent.put(x, find(parent.get(x)));
        }
        return parent.get(x);
    }

    public void unionSet(int u, int v) {
        u = find(u);
        v = find(v);
        if (u != v) {
            if (rank.get(u) < rank.get(v)) {
                int temp = u;
                u = v;
                v = temp;
            }
            parent.put(v, u);
            if (rank.get(u).equals(rank.get(v))) {
                rank.put(u, rank.get(u) + 1);
            }
        }
    }
}

class Solution {
    public int countComponents(int[] nums, int threshold) {
        DSU dsu = new DSU(threshold);

        for (int num : nums) {
            // 将 num 与其不超过 threshold 的所有倍数在并查集中合并
            for (int j = num; j <= threshold; j += num) {
                dsu.unionSet(num, j);
            }
        }

        Set<Integer> uniqueParents = new HashSet<>();
        for (int num : nums) {
            // 大于 threshold 的数各自成块，其余数按根节点去重
            if (num > threshold) {
                uniqueParents.add(num);
            } else {
                uniqueParents.add(dsu.find(num));
            }
        }

        return uniqueParents.size();
    }
}
