# ============================================================================
# 2513. 最小化两个数组中的最大值 - 方法一：二分答案 + 容斥原理
# 【算法思路】
# 若最大元素上界 x 可行，则任意大于 x 的上界也必然可行，因此可以对答案 x 进行二分查找。
# 在区间 [1, x] 内：不能被 divisor1 整除的数有 cnt1 = x - floor(x / divisor1) 个（可供 arr1 使用）；不能被 divisor2 整除的数有 cnt2 = x - floor(x / divisor2) 个（可供 arr2 使用）；不能同时被两者整除的数有 cnt = x - floor(x / lcm(divisor1, divisor2)) 个（可供 arr1 和 arr2 共同使用）。
# 由容斥原理（或霍尔定理），x 可行当且仅当 cnt1 >= uniqueCnt1、cnt2 >= uniqueCnt2 且 cnt >= uniqueCnt1 + uniqueCnt2。
# 【图示推演】
# 以 divisor1=2, divisor2=7, uniqueCnt1=1, uniqueCnt2=3 为例（lcm=14）：
#   验证 x=3：cnt1=2>=1, cnt2=3>=3, cnt=3 < 1+3=4 -> 不可行
#   验证 x=4：cnt1=2>=1, cnt2=4>=3, cnt=4 >= 4    -> 可行
#   二分收敛到最小可行值 x = 4。
# 【复杂度分析】
# 时间复杂度：O(log(uniqueCnt1 + uniqueCnt2))，二分次数约 34 次；空间复杂度：O(1)。
# ============================================================================

class Solution:
    def minimizeSet(
        self, divisor1: int, divisor2: int, uniqueCnt1: int, uniqueCnt2: int
    ) -> int:
        def f(x):
            # 计算 [1, x] 中不能被 divisor1 整除的数的个数
            cnt1 = x // divisor1 * (divisor1 - 1) + x % divisor1
            cnt2 = x // divisor2 * (divisor2 - 1) + x % divisor2
            cnt = x // divisor * (divisor - 1) + x % divisor
            # 检查上界 x 是否同时满足三个容斥容量条件
            return (
                cnt1 >= uniqueCnt1
                and cnt2 >= uniqueCnt2
                and cnt >= uniqueCnt1 + uniqueCnt2
            )

        divisor = lcm(divisor1, divisor2)
        # 二分查找满足条件的最小上界 x
        return bisect_left(range(10**10), True, key=f)
