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

impl Solution {
    pub fn find_kth_number(n: i32, k: i32) -> i32 {
        fn count(mut curr: i64, n: i32) -> i32 {
            let mut next = curr + 1;
            let mut total = 0;
            let n = n as i64;
            // 用 i64 逐层统计 [curr, next) 区间在不超过 n 时的节点总数
            while curr <= n {
                total += std::cmp::min(n - curr + 1, next - curr);
                curr *= 10;
                next *= 10;
            }
            total as i32
        }

        let mut curr = 1;
        let mut k = k - 1;

        while k > 0 {
            let cnt = count(curr as i64, n);
            // 剩余步数足以跨越当前子树时，扣除整棵子树大小并右移前缀
            if k >= cnt {
                k -= cnt;
                curr += 1;
            // 目标在当前子树中，进入第一个子节点 curr * 10
            } else {
                k -= 1;
                curr *= 10;
            }
        }

        curr
    }
}
