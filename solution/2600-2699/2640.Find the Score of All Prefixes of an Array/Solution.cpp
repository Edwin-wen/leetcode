// clang-format off
// ============================================================================
// 2640. 一个数组所有前缀的分数 - 方法一：前缀最大值 + 前缀和
// 【算法思路】
// 第 i 个位置的转换值为 conver[i] = nums[i] + max(nums[0..i])，前缀分数 ans[i] 即为 conver[0..i] 的前缀和。
// 一次遍历数组，用变量 mx 动态维护前缀最大值，则当前转换值为 nums[i] + mx，累加前一项分数 ans[i - 1] 即得 ans[i]（需用 64 位整数防溢出）。
// 【图示推演】
// 以 nums = [2, 3, 7, 5, 10] 为例：
//   i=0: mx=2,  conver=2+2=4,   ans[0]=4
//   i=1: mx=3,  conver=3+3=6,   ans[1]=4+6=10
//   i=2: mx=7,  conver=7+7=14,  ans[2]=10+14=24
//   i=3: mx=7,  conver=5+7=12,  ans[3]=24+12=36 → i=4: mx=10, ans[4]=56
// 【复杂度分析】
// 时间复杂度：O(n)，n 为数组长度，单次线性遍历完成计算。
// 空间复杂度：O(1)，除返回结果数组 ans 外仅使用常数级辅助变量。
// ============================================================================
// clang-format on

class Solution {
public:
    vector<long long> findPrefixScore(vector<int>& nums) {
        int n = nums.size();
        vector<long long> ans(n);
        int mx = 0;
        for (int i = 0; i < n; ++i) {
            // 维护前缀 nums[0..i] 的最大值
            mx = max(mx, nums[i]);
            // 当前转换值 nums[i]+mx 加上上一前缀分数，得到 ans[i]
            ans[i] = nums[i] + mx + (i == 0 ? 0 : ans[i - 1]);
        }
        return ans;
    }
};