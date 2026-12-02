// clang-format off
// ============================================================================
// 967. 连续差相同的数字 - 方法一：深度优先搜索（DFS）
// 【算法思路】
// 结果数字长度为 n（n >= 2）且不能有前导零，因此最高位只能从 1 到 9 枚举。设边界值 boundary = 10^(n - 1)，当当前构造的数 x >= boundary 时，说明已凑齐 n 位，将其加入答案。
// 否则取出当前个位 last = x % 10，下一位只能是 last + k（若 < 10）或 last - k（若 >= 0 且 k != 0，避免 k == 0 时重复递归），通过 x * 10 + next 继续向低位 DFS。
// 【图示推演】
// 例：n = 3, k = 7，boundary = 100
// 从 i = 1 出发：1 -> 18 (1+7=8) -> 181 (8-7=1 >= 100，收入答案)
// 从 i = 2 出发：2 -> 29 -> 292；从 7, 8, 9 出发得 707, 818, 929
// 最终返回 [181, 292, 707, 818, 929]。
// 【复杂度分析】
// 时间复杂度：O(2^n)，每位最多分出 2 个分支。空间复杂度：O(n)，为递归栈深度（不计返回值）。
// ============================================================================
// clang-format on

class Solution {
    private List<Integer> ans = new ArrayList<>();
    private int boundary;
    private int k;

    public int[] numsSameConsecDiff(int n, int k) {
        this.k = k;
        boundary = (int) Math.pow(10, n - 1);
        for (int i = 1; i < 10; ++i) {
            dfs(i);
        }
        return ans.stream().mapToInt(i -> i).toArray();
    }

    private void dfs(int x) {
        // 构造满 n 位数时收入结果列表
        if (x >= boundary) {
            ans.add(x);
            return;
        }
        int last = x % 10;
        // 尝试下一位为 last + k
        if (last + k < 10) {
            dfs(x * 10 + last + k);
        }
        // k 不为 0 时尝试下一位为 last - k，避免重复分支
        if (k != 0 && last - k >= 0) {
            dfs(x * 10 + last - k);
        }
    }
}
