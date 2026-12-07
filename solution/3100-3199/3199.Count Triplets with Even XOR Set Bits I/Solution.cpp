// clang-format off
// ============================================================================
// 3199. 用偶数异或设置位计数三元组 I - 方法一：位运算
//
// 【算法思路】
// 任意两个数按位异或时，每消除一对同为 1 的位都会减少 2 个 1，因此 popcount(x ^ y) ≡ popcount(x) + popcount(y) (mod 2)。
// 同理，a[i] ^ b[j] ^ c[k] 有偶数个 1，当且仅当三者二进制中 1 的个数奇偶性之和为偶数。
// 分别统计数组 a、b、c 中 1 的个数为偶数和奇数的元素数量 cnt1、cnt2、cnt3，再枚举 (i, j, k) ∈ {0, 1}^3，若 (i + j + k) % 2 == 0 则累加 cnt1[i] * cnt2[j] * cnt3[k]。
//
// 【图示推演】
// 以 a = [1, 1], b = [2, 3], c = [1, 5] 为例：
//   popcount 奇偶统计: cnt1=[0, 2], cnt2=[1, 1], cnt3=[1, 1]
//   满足 i+j+k 为偶数的奇偶组合 (i,j,k) 有 (0,0,0), (0,1,1), (1,0,1), (1,1,0)
//   累加: 0*1*1 + 0*1*1 + 2*1*1 + 2*1*1 = 4
//
// 【复杂度分析】
// 时间复杂度：O(|a| + |b| + |c|)，空间复杂度：O(1)。
// ============================================================================
// clang-format on

class Solution {
public:
    int tripletCount(vector<int>& a, vector<int>& b, vector<int>& c) {
        int cnt1[2]{};
        int cnt2[2]{};
        int cnt3[2]{};
        for (int x : a) {
            // 统计数组 a 中各元素二进制 1 个数的奇偶分布
            ++cnt1[__builtin_popcount(x) & 1];
        }
        for (int x : b) {
            ++cnt2[__builtin_popcount(x) & 1];
        }
        for (int x : c) {
            ++cnt3[__builtin_popcount(x) & 1];
        }
        int ans = 0;
        for (int i = 0; i < 2; ++i) {
            for (int j = 0; j < 2; ++j) {
                for (int k = 0; k < 2; ++k) {
                    // 三者 1 个数奇偶性之和为偶数，则异或结果必有偶数个 1
                    if ((i + j + k) % 2 == 0) {
                        // 根据乘法原理累加满足条件的三元组数目
                        ans += cnt1[i] * cnt2[j] * cnt3[k];
                    }
                }
            }
        }
        return ans;
    }
};