// clang-format off
// ============================================================================
// 846. 一手顺子 - 方法一：排序 + 哈希表贪心
// 【题目描述】
// Alice 手中有一把牌，她想要重新排列这些牌，分成若干组，使每一组的牌数都是 groupSize ，并且由 groupSize 张连续的牌组成。
//
// 给你一个整数数组 hand 其中 hand[i] 是写在第 i 张牌上的数值。如果她可能重新排列这些牌，返回 true ；否则，返回 false 。
//
// 示例 1：
//
// 输入：hand = [1,2,3,6,2,3,4,7,8], groupSize = 3
// 输出：true
// 解释：Alice 手中的牌可以被重新排列为 [1,2,3]，[2,3,4]，[6,7,8]。
//
// 示例 2：
//
// 输入：hand = [1,2,3,4,5], groupSize = 4
// 输出：false
// 解释：Alice 手中的牌无法被重新排列成几个大小为 4 的组。
//
// 提示：
//
// - 1 <= hand.length <= 10^4
//
// - 0 <= hand[i] <= 10^9
//
// - 1 <= groupSize <= hand.length
//
// 注意：此题目与 1296 重复：https://leetcode.cn/problems/divide-array-in-sets-of-k-consecutive-numbers/
//
// 【算法思路】
// 若总牌数不能被 groupSize 整除，必然无法分组，直接返回 false。
// 将手牌升序排序并用哈希表 cnt 统计每张牌的剩余数量；按从小到大的顺序遍历排序后的牌 x：若 cnt[x] > 0，则 x 必须是当前某一组顺子的最小起点。
// 贪心地将连续的 groupSize 张牌 x, x+1, ..., x+groupSize-1 的计数各减 1；若其中任一张牌缺失（计数为 0），则无解返回 false。
// 【图示推演】
// 以 hand = [1,2,3,6,2,3,4,7,8], groupSize = 3 为例：
//   排序: [1,2,2,3,3,4,6,7,8]，cnt = {1:1, 2:2, 3:2, 4:1, 6:1, 7:1, 8:1}
//   x=1 -> 消耗 [1,2,3] -> cnt 剩 {2:1, 3:1, 4:1, 6:1, 7:1, 8:1}
//   x=2 -> 消耗 [2,3,4] -> cnt 剩 {6:1, 7:1, 8:1}
//   x=6 -> 消耗 [6,7,8] -> 全部消耗完毕，返回 true。
// 【复杂度分析】
// 时间复杂度：O(n log n)，排序耗时 O(n log n)，每张牌在哈希表中最多被增减各一次。
// 空间复杂度：O(n)，用于哈希表存储牌面频次。
// ============================================================================
// clang-format on

class Solution {
public:
    bool isNStraightHand(vector<int>& hand, int groupSize) {
        // 牌数不能被 groupSize 整除则不可能恰好分组
        if (hand.size() % groupSize) {
            return false;
        }
        ranges::sort(hand);
        unordered_map<int, int> cnt;
        for (int x : hand) {
            ++cnt[x];
        }
        for (int x : hand) {
            if (cnt.contains(x)) {
                // 当前最小剩余牌 x 必为顺子起点，依次消耗连续 groupSize 张牌
                for (int y = x; y < x + groupSize; ++y) {
                    if (!cnt.contains(y)) {
                        return false;
                    }
                    if (--cnt[y] == 0) {
                        // 计数归零时从哈希表中删除，便于快速判空
                        cnt.erase(y);
                    }
                }
            }
        }
        return true;
    }
};
