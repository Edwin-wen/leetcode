// clang-format off
// ============================================================================
// 1147. 段式回文 - 方法二：字符串哈希
// 【算法思路】
// 在方法一贪心切分的基础上，预先计算字符串的前缀多项式哈希数组 h 与进制幂数组 p（base = 131）。
// 任意子串 [l..r] 的哈希值可通过 get(l, r) = h[r] - h[l-1] * p[r-l+1] 在 O(1) 时间内求得，从而将每次前后缀相等性判断从 O(k) 降为 O(1)，整体时间降至线性。
// 【图示推演】
// 预处理前缀哈希 h[i+1] = h[i] * 131 + (text[i] - 'a' + 1)
// 双指针 [i..j] 枚举长度 k=1,2,...：
//   O(1) 比较 get(i+1, i+k) == get(j-k+2, j+1)
//   相等则 ans+=2, i+=k, j-=k；无匹配则 ans+=1 并结束
// 【复杂度分析】
// 时间复杂度：O(n)，每个字符至多被左右指针各扫描一次，哈希比较为 O(1)。
// 空间复杂度：O(n)，用于存储前缀哈希数组 h 与幂数组 p。
// ============================================================================
// clang-format on

class Solution {
public:
    int longestDecomposition(string text) {
        using ull = unsigned long long;
        int n = text.size();
        int base = 131;
        ull p[n + 10];
        ull h[n + 10];
        p[0] = 1;
        h[0] = 0;
        for (int i = 0; i < n; ++i) {
            int t = text[i] - 'a' + 1;
            // 预处理 base=131 的幂数组 p 与前缀哈希数组 h（自然溢出）
            p[i + 1] = p[i] * base;
            h[i + 1] = h[i] * base + t;
        }

        int ans = 0;
        auto get = [&](int l, int r) {
            // O(1) 计算子串 [l..r] 的哈希值
            return h[r] - h[l - 1] * p[r - l + 1];
        };
        for (int i = 0, j = n - 1; i <= j;) {
            bool ok = false;
            for (int k = 1; i + k - 1 < j - k + 1; ++k) {
                // 用哈希值 O(1) 判断前后缀是否相等并贪心切分
                if (get(i + 1, i + k) == get(j - k + 2, j + 1)) {
                    ans += 2;
                    i += k;
                    j -= k;
                    ok = true;
                    break;
                }
            }
            if (!ok) {
                ++ans;
                break;
            }
        }
        return ans;
    }
};