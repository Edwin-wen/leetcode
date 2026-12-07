// clang-format off
// ============================================================================
// 3941. 密码强度 - 方法一：哈希表
//
// 【算法思路】
// 每个不同字符无论出现多少次都只贡献一次分数，因此先将字符串中的所有字符放入哈希集合去重。
// 随后遍历去重后的字符集合，按字符类别累加对应分值：小写字母 +1、大写字母 +2、数字 +3、其余特殊字符 +5。
//
// 【图示推演】
// 示例：password = 「bbB11#」
// 去重集合：{'b', 'B', '1', '#'}
//   'b' (小写) -> +1
//   'B' (大写) -> +2
//   '1' (数字) -> +3
//   '#' (特殊) -> +5 => 总强度 1 + 2 + 3 + 5 = 11
//
// 【复杂度分析】
// 时间复杂度：O(n)，其中 n 为密码长度，建集合和遍历不同字符均为线性时间。
// 空间复杂度：O(m)，其中 m 为不同字符种数（不超过字符集大小 66）。
// ============================================================================
// clang-format on

class Solution {
    public int passwordStrength(String password) {
        // 利用流操作将密码字符收集到 Set 中去重
        var st = password.chars().mapToObj(c -> (char) c).collect(Collectors.toSet());

        int ans = 0;

        for (char ch : st) {
            // 按小写、大写、数字及特殊字符规则累加分值
            if (Character.isLowerCase(ch)) {
                ans += 1;
            } else if (Character.isUpperCase(ch)) {
                ans += 2;
            } else if (Character.isDigit(ch)) {
                ans += 3;
            } else {
                ans += 5;
            }
        }

        // 返回总强度
        return ans;
    }
}