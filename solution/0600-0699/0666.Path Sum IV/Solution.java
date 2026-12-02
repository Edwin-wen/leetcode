// clang-format off
// ============================================================================
// 666. 路径总和 IV - 方法一：编码映射 + DFS
//
// 【算法思路】
// 每个三位整数 num 的百位是深度 d ∈ [1, 4]，十位是该层满二叉树位置 p ∈ [1, 8]，个位是节点权值 v ∈ [0, 9]。
// 将 num / 10（即 d * 10 + p）作为唯一位置编码，num % 10 作为节点值存入哈希表 mp，从而无需显式构造指针树结构。
// 从根节点编码 11（第 1 层第 1 个）出发进行深度优先遍历，并携带从根到当前节点的路径累加和 t：对于编码为 node = d * 10 + p 的节点，其左、右子节点的编码分别为 l = (d + 1) * 10 + (2 * p - 1) 和 r = l + 1。
// 若左、右子节点编码均不在哈希表 mp 中，说明当前节点是叶子节点，将路径和 t 累加进全局答案 ans；否则向存在的子节点继续递归。
//
// 【图示推演】
// 示例：nums = [113, 215, 221]
// 建立映射 mp = {11: 3, 21: 5, 22: 1}
// dfs(11, 0): t = 3, 左右子编码 l=21, r=22 均存在
//   ├─ dfs(21, 3): t = 8, 左右子 31, 32 不存在 -> 叶子，ans += 8
//   └─ dfs(22, 3): t = 4, 左右子 33, 34 不存在 -> 叶子，ans += 4
// 最终返回 ans = 12
//
// 【复杂度分析】
// - 时间复杂度：O(n)，其中 n 为节点数（n <= 15），建表与 DFS 均访问每个节点一次。
// - 空间复杂度：O(n)，哈希表与递归栈均最多占用 O(n) 空间。
// ============================================================================
// clang-format on

class Solution {
    private int ans;
    private Map<Integer, Integer> mp;

    public int pathSum(int[] nums) {
        ans = 0;
        mp = new HashMap<>(nums.length);
        for (int num : nums) {
            // 用 d*10+p 编码唯一标识节点位置并映射其权值
            mp.put(num / 10, num % 10);
        }
        dfs(11, 0);
        return ans;
    }

    private void dfs(int node, int t) {
        if (!mp.containsKey(node)) {
            return;
        }
        t += mp.get(node);
        int d = node / 10, p = node % 10;
        // 依据堆位置公式计算左子 (d+1, 2p-1) 与右子 (d+1, 2p) 的编码
        int l = (d + 1) * 10 + (p * 2) - 1;
        int r = l + 1;
        // 不存在任何子节点即为叶子，把根到叶路径和累加至 ans
        if (!mp.containsKey(l) && !mp.containsKey(r)) {
            ans += t;
            return;
        }
        dfs(l, t);
        dfs(r, t);
    }
}