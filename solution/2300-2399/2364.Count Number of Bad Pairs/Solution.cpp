// clang-format off
// ============================================================================
// 2364. 统计坏数对的数目 - 方法一：式子转换 + 哈希表
//
// 【算法思路】
// 坏数对条件 j - i != nums[j] - nums[i] 移项后等价于 i - nums[i] != j - nums[j]。
// 从左到右遍历数组并用哈希表 cnt 统计此前各差值 x = i - nums[i] 的出现次数：对于当前下标 i，前面共有 i 个元素，其中有 cnt[x] 个与当前构成好数对，故新增坏数对为 i - cnt[x]，累加后再将 cnt[x] 加一。
//
// 【图示推演】
// 示例：nums = [4, 1, 3, 3]，计算 x = i - nums[i]：
//   i=0: x=-4 -> ans += 0 - 0 = 0, cnt={-4:1}
//   i=1: x=0  -> ans += 1 - 0 = 1, cnt={-4:1, 0:1}
//   i=2: x=-1 -> ans += 2 - 0 = 3, cnt={-4:1, 0:1, -1:1}
//   i=3: x=0  -> ans += 3 - 1 = 5, cnt={-4:1, 0:2, -1:1} -> 返回 5
//
// 【复杂度分析】
// 时间复杂度：O(n)，单次线性扫描数组。
// 空间复杂度：O(n)，哈希表最多存储 n 个不同差值。
// ============================================================================
// clang-format on

class Solution {
public:
    long long countBadPairs(vector<int>& nums) {
        unordered_map<int, int> cnt;
        long long ans = 0;
        for (int i = 0; i < nums.size(); ++i) {
            // 移项转化：j - i != nums[j] - nums[i] 等价于 i - nums[i] != j - nums[j]
            int x = i - nums[i];
            // 前面 i 个元素减去同差值的好数对个数 cnt[x]，即为以 i 结尾的新增坏数对
            ans += i - cnt[x]++;
        }
        return ans;
    }
};