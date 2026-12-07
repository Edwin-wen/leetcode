// clang-format off
// ============================================================================
// 3761. 镜像对之间最小绝对距离 - 方法一：哈希表
//
// 【算法思路】
// 镜像对要求 i < j 且 reverse(nums[i]) == nums[j]，为了使距离 j - i 最小，对于每个右侧元素 nums[j]，只需找到满足 reverse(nums[i]) == nums[j] 的最大下标 i。
// 从左到右遍历数组，用哈希表 pos 记录每个「反转值」最近一次出现对应的原下标。
// 遍历到下标 i、值 x = nums[i] 时：先查询 x 是否在 pos 中，若存在则用 i - pos[x] 更新最小距离；随后将 pos[reverse(x)] 更新为当前下标 i，供后续元素匹配。
//
// 【图示推演】
// 以 nums = [12, 21, 45, 33, 54] 为例：
// i=0, x=12: pos 无 12 -> 存入 pos[21] = 0
// i=1, x=21: 命中 pos[21]=0 -> ans = min(6, 1-0) = 1; 存入 pos[12] = 1
// i=2, x=45: pos 无 45 -> 存入 pos[54] = 2
// i=3, x=33: pos 无 33 -> 存入 pos[33] = 3
// i=4, x=54: 命中 pos[54]=2 -> ans = min(1, 4-2) = 1; 存入 pos[45] = 4
// 最终返回最小距离 1。
//
// 【复杂度分析】
// 时间复杂度：O(n log M)，其中 n 为数组长度，M 为数组元素最大值，单次反转数字需 O(log M)。
// 空间复杂度：O(n)，哈希表最多存储 n 个键值对。
// ============================================================================
// clang-format on

class Solution {
public:
    int minMirrorPairDistance(vector<int>& nums) {
        int n = nums.size();
        int ans = n + 1;
        // pos[v] 记录反转后等于 v 的元素最近一次出现的下标
        unordered_map<int, int> pos;
        auto reverse = [](int x) {
            int y = 0;
            for (; x > 0; x /= 10) {
                // 逐位取余构造整数 x 的十进制反转结果
                y = y * 10 + x % 10;
            }
            return y;
        };
        for (int i = 0; i < n; ++i) {
            if (pos.contains(nums[i])) {
                // 存在满足 reverse(nums[j]) == nums[i] 的下标 j，更新最小距离
                ans = min(ans, i - pos[nums[i]]);
            }
            // 更新当前元素反转值的最新下标
            pos[reverse(nums[i])] = i;
        }
        return ans > n ? -1 : ans;
    }
};
