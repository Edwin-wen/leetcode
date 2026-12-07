// clang-format off
// ============================================================================
// 888. 公平的糖果交换 - 方法一：哈希表
//
// 【题目描述】
// 爱丽丝和鲍勃拥有不同总数量的糖果。给你两个数组 aliceSizes 和 bobSizes ，aliceSizes[i] 是爱丽丝拥有的第 i 盒糖果中的糖果数量，bobSizes[j] 是鲍勃拥有的第 j 盒糖果中的糖果数量。
//
// 两人想要互相交换一盒糖果，这样在交换之后，他们就可以拥有相同总数量的糖果。一个人拥有的糖果总数量是他们每盒糖果数量的总和。
//
// 返回一个整数数组 answer，其中 answer[0] 是爱丽丝必须交换的糖果盒中的糖果的数目，answer[1] 是鲍勃必须交换的糖果盒中的糖果的数目。如果存在多个答案，你可以返回其中 任何一个 。题目测试用例保证存在与输入对应的答案。
//
// 示例 1：
//
// 输入：aliceSizes = [1,1], bobSizes = [2,2]
// 输出：[1,2]
//
// 示例 2：
//
// 输入：aliceSizes = [1,2], bobSizes = [2,3]
// 输出：[1,2]
//
// 示例 3：
//
// 输入：aliceSizes = [2], bobSizes = [1,3]
// 输出：[2,3]
//
// 示例 4：
//
// 输入：aliceSizes = [1,2,5], bobSizes = [2,4]
// 输出：[5,4]
//
// 提示：
//
// - 1 <= aliceSizes.length, bobSizes.length <= 10^4
//
// - 1 <= aliceSizes[i], bobSizes[j] <= 10^5
//
// - 爱丽丝和鲍勃的糖果总数量不同。
//
// - 题目数据保证对于给定的输入至少存在一个有效答案。
//
// 【算法思路】
// 设爱丽丝和鲍勃的糖果总数分别为 s1 和 s2，爱丽丝拿出糖果数 a、鲍勃拿出糖果数 b 进行交换。
// 交换后两人糖果总数相等，即 s1 - a + b = s2 - b + a，化简可得 a - b = (s1 - s2) / 2 = diff，即 b = a - diff。
// 将鲍勃的所有糖果盒数量存入哈希集合 s，随后遍历爱丽丝的每盒糖果 a，在集合中 O(1) 查询是否存在 b = a - diff。
//
// 【图示推演】
// 以 aliceSizes = [1, 2, 5], bobSizes = [2, 4] 为例：
// s1 = 1 + 2 + 5 = 8, s2 = 2 + 4 = 6
// diff = (8 - 6) / 2 = 1
// 哈希集合 s = {2, 4}
// 遍历 a = 1 -> b = 0 (不在 s 中)
// 遍历 a = 2 -> b = 1 (不在 s 中)
// 遍历 a = 5 -> b = 4 (在 s 中) ==> 返回 [5, 4]
//
// 【复杂度分析】
// 时间复杂度 O(m + n)，空间复杂度 O(n)，其中 m 和 n 分别为爱丽丝与鲍勃的糖果盒数。
// ============================================================================
// clang-format on

class Solution {
public:
    vector<int> fairCandySwap(vector<int>& aliceSizes, vector<int>& bobSizes) {
        // 分别计算爱丽丝与鲍勃的糖果总数 s1、s2
        int s1 = accumulate(aliceSizes.begin(), aliceSizes.end(), 0);
        int s2 = accumulate(bobSizes.begin(), bobSizes.end(), 0);
        // 根据等式推导所需交换差值 diff = (s1 - s2) / 2
        int diff = (s1 - s2) >> 1;
        // 将鲍勃的糖果盒大小放入哈希集合以便 O(1) 查询
        unordered_set<int> s(bobSizes.begin(), bobSizes.end());
        vector<int> ans;
        for (int& a : aliceSizes) {
            // 遍历爱丽丝的糖果 a，计算对应所需的鲍勃糖果 b = a - diff
            int b = a - diff;
            // 若鲍勃拥有大小为 b 的糖果盒，则找到合法交换方案
            if (s.count(b)) {
                ans = vector<int>{a, b};
                break;
            }
        }
        return ans;
    }
};
