// clang-format off
// ============================================================================
// 3864. 划分二进制字符串的最小费用 - 方法一：前缀和 + 分治递归
//
// 【算法思路】
// 预处理字符串中敏感元素「1」的前缀和数组 pre，从而在 O(1) 时间内得到任意区间 [l, r) 的敏感元素个数 x = pre[r] - pre[l]。
// 定义递归函数 dfs(l, r) 返回划分 [l, r) 的最小费用：先计算不拆分该段的费用（x > 0 时为 (r - l) * x * encCost，否则为 flatCost）；若区间长度 r - l 为偶数，再递归计算对半拆分后的费用 dfs(l, m) + dfs(m, r) 并取较小值。
// 由于每次拆分都将区间严格对半划分为两个互不重叠的子区间，整棵递归树的节点总数不超过 2n，无需记忆化即可线性完成。
//
// 【图示推演】
// 示例: s = 「1010」, encCost = 2, flatCost = 1, pre = [0, 1, 1, 2, 2]
//   dfs(0, 4) [「1010」, x=2]: 不拆 = 4*2*2 = 16; 拆分为 dfs(0,2) + dfs(2,4)
//     dfs(0, 2) [「10」, x=1]: 不拆 = 2*1*2 = 4; 拆分为 dfs(0,1) + dfs(1,2)
//       dfs(0, 1) [「1」, x=1]: 奇数长不拆 = 1*1*2 = 2
//       dfs(1, 2) [「0」, x=0]: 奇数长不拆 = flatCost = 1
//       -> dfs(0, 2) = min(4, 2 + 1) = 3
//     dfs(2, 4) [「10」, x=1]: 同理 = 3
//   -> dfs(0, 4) = min(16, 3 + 3) = 6
//
// 【复杂度分析】
// 时间复杂度：O(n)，前缀和预处理 O(n)，分治递归访问的互不重叠区间总数不超过 2n。
// 空间复杂度：O(n)，前缀和数组占用 O(n) 空间，递归栈深度为 O(log n)。
// ============================================================================
// clang-format on

class Solution {
    private int[] pre;
    private int encCost;
    private int flatCost;

    public long minCost(String s, int encCost, int flatCost) {
        int n = s.length();
        this.encCost = encCost;
        this.flatCost = flatCost;

        pre = new int[n + 1];
        // 预处理前缀和数组，快速查询任意区间敏感元素数量
        for (int i = 1; i <= n; ++i) {
            pre[i] = pre[i - 1] + (s.charAt(i - 1) - '0');
        }

        return dfs(0, n);
    }

    private long dfs(int l, int r) {
        // 计算 [l, r) 区间内敏感元素个数
        int x = pre[r] - pre[l];
        // 计算当前分段不拆分时的费用
        long res = x != 0 ? (long) (r - l) * x * encCost : flatCost;

        // 区间长度为偶数时尝试对半拆分并取更小费用
        if ((r - l) % 2 == 0) {
            int m = (l + r) >> 1;
            res = Math.min(res, dfs(l, m) + dfs(m, r));
        }

        return res;
    }
}
