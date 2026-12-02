// clang-format off
// ============================================================================
// 2343. 裁剪数字后查询第 K 小的数字 - 方法一：模拟 + 排序
// 【算法思路】
// 对于每次查询 [k, trim]，截取 nums 中每个字符串最右侧长度为 trim 的后缀，并与原下标 j 组成二元组 (后缀, j)。
// 由于所有后缀长度相等，直接按字符串字典序升序排序即等价于按数值大小升序排序（自动兼容前导 0），相等时按原下标 j 升序排列。
// 排序后取第 k - 1 个二元组对应的原下标存入答案数组即可。
// 【图示推演】
// nums = [「102」, 「473」, 「251」, 「814」], query = [4, 2]
// 截取后 2 位带下标: [(「02」,0), (「73」,1), (「51」,2), (「14」,3)]
// 排序后: [(「02」,0), (「14」,3), (「51」,2), (「73」,1)] -> 第 4 小下标为 1
// 【复杂度分析】
// 时间复杂度：O(m * n * s * log n)，m 为查询数，n 为数组长度，s 为字符串长度。
// 空间复杂度：O(n * s)，每次查询构造裁剪后的二元组数组。
// ============================================================================
// clang-format on

class Solution {
public:
    vector<int> smallestTrimmedNumbers(vector<string>& nums, vector<vector<int>>& queries) {
        int n = nums.size();
        vector<pair<string, int>> t(n);
        vector<int> ans;
        for (auto& q : queries) {
            int k = q[0], trim = q[1];
            for (int j = 0; j < n; ++j) {
                // 截取最右侧 trim 位后缀并绑定原始下标 j
                t[j] = {nums[j].substr(nums[j].size() - trim), j};
            }
            // 等长数字串字典序即数值序，pair 默认先比后缀再比下标
            sort(t.begin(), t.end());
            // 取第 k 小元素对应的原始下标
            ans.push_back(t[k - 1].second);
        }
        return ans;
    }
};