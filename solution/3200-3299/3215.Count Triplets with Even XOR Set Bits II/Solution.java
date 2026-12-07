// clang-format off
// ============================================================================
// 3215. 用偶数异或设置位计数三元组 II - 方法一：位运算
// 【算法思路】
// 两个数按位异或后，结果中 1 的个数（popcount）的奇偶性等于两数各自 popcount 之和的奇偶性；该性质可推广至三个数的异或。
// 因此分别统计数组 a、b、c 中 popcount 为偶数和奇数的元素个数 cnt1、cnt2、cnt3。
// 枚举三元组各自 popcount 的奇偶性 (i, j, k)，当 (i + j + k) 为偶数时，将 cnt1[i] * cnt2[j] * cnt3[k] 累加到答案。
// 【图示推演】
// 以 a = [1,1], b = [2,3], c = [1,5] 为例：
// popcount 奇偶统计：cnt1 = [0, 2], cnt2 = [1, 1], cnt3 = [1, 1]
// 合法奇偶组合 (i+j+k 为偶数)：
// (1,0,1): 2*1*1 = 2；(1,1,0): 2*1*1 = 2；其余含 cnt1[0]=0 贡献为 0
// 总计 2 + 2 = 4。
// 【复杂度分析】
// 时间复杂度 O(|a| + |b| + |c|)，空间复杂度 O(1)。
// ============================================================================
// clang-format on

class Solution {
    public long tripletCount(int[] a, int[] b, int[] c) {
        int[] cnt1 = new int[2];
        int[] cnt2 = new int[2];
        int[] cnt3 = new int[2];
        for (int x : a) {
            // 统计数组 a 中元素 popcount 的奇偶频次
            ++cnt1[Integer.bitCount(x) & 1];
        }
        for (int x : b) {
            ++cnt2[Integer.bitCount(x) & 1];
        }
        for (int x : c) {
            ++cnt3[Integer.bitCount(x) & 1];
        }
        long ans = 0;
        for (int i = 0; i < 2; ++i) {
            for (int j = 0; j < 2; ++j) {
                for (int k = 0; k < 2; ++k) {
                    // 三个奇偶位之和为偶数即异或后 1 的个数为偶数
                    if ((i + j + k) % 2 == 0) {
                        // 转为 long 相乘防溢出并累加答案
                        ans += 1L * cnt1[i] * cnt2[j] * cnt3[k];
                    }
                }
            }
        }
        return ans;
    }
}