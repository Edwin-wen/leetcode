// clang-format off
// ============================================================================
// 440. 字典序的第K小数字 - 方法一：十叉字典树计数 + 贪心跳跃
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
public:
    int n;

    int findKthNumber(int n, int k) {
        this->n = n;
        // k 先减 1 表示当前指针 curr 已停留在第 1 个数「1」上，还需往后走 k 步
        --k;
        long long curr = 1;
        while (k) {
            int cnt = count(curr);
            // 若剩余步数不少于整棵子树节点数，则直接横向跨过整棵子树
            if (k >= cnt) {
                k -= cnt;
                ++curr;
            // 否则目标就在当前子树内部，向下一层最左孩子（curr * 10）移动 1 步
            } else {
                --k;
                curr *= 10;
            }
        }
        return (int) curr;
    }

    int count(long long curr) {
        long long next = curr + 1;
        int cnt = 0;
        while (curr <= n) {
            // 按层统计 [curr, next) 区间内不超过 n 的节点数目
            cnt += min(n - curr + 1, next - curr);
            next *= 10;
            curr *= 10;
        }
        return cnt;
    }
};