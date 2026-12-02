// clang-format off
// ============================================================================
// 564. 寻找最近的回文数 - 方法一：构造候选回文数
//
// 【算法思路】
// 与长度为 l 的整数 x 最近的回文数只可能来自五类候选：位数退化边界 10^(l-1)-1、进位边界 10^l+1，
// 以及将原数前半部分 left（含中间位）分别加 -1、0、+1 后按长度奇偶镜像拼接得到的回文数。
// 剔除原数本身后，按与 x 的绝对差最小、差值相同时数值更小的规则选出最优候选。
//
// 【图示推演】
//   例 n = 「123」 (l=3, left=12):
//   边界候选: 10^2 - 1 = 99,  10^3 + 1 = 1001
//   前缀 +-1 镜像: 11 -> 111,  12 -> 121,  13 -> 131
//   候选集 {99, 111, 121, 131, 1001} 剔除 123 后距 123 最近为 121。
//
// 【复杂度分析】
// 时间复杂度 O(l)，空间复杂度 O(l)，其中 l 为字符串 n 的长度。
//
// 【语言实现说明】
// 使用 __int128_t 并手写 parse/pow10/toStr，避免 10^18 边界加减时 64 位整数溢出。
// ============================================================================
// clang-format on

using i128 = __int128_t;

class Solution {
public:
    string nearestPalindromic(string n) {
        i128 x = parse(n);
        int l = n.size();
        set<i128> res;
        // 加入位数减少的 99...9 和位数增加的 100...01 两个跨位边界候选
        res.insert(pow10(l - 1) - 1);
        res.insert(pow10(l) + 1);
        i128 left = parse(n.substr(0, (l + 1) / 2));
        // 将前半部分分别减 1、保持不变、加 1，再按奇偶长度镜像构造回文数
        for (int d = -1; d <= 1; ++d) {
            i128 i = left + d;
            i128 j = l % 2 == 0 ? i : i / 10;
            while (j) {
                i = i * 10 + j % 10;
                j /= 10;
            }
            res.insert(i);
        }
        // 排除原数自身，按绝对差最小且数值最小选出最近回文数
        res.erase(x);
        i128 ans = -1;
        for (i128 t : res) {
            i128 dt = iabs(t - x);
            i128 da = iabs(ans - x);
            if (ans == -1 || dt < da || (dt == da && t < ans)) {
                ans = t;
            }
        }
        return toStr(ans);
    }

private:
    i128 parse(const string& s) {
        i128 x = 0;
        for (char c : s) {
            x = x * 10 + (c - '0');
        }
        return x;
    }

    i128 pow10(int k) {
        i128 x = 1;
        while (k--) {
            x *= 10;
        }
        return x;
    }

    i128 iabs(i128 x) {
        return x < 0 ? -x : x;
    }

    string toStr(i128 x) {
        if (x == 0) {
            return "0";
        }
        string s;
        while (x) {
            s.push_back(char('0' + x % 10));
            x /= 10;
        }
        reverse(s.begin(), s.end());
        return s;
    }
};
