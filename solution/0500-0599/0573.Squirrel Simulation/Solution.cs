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

public class Solution {
    public int MinDistance(int height, int width, int[] tree, int[] squirrel, int[][] nuts) {
        int tr = tree[0], tc = tree[1];
        int sr = squirrel[0], sc = squirrel[1];
        int s = 0;

        // 计算所有坚果到树位置的曼哈顿距离之和
        foreach (var e in nuts) {
            s += Math.Abs(e[0] - tr) + Math.Abs(e[1] - tc);
        }
        // 翻倍得到每颗坚果均从树往返的基准总距离
        s <<= 1;

        int ans = int.MaxValue;
        // 枚举首颗坚果替换首段路径，取最小总步数
        foreach (var e in nuts) {
            int a = Math.Abs(e[0] - tr) + Math.Abs(e[1] - tc);
            int b = Math.Abs(e[0] - sr) + Math.Abs(e[1] - sc);
            ans = Math.Min(ans, s - a + b);
        }

        return ans;
    }
}
