// clang-format off
// ============================================================================
// 3960. 频率平衡子数组 - 方法一：枚举 + 哈希表
//
// 【算法思路】
// 由于 n <= 1000，可以固定子数组左端点 l，向右扩展右端点 r，同时用哈希表 cnt 维护每个元素的出现次数，用哈希表 freq 维护「每种出现次数对应多少个不同元素」。
// 每次加入 nums[r] 时，先将旧频次 c 在 freq 中减一（归零则删除），再将新频次 c + 1 加入 freq。若 cnt.size() == 1（仅一种元素），或 freq.size() == 2 且当前频次 cur 存在 2*cur 或 cur/2（cur 为偶数）在 freq 中，则当前子数组频率平衡，更新最大长度。
//
// 【图示推演】
// 示例：nums = [1, 2, 2, 1, 2, 3, 3, 3]，考虑左端点 l = 1：
// r=1..5 子数组 [2, 2, 1, 2, 3] -> cnt={2:3, 1:1, 3:1}, freq={3:1, 1:2} (3!=2*1 不平衡)
// 考虑左端点 l = 2：
// r=2..6 子数组 [2, 1, 2, 3, 3] -> cnt={2:2, 1:1, 3:2}, freq={2:2, 1:1}
// freq 有 2 种频次且 2 = 2 * 1 -> 频率平衡，长度 5，更新 ans = 5
//
// 【复杂度分析】
// 时间复杂度：O(n^2)，枚举所有子数组，每次扩张维护两个哈希表并判定平衡耗时 O(1)。
// 空间复杂度：O(n)，两个哈希表至多存储 n 个键值对。
// ============================================================================
// clang-format on

class Solution {
public:
    int getLength(vector<int>& nums) {
        int n = nums.size();
        int ans = 1;

        for (int l = 0; l < n; ++l) {
            unordered_map<int, int> cnt;
            unordered_map<int, int> freq;

            for (int r = l; r < n; ++r) {
                int x = nums[r];
                int c = cnt[x];

                // 更新元素 x 的旧频次计数，若某频次已无对应元素则从 freq 中移除
                if (freq.contains(c)) {
                    if (--freq[c] == 0) {
                        freq.erase(c);
                    }
                }

                // 递增元素 x 的出现次数并在 freq 中登记新频次
                ++cnt[x];
                ++freq[cnt[x]];

                // 判定单元素或恰有两种频次且呈 2 倍关系，满足则更新最大长度
                if (cnt.size() == 1 || (freq.size() == 2 && (freq.contains(cnt[x] * 2) || (cnt[x] % 2 == 0 && freq.contains(cnt[x] / 2))))) {
                    ans = max(ans, r - l + 1);
                }
            }
        }

        return ans;
    }
};