// ============================================================================
// 2197. 替换数组中的非互质数 - 方法一：栈
// 【算法思路】
// 由于最小公倍数满足结合律，任意顺序合并相邻非互质数都会得到相同结果，因此可以按从左到右的顺序，使用栈模拟合并过程。
// 依次将数组元素 x 压入栈中；只要栈中元素不少于 2 个且栈顶两个元素不互质（gcd(x, y) > 1），就弹出栈顶并将次栈顶替换为二者的最小公倍数 lcm(x, y) = x / gcd * y，循环直到栈顶两数互质或栈中仅剩一个元素。
// 【图示推演】
// 以 nums = [6, 4, 3, 2, 7, 6, 2] 为例：
// 入 6 -> [6]；入 4 -> gcd(6,4)=2 -> 合并为 [12]
// 入 3 -> gcd(12,3)=3 -> 合并为 [12]；入 2 -> gcd(12,2)=2 -> 合并为 [12]
// 入 7 -> gcd(12,7)=1 -> [12, 7]；入 6 -> gcd(7,6)=1 -> [12, 7, 6]
// 入 2 -> gcd(6,2)=2 -> 合并为 [12, 7, 6]，与 7 互质停止，返回 [12, 7, 6]
// 【复杂度分析】
// 时间复杂度：O(n log M)，其中 n 为数组长度，M 为结果中最大值，每个元素最多入栈出栈一次。
// 空间复杂度：O(n)（不计返回结果栈则为 O(1)）。
// ============================================================================

public class Solution {
    public IList<int> ReplaceNonCoprimes(int[] nums) {
        long Gcd(long a, long b) {
            while (b != 0) {
                long t = a % b;
                a = b;
                b = t;
            }
            return a;
        }

        var stk = new List<long>();
        foreach (int num in nums) {
            // 当前元素入栈并尝试与左侧元素连续合并
            stk.Add(num);
            while (stk.Count > 1) {
                long x = stk[stk.Count - 1];
                long y = stk[stk.Count - 2];
                // 求栈顶两数的最大公约数，互质时跳出循环
                long g = Gcd(x, y);
                if (g == 1) {
                    break;
                }
                stk.RemoveAt(stk.Count - 1);
                // 先除后乘计算最小公倍数，避免整数溢出
                stk[stk.Count - 1] = x / g * y;
            }
        }

        var ans = new List<int>();
        foreach (long v in stk) {
            ans.Add((int)v);
        }
        return ans;
    }
}
