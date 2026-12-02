// clang-format off
// ============================================================================
// 689. 三个无重叠子数组的最大和 - 方法二：前缀和 + 预处理前后缀 + 枚举中间子数组
//
// 【算法思路】
// 先构建前缀和数组 s，使得区间 [i, i + k) 的和可在 O(1) 时间内通过 s[i + k] - s[i] 计算得到。
// 随后预处理两个状态数组：pre[r] 记录闭区间 [0, r] 内长度为 k 的最大子数组和及其最靠左起点（严格「>」更新）；suf[l] 记录后缀 [l, n) 内长度为 k 的最大子数组和及其最靠左起点（从右向左扫描时用「>=」更新，使相同和取更小下标）。
// 最后枚举中间子数组的起点 i（范围为 [k, n - 2k]），左侧最大 k 段取 pre[i - 1]，右侧最大 k 段取 suf[i + k]，同样用严格「>」更新最大总和即可保证结果字典序最小。
//
// 【图示推演】
// 示例：nums = [1, 2, 1, 2, 6, 7, 5, 1], k = 2, n = 8
// 各段和：idx 0->3, 1->3, 2->3, 3->8, 4->13, 5->12, 6->6
// pre: pre[1]=[3,0], pre[2]=[3,0], pre[3]=[3,0], pre[4]=[8,3] ...
// suf: suf[6]=[6,6], suf[5]=[12,5], suf[4]=[13,4], suf[3]=[13,4] ...
// 枚举中间起点 i in [2, 4]：
// i=2: pre[1](3,0) + mid(3) + suf[4](13,4) = 19 -> [0,2,4]
// i=3: pre[2](3,0) + mid(8) + suf[5](12,5) = 23 -> [0,3,5]（最优）
// i=4: pre[3](3,0) + mid(13) + suf[6](6,6) = 22 -> 返回 [0,3,5]
//
// 【复杂度分析】
// - 时间复杂度：O(n)，前缀和、预处理 pre/suf 与枚举中间段各需一次线性遍历。
// - 空间复杂度：O(n)，需要存储前缀和数组 s 及前后缀最优记录 pre、suf。
// ============================================================================
// clang-format on

class Solution {
    public int[] maxSumOfThreeSubarrays(int[] nums, int k) {
        int n = nums.length;
        int[] s = new int[n + 1];
        for (int i = 0; i < n; ++i) {
            // 构建前缀和数组 s
            s[i + 1] = s[i] + nums[i];
        }
        int[][] pre = new int[n][0];
        int[][] suf = new int[n][0];
        for (int i = 0, t = 0, idx = 0; i < n - k + 1; ++i) {
            int cur = s[i + k] - s[i];
            // 从左向右递推 pre，严格大于时更新以维持最小起始下标
            if (cur > t) {
                pre[i + k - 1] = new int[] {cur, i};
                t = cur;
                idx = i;
            } else {
                pre[i + k - 1] = new int[] {t, idx};
            }
        }
        for (int i = n - k, t = 0, idx = 0; i >= 0; --i) {
            int cur = s[i + k] - s[i];
            // 从右向左递推 suf，使用 >= 保证同和时选用最靠左的右侧段
            if (cur >= t) {
                suf[i] = new int[] {cur, i};
                t = cur;
                idx = i;
            } else {
                suf[i] = new int[] {t, idx};
            }
        }
        int[] ans = new int[0];
        for (int i = k, t = 0; i < n - 2 * k + 1; ++i) {
            // 枚举中间段起始位置 i，联合 pre[i-1] 与 suf[i+k] 求最大三段和
            int cur = s[i + k] - s[i] + pre[i - 1][0] + suf[i + k][0];
            if (cur > t) {
                ans = new int[] {pre[i - 1][1], i, suf[i + k][1]};
                t = cur;
            }
        }
        return ans;
    }
}