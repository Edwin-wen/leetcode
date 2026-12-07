// clang-format off
// ============================================================================
// 3309. 连接二进制表示可形成的最大数值 - 方法一：枚举
// 【算法思路】
// 数组 nums 长度固定为 3，所有排列顺序仅有 3! = 6 种，可以直接枚举全部 6 种排列。
// 对每种排列将 3 个数转为无前导零的二进制表示并依次拼接，再解析为十进制整数，取 6 种结果中的最大值。
// 【图示推演】
// nums = [1, 2, 3] -> 二进制分别为 「1」, 「10」, 「11」
// 排列 [3, 1, 2]: 「11」 + 「1」 + 「10」 = 「11110」_2 = 30
// 排列 [3, 2, 1]: 「11」 + 「10」 + 「1」 = 「11101」_2 = 29
// 枚举全部 6 种排列，最大值为 30
// 【复杂度分析】
// 时间复杂度：O(log M)，其中 M = max(nums)，固定枚举 6 种排列。
// 空间复杂度：O(log M)，用于存储二进制位串。
// ============================================================================
// clang-format on

class Solution {
public:
    int maxGoodNumber(vector<int>& nums) {
        int ans = 0;
        auto f = [&](vector<int>& nums) {
            int res = 0;
            vector<int> t;
            for (int x : nums) {
                // 提取每个数的二进制位（逆序存入 t）
                for (; x; x >>= 1) {
                    t.push_back(x & 1);
                }
            }
            while (t.size()) {
                // 从栈顶还原拼接后的二进制数对应的十进制值
                res = res * 2 + t.back();
                t.pop_back();
            }
            return res;
        };
        for (int i = 0; i < 6; ++i) {
            ans = max(ans, f(nums));
            // 通过 next_permutation 枚举全部 6 种排列并取最大值
            next_permutation(nums.begin(), nums.end());
        }
        return ans;
    }
};
