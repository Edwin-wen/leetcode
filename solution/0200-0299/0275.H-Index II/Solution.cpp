// clang-format off
// ============================================================================
// 275. H 指数 II - 方法一：二分查找
//
// 【题目描述】
// 给你一个整数数组 citations ，其中 citations[i] 表示研究者的第 i 篇论文被引用的次数，citations 已经按照 非降序排列 。计算并返回该研究者的 h 指数。
//
// h 指数的定义：h 代表“高引用次数”（high citations），给定研究者至少发表了 h 篇论文，且每篇论文至少被引用了 h 次的最大的 h 值。
//
// 请你设计并实现对数时间复杂度的算法解决此问题。
//
// 示例 1：
//
// 输入：citations = [0,1,3,5,6]
// 输出：3
// 解释：给定数组表示研究者总共有 5 篇论文，每篇论文相应的被引用了 0, 1, 3, 5, 6 次。
// 由于研究者有3篇论文每篇 至少 被引用了 3 次，其余两篇论文每篇被引用 不多于 3 次，所以她的 h 指数是 3 。
//
// 示例 2：
//
// 输入：citations = [1,2,100]
// 输出：2
//
// 提示：
//
// - n == citations.length
//
// - 1 <= n <= 10^5
//
// - 0 <= citations[i] <= 1000
//
// - citations 按 升序排列
//
// 【算法思路】
// 数组 citations 已经按非降序排列。如果存在合法的 H 指数 h（0 <= h <= n），意味着倒数第 h 篇论文（即下标 n - h）及其之后的共 h 篇论文引用次数都 >= h。
// 由于「h 可行」对 h 具有单调性，可以在 [0, n] 范围内对 h 二分查找最大可行值：取上中位数 mid = (left + right + 1) >> 1，若 citations[n - mid] >= mid 说明 mid 可行，令 left = mid；否则令 right = mid - 1。
// （等价地，也可以直接对分界下标 mid 二分寻找首个满足 citations[mid] >= n - mid 的位置，最终结果为 n - left。）
//
// 【图示推演】
// 以 citations = [0, 1, 3, 5, 6]（n = 5）为例，对 h ∈ [0, 5] 二分：
//   left=0, right=5 -> mid=3: citations[5-3]=citations[2]=3 >= 3 => left=3
//   left=3, right=5 -> mid=4: citations[5-4]=citations[1]=1 < 4  => right=3
//   left == right == 3 结束 => 返回 3
//
// 【复杂度分析】
// 时间复杂度：O(log n)，二分查找每次将区间减半，其中 n 为数组长度。
// 空间复杂度：O(1)，仅使用常数个指针变量。
// ============================================================================
// clang-format on

class Solution {
public:
    int hIndex(vector<int>& citations) {
        int n = citations.size();
        int left = 0, right = n;
        while (left < right) {
            // 取上中位数防止 left = mid 时死循环
            int mid = (left + right + 1) >> 1;
            // 升序数组倒数第 mid 篇引用 >= mid，说明至少 mid 篇达标
            if (citations[n - mid] >= mid)
                left = mid;
            else
                right = mid - 1;
        }
        return left;
    }
};