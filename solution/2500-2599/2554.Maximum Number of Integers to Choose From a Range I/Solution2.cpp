// clang-format off
// ============================================================================
// 2554. 从一个范围内选择最多整数 I - 方法二：贪心 + 二分查找
//
// 【题目描述】
// 给你一个整数数组 banned 和两个整数 n 和 maxSum 。你需要按照以下规则选择一些整数：
//
// - 被选择整数的范围是 [1, n] 。
//
// - 每个整数 至多 选择 一次 。
//
// - 被选择整数不能在数组 banned 中。
//
// - 被选择整数的和不超过 maxSum 。
//
// 请你返回按照上述规则 最多 可以选择的整数数目。
//
// 示例 1：
//
// 输入：banned = [1,6,5], n = 5, maxSum = 6
// 输出：2
// 解释：你可以选择整数 2 和 4 。
// 2 和 4 在范围 [1, 5] 内，且它们都不在 banned 中，它们的和是 6 ，没有超过 maxSum 。
//
// 示例 2：
//
// 输入：banned = [1,2,3,4,5,6,7], n = 8, maxSum = 1
// 输出：0
// 解释：按照上述规则无法选择任何整数。
//
// 示例 3：
//
// 输入：banned = [11], n = 7, maxSum = 50
// 输出：7
// 解释：你可以选择整数 1, 2, 3, 4, 5, 6 和 7 。
// 它们都在范围 [1, 7] 中，且都没出现在 banned 中，它们的和是 28 ，没有超过 maxSum 。
//
// 提示：
//
// - 1 <= banned.length <= 10^4
//
// - 1 <= banned[i], n <= 10^4
//
// - 1 <= maxSum <= 10^9
//
// 【算法思路】
// 将哨兵 0 与 n+1 加入 banned，过滤掉大于 n+1 的元素后去重并升序排序。
// 相邻两个禁选数 i 与 j 之间的开区间 [i+1, j-1] 全是连续可选整数，且优先从小到大选取最优。
// 在区间 [i+1, j-1] 内，前 mid 个数的等差数列和为 (i+1 + i+mid) * mid / 2，
// 通过二分查找求出当前剩余额度 maxSum 最多能取的个数 left，累加答案并扣减 maxSum 直到额度耗尽。
//
// 【图示推演】
// 以 banned = [1, 6, 5], n = 5, maxSum = 6 为例：
//   加哨兵并去重排序得 ban = [0, 1, 5, 6]
//   区间 (0, 1): 长度 0，取 0 个
//   区间 (1, 5) 即 [2, 3, 4]: 二分取前 2 个 (2+3=5 <= 6)，ans=2, maxSum=1
//   区间 (5, 6): 长度 0 -> 最终返回 2。
//
// 【复杂度分析】
// 时间复杂度：O(m log m + m log n)，其中 m 为 banned 长度，排序耗时 O(m log m)，每段二分耗时 O(log n)。
// 空间复杂度：O(m)，存储去重排序后的禁选数组。
// ============================================================================
// clang-format on

class Solution {
public:
    int maxCount(vector<int>& banned, int n, int maxSum) {
        banned.push_back(0);
        banned.push_back(n + 1);
        sort(banned.begin(), banned.end());
        // 对加入哨兵 0 与 n+1 的禁选数组去重并剔除越界元素
        banned.erase(unique(banned.begin(), banned.end()), banned.end());
        banned.erase(remove_if(banned.begin(), banned.end(), [&](int x) { return x > n + 1; }), banned.end());
        int ans = 0;
        for (int k = 1; k < banned.size(); ++k) {
            int i = banned[k - 1], j = banned[k];
            int left = 0, right = j - i - 1;
            while (left < right) {
                int mid = left + ((right - left + 1) / 2);
                // 二分检验当前连续段前 mid 个数的等差和是否不超过 maxSum
                if ((i + 1 + i + mid) * 1LL * mid / 2 <= maxSum) {
                    left = mid;
                } else {
                    right = mid - 1;
                }
            }
            ans += left;
            // 扣除本段已选整数之和，额度用尽则提前结束
            maxSum -= (i + 1 + i + left) * 1LL * left / 2;
            if (maxSum <= 0) {
                break;
            }
        }
        return ans;
    }
};