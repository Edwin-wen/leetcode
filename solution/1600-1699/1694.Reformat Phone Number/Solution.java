// clang-format off
// ============================================================================
// 1694. 重新格式化电话号码 - 方法一：简单模拟
// 【算法思路】
// 先过滤掉字符串中的所有空格和破折号，得到纯数字串，记长度为 n。
// 每 3 位分为一组；若 n % 3 == 1，则将最后 4 位拆成两个 2 位组（把前一组截成前 2 位，再追加后 2 位）；若 n % 3 == 2，则追加最后 2 位；最后用破折号拼接所有组。
// 【图示推演】
// 以 number = 「123 4-567」 为例：
// 1. 清洗 -> 「1234567」，n = 7
// 2. 每 3 位分组 -> [「123」, 「456」]
// 3. n % 3 == 1 -> 调整最后一组为 「45」，追加 「67」 -> [「123」, 「45」, 「67」]
// 4. 拼接 -> 「123-45-67」
// 【复杂度分析】
// 时间复杂度：O(n)；空间复杂度：O(n)，其中 n 为字符串长度。
// ============================================================================
// clang-format on

class Solution {
    public String reformatNumber(String number) {
        // 去除字符串中的破折号和空格
        number = number.replace("-", "").replace(" ", "");
        int n = number.length();
        List<String> ans = new ArrayList<>();
        for (int i = 0; i < n / 3; ++i) {
            // 每 3 位截取为一组
            ans.add(number.substring(i * 3, i * 3 + 3));
        }
        // 若余 1 位，将最后 4 位拆为 2 + 2 两组
        if (n % 3 == 1) {
            ans.set(ans.size() - 1, ans.get(ans.size() - 1).substring(0, 2));
            ans.add(number.substring(n - 2));
        } else if (n % 3 == 2) {
            ans.add(number.substring(n - 2));
        }
        return String.join("-", ans);
    }
}