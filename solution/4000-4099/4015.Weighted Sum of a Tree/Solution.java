// clang-format off
// ============================================================================
// 4015. 树的加权和 - 方法一：BFS
// 【算法思路】
// 将加权和拆分为 sum(nums[i] * (h - d_i + 1)) = h * sum(nums[i]) + sum(nums[i] * (1 - d_i))，从而无需先单独求树高 h。
// 建邻接表后从根节点 0 做按层 BFS：每层深度 d 递增，累加当前层节点的 nums[i] * (1 - d)；遍历结束时 d 即为树高 h，最后补加 d * sum(nums) 即可。
// 【图示推演】
// parent = [-1, 0, 0, 0, 2, 2], nums = [5, 2, 3, 1, 4, 6]
// d=1: 节点 [0] -> ans += 5*(1-1) = 0
// d=2: 节点 [1,2,3] -> ans += (2+3+1)*(1-2) = -6
// d=3: 节点 [4,5] -> ans += (4+6)*(1-3) = -20 (累计 -26)
// 树高 h = 3, sum(nums) = 21 -> 最终 ans = -26 + 3 * 21 = 37
// 【复杂度分析】
// 时间复杂度 O(n)，空间复杂度 O(n)，n 为节点数。
// ============================================================================
// clang-format on

class Solution {
    public long weightedSum(int[] parent, int[] nums) {
        int n = nums.length;

        List<Integer>[] g = new ArrayList[n];
        Arrays.setAll(g, e -> new ArrayList<>());

        for (int i = 1; i < n; i++) {
            // 建立父节点到子节点的有向邻接表
            g[parent[i]].add(i);
        }

        long ans = 0;

        List<Integer> q = new ArrayList<>();
        q.add(0);

        int d = 0;

        while (!q.isEmpty()) {
            d++;

            List<Integer> nq = new ArrayList<>();

            for (int i : q) {
                // 按拆解公式累加 nums[i] * (1 - d)
                ans += (long) nums[i] * (1 - d);
                nq.addAll(g[i]);
            }

            q = nq;
        }

        long sum = 0;
        for (int x : nums) {
            sum += x;
        }

        // BFS 结束时 d 即树高 h，补加 h * sum(nums)
        ans += (long) d * sum;

        return ans;
    }
}