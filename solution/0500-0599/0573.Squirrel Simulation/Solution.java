// clang-format off
// ============================================================================
// 573. 松鼠模拟 - 方法一：数学（枚举首颗坚果）
//
// 【算法思路】
// 除第一颗坚果外，其余每颗坚果都必须从树出发拾取再送回树下，往返贡献两倍树距。
// 若所有坚果往返树的总距离为 s，选某颗坚果作为首颗时可省去一趟该坚果到树的距离 a、改走松鼠到该坚果的距离 b，
// 因此总步数为 s - a + b，枚举所有坚果取 s - a + b 的最小值即可。
//
// 【图示推演】
//   tree=(2,2), squirrel=(4,4), nuts=[[3,0],[2,5]]
//   树距之和 = 3 + 3 = 6 -> 基准往返总长 s = 12
//   先摘 [3,0]: a=3, b=5 -> 总步数 = 12 - 3 + 5 = 14
//   先摘 [2,5]: a=3, b=3 -> 总步数 = 12 - 3 + 3 = 12  => 最小为 12
//
// 【复杂度分析】
// 时间复杂度 O(n)，空间复杂度 O(1)，其中 n 为坚果数量。
// ============================================================================
// clang-format on

import static java.lang.Math.*;

class Solution {
    public int minDistance(int height, int width, int[] tree, int[] squirrel, int[][] nuts) {
        int tr = tree[0], tc = tree[1];
        int sr = squirrel[0], sc = squirrel[1];
        int s = 0;
        // 累加所有坚果与树之间的曼哈顿距离
        for (var e : nuts) {
            s += abs(e[0] - tr) + abs(e[1] - tc);
        }
        // 乘以 2 得到全往返基准路程 s
        s <<= 1;
        int ans = Integer.MAX_VALUE;
        // 尝试将每颗坚果作为首颗目标，求 s - a + b 的最小值
        for (var e : nuts) {
            int a = abs(e[0] - tr) + abs(e[1] - tc);
            int b = abs(e[0] - sr) + abs(e[1] - sc);
            ans = min(ans, s - a + b);
        }
        return ans;
    }
}
