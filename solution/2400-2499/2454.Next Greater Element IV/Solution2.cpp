// clang-format off
// ============================================================================
// 2454. 下一个更大元素 IV - 方法二：双单调栈
//
// 【题目描述】
// 给你一个下标从 0 开始的非负整数数组 nums 。对于 nums 中每一个整数，你必须找到对应元素的 第二大 整数。
//
// 如果 nums[j] 满足以下条件，那么我们称它为 nums[i] 的 第二大 整数：
//
// - j > i
//
// - nums[j] > nums[i]
//
// - 恰好存在 一个 k 满足 i < k < j 且 nums[k] > nums[i] 。
//
// 如果不存在 nums[j] ，那么第二大整数为 -1 。
//
// - 比方说，数组 [1, 2, 4, 3] 中，1 的第二大整数是 4 ，2 的第二大整数是 3 ，3 和 4 的第二大整数是 -1 。
//
// 请你返回一个整数数组 answer ，其中 answer[i]是 nums[i] 的第二大整数。
//
// 示例 1：
//
// 输入：nums = [2,4,0,9,6]
// 输出：[9,6,6,-1,-1]
// 解释：
// 下标为 0 处：2 的右边，4 是大于 2 的第一个整数，9 是第二个大于 2 的整数。
// 下标为 1 处：4 的右边，9 是大于 4 的第一个整数，6 是第二个大于 4 的整数。
// 下标为 2 处：0 的右边，9 是大于 0 的第一个整数，6 是第二个大于 0 的整数。
// 下标为 3 处：右边不存在大于 9 的整数，所以第二大整数为 -1 。
// 下标为 4 处：右边不存在大于 6 的整数，所以第二大整数为 -1 。
// 所以我们返回 [9,6,6,-1,-1] 。
//
// 示例 2：
//
// 输入：nums = [3,3]
// 输出：[-1,-1]
// 解释：
// 由于每个数右边都没有更大的数，所以我们返回 [-1,-1] 。
//
// 提示：
//
// - 1 <= nums.length <= 10^5
//
// - 0 <= nums[i] <= 10^9
//
// 【算法思路】
// 维护两个单调递减栈（存储 (值, 下标)）：stackOne 存放尚未遇到第一个更大元素的元素，stackTwo 存放已遇到第一个更大元素、正在等待第二个更大元素的元素。
// 从左到右遍历 nums[i]：首先不断弹出 stackTwo 中值小于 nums[i] 的栈顶，将其答案记为 nums[i]；接着将 stackOne 中值小于 nums[i] 的栈顶弹出并暂存至 transporter。
// 最后将 transporter 逆序压入 stackTwo（保持原相对顺序从而维持单调递减性），再将当前元素压入 stackOne。
//
// 【图示推演】
// 示例：nums = [2, 4, 0, 9, 6]
// i=0(2): stk1=[(2,0)], stk2=[]
// i=1(4): 4>2 弹出 stk1 -> 转入 stk2=[(2,0)]; stk1=[(4,1)]
// i=2(0): stk1=[(4,1),(0,2)], stk2=[(2,0)]
// i=3(9): 9 弹出 stk2 -> ans[0]=9; 9 弹出 stk1 -> 转入 stk2=[(4,1),(0,2)]; stk1=[(9,3)]
// i=4(6): 6 弹出 stk2 中 (0,2) 与 (4,1) -> ans[2]=6, ans[1]=6
//
// 【复杂度分析】
// - 时间复杂度：O(n)，每个元素至多在两个栈中各入栈、出栈一次。
// - 空间复杂度：O(n)，双栈及中转数组最多共存储 n 个元素。
// ============================================================================
// clang-format on

class Solution {
public:
    vector<int> secondGreaterElement(vector<int>& nums) {
        vector<int> secondNextGreater(nums.size(), -1);

        // Decreasing monotonic stacks: {num, idx}.
        stack<pair<int, int>> stackOne, stackTwo;

        vector<pair<int, int>> transporter; // Format: {num, idx}.

        for (int idx = 0; idx < nums.size(); idx++) {
            int num = nums[idx];

            // 二号栈中小于 num 的元素已找到第二个更大元素，出栈并记录答案
            while (!stackTwo.empty() && stackTwo.top().first < num) {
                int pastIdx = stackTwo.top().second;
                secondNextGreater[pastIdx] = num;
                stackTwo.pop();
            }

            // 一号栈中小于 num 的元素遇到第一个更大元素，暂存至中转数组
            while (!stackOne.empty() && stackOne.top().first < num) {
                transporter.push_back(stackOne.top()); // Keep decreasing monotonicity.
                stackOne.pop();
            }

            // 逆序压入二号栈以保持二号栈的单调递减性质
            while (!transporter.empty()) {
                stackTwo.push(transporter.back());
                transporter.pop_back();
            }

            stackOne.push({num, idx});
        }

        return secondNextGreater;
    }
};