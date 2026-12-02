// clang-format off
// ============================================================================
// 1014. 最佳观光组合 - 方法一：枚举
//
// 【算法思路】
// 观光组合得分公式为 values[i] + values[j] + i - j（要求 i < j），将其按下标拆分重组为 (values[i] + i) + (values[j] - j)。
// 当右端点 j 固定时，values[j] - j 是定值，因此只需知道所有满足 i < j 的左端点中 values[i] + i 的最大值 mx。
// 从左到右遍历 j，先用 mx + values[j] - j 更新最大得分 ans，再用 values[j] + j 更新 mx（作为后续更大下标的左端点候选）。
//
// 【图示推演】
// 以 values = [8, 1, 5, 2, 6] 为例：
// j=0: ans=max(0, 0+8-0)=8? 注意首元素前无 i，因 values[0]>=1 且 j=0 时 mx=0 得出 8
//      注：由题意 j>=1 才会与左侧配对；j=0 后 mx=8+0=8，后续 j>=1 必覆盖该初始值
// j=1: ans=max(8, 8+1-1)=8,   mx=max(8, 1+1)=8
// j=2: ans=max(8, 8+5-2)=11,  mx=max(8, 5+2)=8
// j=3: ans=max(11, 8+2-3)=11, mx=max(8, 2+3)=8
// j=4: ans=max(11, 8+6-4)=11, mx=max(8, 6+4)=10
// 最终返回最高得分 11。
//
// 【复杂度分析】
// 时间复杂度：O(n)，单次遍历数组即可完成计算。
// 空间复杂度：O(1)，仅使用两个变量维护最大左端点值与答案。
// ============================================================================
// clang-format on

class Solution {
public:
    int maxScoreSightseeingPair(vector<int>& values) {
        int ans = 0, mx = 0;
        for (int j = 0; j < values.size(); ++j) {
            // 固定右端点 j，用左侧最大 (values[i]+i) 与当前 (values[j]-j) 配对更新答案
            ans = max(ans, mx + values[j] - j);
            // 将当前下标 j 作为左端点候选，更新历史最大 values[i] + i
            mx = max(mx, values[j] + j);
        }
        return ans;
    }
};
