// clang-format off
// ============================================================================
// 899. 有序队列 - 方法一：分情况判断
//
// 【算法思路】
// 当 k == 1 时，每次只能把首字符移到字符串末尾，这等价于对字符串进行循环左移，总共只有 n 种不同状态，枚举所有旋转结果并取字典序最小者即可。
// 当 k > 1 时，可以利用前 k 个位置作为中转站：先将任意相邻两字符之前的字符轮流移到末尾使其暴露在前两位，再颠倒这两字符顺序移至末尾，随后复原其余字符。
// 因此 k > 1 时可实现任意相邻字符交换（等价于冒泡排序能力），字符串可以重排成任意排列，直接返回升序排序后的字符串即可。
//
// 【图示推演】
// 1) k = 1, s = 「cba」：
//    初始 「cba」 -> 轮转1次 「bac」 -> 轮转2次 「acb」，最小为 「acb」。
// 2) k = 3, s = 「baaca」：
//    k > 1 允许任意相邻交换，直接按字符升序重排得到 「aaabc」。
//
// 【复杂度分析】
// 时间复杂度 O(n^2)（k == 1 时比较 n 次长度为 n 的字符串；k > 1 时排序为 O(n log n)），空间复杂度 O(n)。
// ============================================================================
// clang-format on

class Solution {
    public String orderlyQueue(String s, int k) {
        // k == 1 时只能循环轮转，枚举所有 n - 1 次左移后的字典序最小值
        if (k == 1) {
            String ans = s;
            StringBuilder sb = new StringBuilder(s);
            for (int i = 0; i < s.length() - 1; ++i) {
                // 每次将首字符追加到末尾并删除首字符，完成一次循环左移
                sb.append(sb.charAt(0)).deleteCharAt(0);
                if (sb.toString().compareTo(ans) < 0) {
                    ans = sb.toString();
                }
            }
            return ans;
        }
        // k > 1 时可实现任意相邻交换，直接对字符数组升序排序返回
        char[] cs = s.toCharArray();
        Arrays.sort(cs);
        return String.valueOf(cs);
    }
}