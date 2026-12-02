# ============================================================================
# 2454. 下一个更大元素 IV - 方法二：双单调栈
#
# 【算法思路】
# 维护两个单调递减栈（存储 (值, 下标)）：stackOne 存放尚未遇到第一个更大元素的元素，stackTwo 存放已遇到第一个更大元素、正在等待第二个更大元素的元素。
# 从左到右遍历 nums[i]：首先不断弹出 stackTwo 中值小于 nums[i] 的栈顶，将其答案记为 nums[i]；接着将 stackOne 中值小于 nums[i] 的栈顶弹出并暂存至 transporter。
# 最后将 transporter 逆序压入 stackTwo（保持原相对顺序从而维持单调递减性），再将当前元素压入 stackOne。
#
# 【图示推演】
# 示例：nums = [2, 4, 0, 9, 6]
# i=0(2): stk1=[(2,0)], stk2=[]
# i=1(4): 4>2 弹出 stk1 -> 转入 stk2=[(2,0)]; stk1=[(4,1)]
# i=2(0): stk1=[(4,1),(0,2)], stk2=[(2,0)]
# i=3(9): 9 弹出 stk2 -> ans[0]=9; 9 弹出 stk1 -> 转入 stk2=[(4,1),(0,2)]; stk1=[(9,3)]
# i=4(6): 6 弹出 stk2 中 (0,2) 与 (4,1) -> ans[2]=6, ans[1]=6
#
# 【复杂度分析】
# - 时间复杂度：O(n)，每个元素至多在两个栈中各入栈、出栈一次。
# - 空间复杂度：O(n)，双栈及中转数组最多共存储 n 个元素。
# ============================================================================

class Solution:
    def secondGreaterElement(self, nums: list[int]) -> list[int]:
        second_next_greater = [-1] * len(nums)

        stack_1: list[tuple[int, int]] = []  # Decreasing monotonic stacks: (num, idx).
        stack_2: list[tuple[int, int]] = []

        # Transport tuples from stack 1 to stack 2.
        transporter: list[tuple[int, int]] = []

        for idx, num in enumerate(nums):
            # 二号栈栈顶小于 num 时，num 即为其第二个更大元素
            while stack_2 and stack_2[-1][0] < num:
                _, past_idx = stack_2.pop(-1)
                second_next_greater[past_idx] = num

            # 一号栈栈顶小于 num 时，弹出并暂存至中转列表
            while stack_1 and stack_1[-1][0] < num:
                transporter.append(stack_1.pop(-1))

            # 逆序倒入二号栈以维持单调递减性
            while transporter:
                stack_2.append(transporter.pop(-1))  # Ensure decreasing monotonicity.
            stack_1.append((num, idx))

        return second_next_greater
