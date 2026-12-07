// clang-format off
// ============================================================================
// 3289. 数字小镇中的捣蛋鬼 - 方法二：位运算（分组异或）
// 【算法思路】
// 将 nums 中全部 n + 2 个元素与 0..n - 1 全部异或，出现奇数次的仅剩那两个重复数 a 和 b，故总异或和 xx = a ^ b。
// 取 xx 中任意一个为 1 的二进制位 k（如最低位或最高位），说明 a 与 b 在第 k 位不同。按第 k 位是 0 还是 1 将 nums 与 0..n - 1 分为两组分别异或，每组剩下的唯一数即为 a 和 b。
// 【图示推演】
// 示例: nums = [0, 1, 1, 0], n = 2
// xx = (0^1^1^0) ^ (0^1) = 1 (二进制 01), 取第 k=0 位分组
// 第 0 位为 0 组: nums{0,0} ^ {0} = 0
// 第 0 位为 1 组: nums{1,1} ^ {1} = 1 -> 返回 [0, 1]
// 【复杂度分析】
// 时间复杂度 O(n)，空间复杂度 O(1)，其中 n = nums.length - 2。
// ============================================================================
// clang-format on

class Solution {
public:
    vector<int> getSneakyNumbers(vector<int>& nums) {
        int n = nums.size() - 2;
        int xx = nums[n] ^ nums[n + 1];
        for (int i = 0; i < n; ++i) {
            // 将 nums 与 0..n-1 全部异或，得到两重复数的异或和 xx
            xx ^= i ^ nums[i];
        }
        // 取 xx 最低位 1 的位置 k 作为分组依据
        int k = __builtin_ctz(xx);
        vector<int> ans(2);
        for (int x : nums) {
            // 按第 k 位将 nums 与 0..n-1 分为两组分别异或分离两数
            ans[(x >> k) & 1] ^= x;
        }
        for (int i = 0; i < n; ++i) {
            ans[(i >> k) & 1] ^= i;
        }
        return ans;
    }
};
