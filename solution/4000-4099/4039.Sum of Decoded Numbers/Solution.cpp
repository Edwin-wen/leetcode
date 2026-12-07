// clang-format off
// ============================================================================
// 4039. 解码值之和 - 方法一：模拟 + 快速幂
// 【算法思路】
// 对每个编码整数 v，末位数字 w = v % 10 为宽度，去掉末位后的数 d = v // 10 转为十进制字符串 s。
// 截取 s 的前 w 位得到底数 x，剩余后缀得到指数 y；因 y 可达 10^9，使用快速幂在 O(log y) 时间内计算 x^y mod (10^9 + 7) 并累加取模。
// 【图示推演】
// 示例 nums = [2522, 2101]：
//   v = 2522 -> w = 2, d = 252 -> x = 25, y = 2 -> 25^2 = 625
//   v = 2101 -> w = 1, d = 210 -> x = 2, y = 10 -> 2^10 = 1024
//   累加取模：(625 + 1024) % (10^9 + 7) = 1649
// 【复杂度分析】
// 时间复杂度：O(n log M)，其中 n 为数组长度，M 为元素最大值，每次快速幂耗时 O(log M)。
// 空间复杂度：O(log M)，用于存储十进制字符串表示。
// ============================================================================
// clang-format on

class Solution {
public:
    int sumDecoded(vector<long long>& nums) {
        const long long mod = 1000000007;
        long long ans = 0;

        for (long long v : nums) {
            // 分离去掉末位后的数值 d 与宽度 w
            long long d = v / 10;
            int w = v % 10;

            string s = to_string(d);
            // 按宽度 w 拆分十进制字符串得到底数 x 与指数 y
            long long x = stoll(s.substr(0, w));
            long long y = stoll(s.substr(w));

            ans = (ans + qpow(x, y, mod)) % mod;
        }

        return ans;
    }

private:
    long long qpow(long long x, long long y, long long mod) {
        long long res = 1;
        // 二进制快速幂计算 x^y mod (10^9+7)
        while (y) {
            if (y & 1) {
                res = res * x % mod;
            }
            x = x * x % mod;
            y >>= 1;
        }
        return res;
    }
};
