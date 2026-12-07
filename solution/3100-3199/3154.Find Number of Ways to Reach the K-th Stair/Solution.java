// clang-format off
// ============================================================================
// 3154. 到达第 K 级台阶的方案数 - 方法一：记忆化搜索
//
// 【算法思路】
// 向下操作不能连续使用且不能在 0 级使用，因此一旦当前位置 i > k + 1，后续无论怎么操作都无法再回到 k，直接剪枝返回 0。
// 定义状态 dfs(i, j, jump)：当前位于第 i 级台阶，j ∈ {0, 1} 标记上一步是否刚执行过向下操作，jump 为已执行向上跳跃的次数。
// 若 i == k 则先计入 1 种方案（允许后续继续操作再回到 k），再分别尝试合法的向下走一步与向上跳 2^jump 步，用哈希表记忆化状态。
//
// 【图示推演】
// 以 k = 0 为例，从状态 (i=1, j=0, jump=0) 出发：
//   dfs(1, 0, 0)
//    ├─ 向下 -> dfs(0, 1, 0) [命中 k=0，计 1]
//    │           └─ 上跳 2^0 -> dfs(1, 0, 1)
//    │                           ├─ 向下 -> dfs(0, 1, 1) [命中 k=0，计 1]
//    │                           └─ 上跳 2^1 -> dfs(3, 0, 2) [3 > k+1 剪枝返回 0]
//    └─ 上跳 2^0 -> dfs(2, 0, 1) [2 > k+1 剪枝返回 0]
//   总计 2 种方案。
//
// 【复杂度分析】
// 时间复杂度：O(log^2 k)，jump 最多为 O(log k)，每个 jump 对应的有效位置 i 最多 O(log k) 个。
// 空间复杂度：O(log^2 k)，用于哈希表记忆化存储状态与递归栈。
// ============================================================================
// clang-format on

class Solution {
    private Map<Long, Integer> f = new HashMap<>();
    private int k;

    public int waysToReachStair(int k) {
        this.k = k;
        return dfs(1, 0, 0);
    }

    private int dfs(int i, int j, int jump) {
        // 位置超过 k + 1 时无法再返回第 k 级，直接剪枝
        if (i > k + 1) {
            return 0;
        }
        // 将 (i, jump, j) 位运算压缩为 long 类型哈希键
        long key = ((long) i << 32) | jump << 1 | j;
        if (f.containsKey(key)) {
            return f.get(key);
        }
        int ans = i == k ? 1 : 0;
        if (i > 0 && j == 0) {
            ans += dfs(i - 1, 1, jump);
        }
        // 尝试向上跳跃 2^jump 级台阶，并令 jump 加 1
        ans += dfs(i + (1 << jump), 0, jump + 1);
        f.put(key, ans);
        return ans;
    }
}