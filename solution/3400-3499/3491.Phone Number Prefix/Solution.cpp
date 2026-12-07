// clang-format off
// ============================================================================
// 3491. 电话号码前缀 - 方法一：排序 + 前缀判断
// 【算法思路】
// 若字符串 t 是字符串 s 的前缀，则必有 len(t) <= len(s)。因此先将所有电话号码按长度升序排序。
// 按序遍历每个字符串 numbers[i]，只需检查排在它前面的更短（或等长）字符串 numbers[0..i-1] 中是否存在某个 t 是 numbers[i] 的前缀。
// 一旦发现前缀关系立即返回 false；若全部检查完毕均无冲突，则返回 true。
// 【图示推演】
// 以 numbers = [「001」, 「007」, 「15」, 「00153」] 为例：
//   按长度升序排序：[「15」, 「001」, 「007」, 「00153」]
//   i=0 (「15」)    : 前面无串 -> 通过
//   i=1 (「001」)   : 检查 「15」 -> 非前缀
//   i=2 (「007」)   : 检查 「15」,「001」 -> 非前缀
//   i=3 (「00153」) : 检查 「15」(否), 「001」(是前缀!) -> 立即返回 false。
// 【复杂度分析】
// 时间复杂度：O(n^2 * m + n log n)，其中 n 为号码数量，m 为平均号码长度。
// 空间复杂度：O(log n)，为排序所需的栈空间。
// ============================================================================
// clang-format on

#include <ranges>

class Solution {
public:
    bool phonePrefix(vector<string>& numbers) {
        // 按字符串长度升序排序，确保前缀候选一定出现在当前串之前
        ranges::sort(numbers, [](const string& a, const string& b) {
            return a.size() < b.size();
        });
        for (int i = 0; i < numbers.size(); i++) {
            // 检查前 i 个更短字符串中是否存在当前串的前缀
            if (ranges::any_of(numbers | views::take(i), [&](const string& t) {
                    return numbers[i].starts_with(t);
                })) {
                // 发现前缀冲突立即返回 false
                return false;
            }
        }
        return true;
    }
};
