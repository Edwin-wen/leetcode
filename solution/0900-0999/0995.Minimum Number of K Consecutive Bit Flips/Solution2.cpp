// clang-format off
// ============================================================================
// 995. K 连续位的最小翻转次数 - 方法二：滑动窗口
// 【算法思路】
// 用单个变量 flipped（0 或 1）记录当前位置受到的累计翻转奇偶性，并用原数组 nums[i] = -1 原地标记「以 i 为起点执行过翻转」，从而省去差分数组空间。
// 遍历到位置 i 时，若 i >= k 且 nums[i - k] == -1，说明起点在 i - k 的翻转窗口刚好滑出，令 flipped ^= 1；若此时 nums[i] == flipped（当前位实际为 0），则必须在 i 处开启新翻转。
// 【图示推演】
// 示例：nums = [0, 0, 0, 1, 0, 1, 1, 0], k = 3
//   i=0: flipped=0 == nums[0] -> 翻转, flipped=1, nums[0]=-1, ans=1
//   i=3: nums[0]==-1 窗口滑出 -> flipped=0 != nums[3](1), 不翻
//   i=4: flipped=0 == nums[4] -> 翻转, flipped=1, nums[4]=-1, ans=2
//   i=5: flipped=1 == nums[5] -> 翻转, flipped=0, nums[5]=-1, ans=3
// 【复杂度分析】
// 时间复杂度：O(n)，单次遍历数组。空间复杂度：O(1)，原地标记无需额外数组。
// ============================================================================
// clang-format on

class Solution {
public:
    int minKBitFlips(vector<int>& nums, int k) {
        int n = nums.size();
        int ans = 0, flipped = 0;
        for (int i = 0; i < n; ++i) {
            // 起点在 i-k 的翻转窗口滑出，消除其奇偶影响
            if (i >= k && nums[i - k] == -1) {
                flipped ^= 1;
            }
            // 当前位经翻转后实际为 0，必须在 i 处开启新翻转
            if (flipped == nums[i]) {
                if (i + k > n) {
                    return -1;
                }
                flipped ^= 1;
                ++ans;
                // 原地标记 nums[i] = -1 表示此处作为翻转起点
                nums[i] = -1;
            }
        }
        return ans;
    }
};
