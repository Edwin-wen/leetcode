// clang-format off
// ============================================================================
// 3218. 切蛋糕的最小总开销 I - 方法一：贪心 + 双指针
// 【算法思路】
// 每次横切需要切穿当前所有的竖直分段（共 v 块），开销为 horizontalCut[i] * v，并使水平分段数 h 加一；每次纵切需要切穿当前所有的水平分段（共 h 块），开销为 verticalCut[j] * h，并使 v 加一。
// 越晚切所乘的块数越多，因此按贪心策略应当优先切单价更高的切割线：将两数组降序排列后用双指针每次选择当前更大的开销进行切割。
// 【图示推演】
// 以 m=3, n=2, H=[3,1], V=[5]（已降序）为例，初始 h=1, v=1：
// 1) V[0]=5 > H[0]=3 -> 纵切：ans += 5*1 = 5, v=2
// 2) H[0]=3 -> 横切：ans += 3*2 = 11, h=2
// 3) H[1]=1 -> 横切：ans += 1*2 = 13, h=3，返回 13。
// 【复杂度分析】
// 时间复杂度 O(m log m + n log n)，空间复杂度 O(log m + log n)。
// ============================================================================
// clang-format on

class Solution {
public:
    int minimumCost(int m, int n, vector<int>& horizontalCut, vector<int>& verticalCut) {
        // 将横切与纵切开销降序排列，优先切开销大的线
        sort(horizontalCut.rbegin(), horizontalCut.rend());
        sort(verticalCut.rbegin(), verticalCut.rend());
        int ans = 0;
        int i = 0, j = 0;
        int h = 1, v = 1;
        while (i < m - 1 || j < n - 1) {
            // 双指针每次选择当前开销更大的方向进行切割
            if (j == n - 1 || (i < m - 1 && horizontalCut[i] > verticalCut[j])) {
                // 横切需切穿当前 v 列，累加开销并增加行数 h
                ans += horizontalCut[i++] * v;
                h++;
            } else {
                ans += verticalCut[j++] * h;
                v++;
            }
        }
        return ans;
    }
};