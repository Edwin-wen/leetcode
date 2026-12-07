// clang-format off
// ============================================================================
// 4116. 下雨天安排伞 - 方法一：模拟
//
// 【算法思路】
// 用 a 和 b 分别记录 Alice 与 Bob 截至目前拿到伞的次数，从左到右逐天模拟。
// 第 i 天若不下雨（rain[i] == 0），两人都无需伞，记为 「None」。若下雨（rain[i] == 1），Bob 一定需要伞；仅当 i < n - 1 且 rain[i + 1] == 1 时 Alice 也需要伞。此时若 a <= b 则伞归 Alice（a++），否则以及 Alice 不需要伞时，伞均归 Bob（b++）。
//
// 【图示推演】
// 以 rain = [1, 1, 0, 1, 1] 为例（初始 a=0, b=0）：
//   i=0: 下雨且次日下雨，两人都要，a<=b -> Alice (a=1, b=0)
//   i=1: 下雨但次日不下雨，仅 Bob 要 -> Bob   (a=1, b=1)
//   i=2: 不下雨 -> None                       (a=1, b=1)
//   i=3: 下雨且次日下雨，两人都要，a<=b -> Alice (a=2, b=1)
//   i=4: 最后一天下雨，仅 Bob 要 -> Bob       (a=2, b=2)
//
// 【复杂度分析】
// 时间复杂度：O(n)，单次遍历数组 rain。
// 空间复杂度：O(1)，不计返回值占用的空间。
// ============================================================================
// clang-format on

class Solution {
public:
    vector<string> assignUmbrella(vector<int>& rain) {
        int n = rain.size();
        // a、b 分别记录 Alice 和 Bob 目前为止获得伞的次数
        int a = 0, b = 0;
        vector<string> ans(n);
        for (int i = 0; i < n; i++) {
            int x = rain[i];
            if (x == 0) {
                ans[i] = "None";
            // 当天和次日均下雨时两人都需要伞，且 a <= b 时优先归 Alice
            } else if (a <= b && i < n - 1 && rain[i + 1] == 1) {
                ans[i] = "Alice";
                a++;
            } else {
                // 其余下雨情形（仅 Bob 需要，或两人都需要但 b < a）均归 Bob
                ans[i] = "Bob";
                b++;
            }
        }
        return ans;
    }
};