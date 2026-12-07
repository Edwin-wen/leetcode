// clang-format off
// ============================================================================
// 2513. 最小化两个数组中的最大值 - 方法一：二分答案 + 容斥原理
// 【题目描述】
// 给你两个数组 arr1 和 arr2 ，它们一开始都是空的。你需要往它们中添加正整数，使它们满足以下条件：
//
// - arr1 包含 uniqueCnt1 个 互不相同 的正整数，每个整数都 不能 被 divisor1 整除 。
//
// - arr2 包含 uniqueCnt2 个 互不相同 的正整数，每个整数都 不能 被 divisor2 整除 。
//
// - arr1 和 arr2 中的元素 互不相同 。
//
// 给你 divisor1 ，divisor2 ，uniqueCnt1 和 uniqueCnt2 ，请你返回两个数组中 最大元素 的 最小值 。
//
// 示例 1：
//
// 输入：divisor1 = 2, divisor2 = 7, uniqueCnt1 = 1, uniqueCnt2 = 3
// 输出：4
// 解释：
// 我们可以把前 4 个自然数划分到 arr1 和 arr2 中。
// arr1 = [1] 和 arr2 = [2,3,4] 。
// 可以看出两个数组都满足条件。
// 最大值是 4 ，所以返回 4 。
//
// 示例 2：
//
// 输入：divisor1 = 3, divisor2 = 5, uniqueCnt1 = 2, uniqueCnt2 = 1
// 输出：3
// 解释：
// arr1 = [1,2] 和 arr2 = [3] 满足所有条件。
// 最大值是 3 ，所以返回 3 。
//
// 示例 3：
//
// 输入：divisor1 = 2, divisor2 = 4, uniqueCnt1 = 8, uniqueCnt2 = 2
// 输出：15
// 解释：
// 最终数组为 arr1 = [1,3,5,7,9,11,13,15] 和 arr2 = [2,6] 。
// 上述方案是满足所有条件的最优解。
//
// 提示：
//
// - 2 <= divisor1, divisor2 <= 10^5
//
// - 1 <= uniqueCnt1, uniqueCnt2 < 10^9
//
// - 2 <= uniqueCnt1 + uniqueCnt2 <= 10^9
//
// 【算法思路】
// 若最大元素上界 x 可行，则任意大于 x 的上界也必然可行，因此可以对答案 x 进行二分查找。
// 在区间 [1, x] 内：不能被 divisor1 整除的数有 cnt1 = x - floor(x / divisor1) 个（可供 arr1 使用）；不能被 divisor2 整除的数有 cnt2 = x - floor(x / divisor2) 个（可供 arr2 使用）；不能同时被两者整除的数有 cnt = x - floor(x / lcm(divisor1, divisor2)) 个（可供 arr1 和 arr2 共同使用）。
// 由容斥原理（或霍尔定理），x 可行当且仅当 cnt1 >= uniqueCnt1、cnt2 >= uniqueCnt2 且 cnt >= uniqueCnt1 + uniqueCnt2。
// 【图示推演】
// 以 divisor1=2, divisor2=7, uniqueCnt1=1, uniqueCnt2=3 为例（lcm=14）：
//   验证 x=3：cnt1=2>=1, cnt2=3>=3, cnt=3 < 1+3=4 -> 不可行
//   验证 x=4：cnt1=2>=1, cnt2=4>=3, cnt=4 >= 4    -> 可行
//   二分收敛到最小可行值 x = 4。
// 【复杂度分析】
// 时间复杂度：O(log(uniqueCnt1 + uniqueCnt2))，二分次数约 34 次；空间复杂度：O(1)。
// ============================================================================
// clang-format on

class Solution {
    public int minimizeSet(int divisor1, int divisor2, int uniqueCnt1, int uniqueCnt2) {
        // 计算 divisor1 与 divisor2 的最小公倍数
        long divisor = lcm(divisor1, divisor2);
        long left = 1, right = 10000000000L;
        while (left < right) {
            long mid = (left + right) >> 1;
            // 计算 [1, mid] 中不能被 divisor1 整除的数的个数
            long cnt1 = mid / divisor1 * (divisor1 - 1) + mid % divisor1;
            long cnt2 = mid / divisor2 * (divisor2 - 1) + mid % divisor2;
            long cnt = mid / divisor * (divisor - 1) + mid % divisor;
            // 同时满足 arr1、arr2 各自容量及两数组合并总容量要求
            if (cnt1 >= uniqueCnt1 && cnt2 >= uniqueCnt2 && cnt >= uniqueCnt1 + uniqueCnt2) {
                right = mid;
            } else {
                left = mid + 1;
            }
        }
        return (int) left;
    }

    private long lcm(int a, int b) {
        return (long) a * b / gcd(a, b);
    }

    private int gcd(int a, int b) {
        return b == 0 ? a : gcd(b, a % b);
    }
}