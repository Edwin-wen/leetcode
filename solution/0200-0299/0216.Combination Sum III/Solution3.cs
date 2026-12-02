// ============================================================================
// 216. 组合总和 III - 方法三：二进制枚举子集
//
// 【算法思路】
// 数字全集 {1, 2, ..., 9} 仅有 9 个元素，总子集数只有 2^9 = 512 个，可以直接用 9 位二进制整数 mask 枚举全部子集。
// mask 的第 i 位（0 <= i < 9）为 1 表示选中数字 i + 1，为 0 表示不选。
// 仅当 mask 中二进制 1 的个数（popcount）恰好等于 k 时，累加所有选中数字检查其和是否等于 n，相等则加入结果。
//
// 【图示推演】
// 例：k = 3, n = 7
//   枚举 mask ∈ [0, 511]：
//   mask = 000001011 (二进制第 0,1,3 位为 1) -> popcount = 3 -> 对应集合 {1, 2, 4}
//   求和 1 + 2 + 4 = 7 == n -> 将 [1, 2, 4] 加入答案
//
// 【复杂度分析】
// 时间复杂度：O(2^9 · 9)，常数级时间（512 次枚举内层最多 9 次位判断）。
// 空间复杂度：O(k)，临时列表 t 的长度不超过 9。
// ============================================================================

public class Solution {
    public IList<IList<int>> CombinationSum3(int k, int n) {
        List<IList<int>> ans = new List<IList<int>>();
        for (int mask = 0; mask < 1 << 9; ++mask) {
            // 利用 bitCount 过滤出二进制中恰好有 k 个 1 的掩码
            if (bitCount(mask) == k) {
                List<int> t = new List<int>();
                int s = 0;
                for (int i = 0; i < 9; ++i) {
                    // 若第 i 位为 1，则将对应数字 i + 1 加入当前子集并求和
                    if ((mask >> i & 1) == 1) {
                        s += i + 1;
                        t.Add(i + 1);
                    }
                }
                if (s == n) {
                    ans.Add(t);
                }
            }
        }
        return ans;
    }

    private int bitCount(int x) {
        int cnt = 0;
        while (x > 0) {
            // lowbit 技巧不断消去最低位的 1 以统计置位数
            x -= x & -x;
            ++cnt;
        }
        return cnt;
    }
}
