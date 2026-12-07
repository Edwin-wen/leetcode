// clang-format off
// ============================================================================
// 1618. 找出适应屏幕的最大字号 - 方法一：二分查找
// 【题目描述】
// 给定一个字符串 text。并能够在 宽为 w 高为 h 的屏幕上显示该文本。
//
// 字体数组中包含按升序排列的可用字号，您可以从该数组中选择任何字体大小。
//
// 您可以使用FontInfo接口来获取任何可用字体大小的任何字符的宽度和高度。
//
// FontInfo接口定义如下：
//
// interface FontInfo {
//  // 返回 fontSize 大小的字符 ch 在屏幕上的宽度。
//  // 每调用该函数复杂度为 O(1)
// public int getWidth(int fontSize, char ch);
//
//  // 返回 fontSize 大小的任意字符在屏幕上的高度。
//  // 每调用该函数复杂度为 O(1)
// public int getHeight(int fontSize);
// }
//
// 一串字符的文本宽度应该是 每一个字符 在对应字号(fontSize)下返回的宽度getWidth(fontSize, text[i])的 总和 。对应字号的文本高度可由 getHeight(fontSize) 计算得到。
//
// 请注意：文本最多只能排放一排
//
// 如果使用相同的参数调用 getHeight 或 getWidth ，则可以保证 FontInfo 将返回相同的值。
//
// 同时，对于任何字体大小的 fontSize 和任何字符 ch ：
//
// - getHeight(fontSize) <= getHeight(fontSize+1)
//
// - getWidth(fontSize, ch) <= getWidth(fontSize+1, ch)
//
// 返回可用于在屏幕上显示文本的最大字体大小。如果文本不能以任何字体大小显示，则返回-1。
//
// 示例 1:
//
// 输入: text = "helloworld", w = 80, h = 20, fonts = [6,8,10,12,14,16,18,24,36]
// 输出: 6
//
// 示例 2：
//
// 输入: text = "leetcode", w = 1000, h = 50, fonts = [1,2,4]
// 输出: 4
//
// 示例 3：
//
// 输入: text = "easyquestion", w = 100, h = 100, fonts = [10,15,20,25]
// 输出: -1
//
// 注意:
//
// - 1 <= text.length <= 50000
//
// - text 只包含小写字母
//
// - 1 <= w <= 10^7
//
// - 1 <= h <= 10^4
//
// - 1 <= fonts.length <= 10^5
//
// - 1 <= fonts[i] <= 10^5
//
// - fonts 已经按升序排序，且不包含重复项。
//
// 【算法思路】
// 可用字号数组 fonts 按升序排列，且字号越大字符高度与总宽度单调不减，因此「能否在 w x h 屏幕中显示」具有单调性。
// 在下标区间 [0, len(fonts) - 1] 上二分查找满足条件的最大下标：取上中点 mid，若 fonts[mid] 的高度不超过 h 且所有字符宽度之和不超过 w，则收缩左边界 left = mid，否则 right = mid - 1；最后检验 fonts[left] 是否可行。
// 【图示推演】
// 以 fonts = [6, 8, 10, 12], 最大可行字号为 10 为例：
// 初始 left = 0, right = 3 -> mid = 2 (字号 10)，check(10) = true -> left = 2
// left = 2, right = 3 -> mid = 3 (字号 12)，check(12) = false -> right = 2
// 循环结束 left = 2，验证 check(fonts[2]) = true -> 返回 10
// 【复杂度分析】
// 时间复杂度：O(m log n)，其中 m 为文本长度，n 为字号数组长度，二分 O(log n) 次，每次校验 O(m)。
// 空间复杂度：O(1)，仅使用常数级额外变量。
// ============================================================================
// clang-format on

/**
 * // This is the FontInfo's API interface.
 * // You should not implement it, or speculate about its implementation
 * interface FontInfo {
 *     // Return the width of char ch when fontSize is used.
 *     public int getWidth(int fontSize, char ch) {}
 *     // Return Height of any char when fontSize is used.
 *     public int getHeight(int fontSize)
 * }
 */
class Solution {
    public int maxFont(String text, int w, int h, int[] fonts, FontInfo fontInfo) {
        int left = 0, right = fonts.length - 1;
        while (left < right) {
            // 向上取中点，查找满足条件的最大字号下标
            int mid = (left + right + 1) >> 1;
            if (check(text, fonts[mid], w, h, fontInfo)) {
                left = mid;
            } else {
                right = mid - 1;
            }
        }
        // 校验最终候选字号，若连最小字号也放不下则返回 -1
        return check(text, fonts[left], w, h, fontInfo) ? fonts[left] : -1;
    }

    private boolean check(String text, int size, int w, int h, FontInfo fontInfo) {
        // 校验字符高度与文本总宽度是否均在屏幕范围内
        if (fontInfo.getHeight(size) > h) {
            return false;
        }
        int width = 0;
        for (char c : text.toCharArray()) {
            width += fontInfo.getWidth(size, c);
        }
        return width <= w;
    }
}