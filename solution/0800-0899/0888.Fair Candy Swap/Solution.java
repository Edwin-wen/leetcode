// clang-format off
// ============================================================================
// 888. 公平的糖果交换 - 方法一：哈希表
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
    public int[] fairCandySwap(int[] aliceSizes, int[] bobSizes) {
        int s1 = 0, s2 = 0;
        Set<Integer> s = new HashSet<>();
        // 累加爱丽丝的糖果总数量 s1
        for (int a : aliceSizes) {
            s1 += a;
        }
        // 累加鲍勃的糖果总数量 s2，并将每盒大小存入哈希集合 s
        for (int b : bobSizes) {
            s.add(b);
            s2 += b;
        }
        // 计算两人的糖果净交换差值 diff
        int diff = (s1 - s2) >> 1;
        for (int a : aliceSizes) {
            // 遍历爱丽丝的每盒糖果，查找鲍勃集合中是否存在 a - diff
            int b = a - diff;
            if (s.contains(b)) {
                return new int[] {a, b};
            }
        }
        return null;
    }
}
