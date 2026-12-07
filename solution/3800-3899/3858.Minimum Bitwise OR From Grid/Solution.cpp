// clang-format off
// ============================================================================
// 3858. 按位或的最小值 - 方法一：高位贪心试填
// 【算法思路】
// 要最小化每行各选一数的按位或，应从最高位 m - 1 到最低位 0 逐位贪心试填，优先尝试让当前位 i 为 0。
// 构造允许掩码 mask = ans | ((1 << i) - 1)（已确定高位沿用 ans，当前位为 0，更低位全 1）；若每行都存在至少一个数 x 满足 (x | mask) == mask（即 x 是 mask 的子集），则第 i 位可为 0，否则第 i 位必须置 1。
// 【图示推演】
// 以 grid = [[1, 5], [2, 4]] 为例，mx = 5 (101_2), m = 3, ans = 0：
//   i=2: mask = 011_2 -> 行0有 1(001), 行1有 2(010) 均被覆盖 -> 第 2 位为 0
//   i=1: mask = 001_2 -> 行1(2=010, 4=100) 无数被覆盖 -> ans |= 2 (010_2)
//   i=0: mask = 010_2 -> 行0(1=001, 5=101) 无数被覆盖 -> ans |= 1 (011_2) ==> 3
// 【复杂度分析】
// 时间复杂度：O(m * n * log(max(grid)))；空间复杂度：O(1)。
// ============================================================================
// clang-format on

class Solution {
public:
    int minimumOR(vector<vector<int>>& grid) {
        int mx = 0;
        for (auto& row : grid) {
            mx = max(mx, ranges::max(row));
        }

        // 计算网格最大值的二进制有效位数 m
        int m = 32 - __builtin_clz(mx);
        int ans = 0;

        for (int i = m - 1; i >= 0; i--) {
            // 构造试填掩码：当前位 i 试填 0，低位全放开为 1
            int mask = ans | ((1 << i) - 1);
            for (auto& row : grid) {
                bool found = false;
                for (int x : row) {
                    // 检查 x 的所有 1 位是否均被 mask 覆盖
                    if ((x | mask) == mask) {
                        found = true;
                        break;
                    }
                }
                if (!found) {
                    // 存在某行无法满足 mask，第 i 位被迫置 1
                    ans |= 1 << i;
                    break;
                }
            }
        }

        return ans;
    }
};
