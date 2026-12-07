// clang-format off
// ============================================================================
// 440. 字典序的第K小数字 - 方法一：十叉字典树计数 + 贪心跳跃
//
// 【题目描述】
// 给定整数 n 和 k，返回 [1, n] 中字典序第 k 小的数字。
//
// 示例 1:
//
// 输入: n = 13, k = 2
// 输出: 10
// 解释: 字典序的排列是 [1, 10, 11, 12, 13, 2, 3, 4, 5, 6, 7, 8, 9]，所以第二小的数字是 10。
//
// 示例 2:
//
// 输入: n = 1, k = 1
// 输出: 1
//
// 提示:
//
// - 1 <= k <= n <= 10^9
//
// 【算法思路】
// 将 [1, n] 中的所有数字按字典序组织为一棵十叉字典树（Trie），节点 curr 的子节点为 10*curr ~ 10*curr + 9（均不超过 n）。
// 定义 count(curr) 计算以 curr 为前缀且 <= n 的所有整数总个数：令 next = curr + 1，逐层将区间 [curr, next) 乘以 10，每层对闭区间 [1, n] 贡献 min(n - curr + 1, next - curr) 个节点。
// 初始化 curr = 1 且将 k 减 1（扣除起点 1 本身）：若 k >= count(curr)，说明第 k 小不在当前子树，整体跳过并令 k -= count(curr)、curr += 1；否则说明目标在子树内，下沉至第一个孩子 curr *= 10 且 k -= 1。
//
// 【图示推演】
// 以 n = 13, k = 2 为例（先 k-- 变为 1，curr = 1）：
//   十叉树子树 1 包含: 1, 10, 11, 12, 13 -> count(1):
//     层1 [1, 2)  ∩ [1, 13] -> min(13, 1) = 1
//     层2 [10,20) ∩ [1, 13] -> min(4, 10) = 4 -> count(1) = 5
//   因 k=1 < count(1)=5，下沉到子树内部: curr = 1*10 = 10, k = 1 - 1 = 0 -> 返回 10
//
// 【复杂度分析】
// 时间复杂度：O((log10 n)^2)，树高为 O(log10 n)，每层横向至多走 9 步、每次 count 耗时 O(log10 n)。
// 空间复杂度：O(1)，仅使用常数个整型变量。
// ============================================================================
// clang-format on

class Solution {
    private int n;

    public int findKthNumber(int n, int k) {
        this.n = n;
        long curr = 1;
        // 初始 curr=1 已占用第 1 位，还需前进 k - 1 步
        --k;
        while (k > 0) {
            int cnt = count(curr);
            // 子树节点总数不足以覆盖 k 步时，整棵跳过并切换到下一兄弟前缀
            if (k >= cnt) {
                k -= cnt;
                ++curr;
            // 否则进入子树内部，步数减 1 并乘以 10
            } else {
                --k;
                curr *= 10;
            }
        }
        return (int) curr;
    }

    public int count(long curr) {
        long next = curr + 1;
        long cnt = 0;
        while (curr <= n) {
            // 使用 long 防止 curr*10 / next*10 溢出，计算每层落入 n 内的节点数
            cnt += Math.min(n - curr + 1, next - curr);
            next *= 10;
            curr *= 10;
        }
        return (int) cnt;
    }
}