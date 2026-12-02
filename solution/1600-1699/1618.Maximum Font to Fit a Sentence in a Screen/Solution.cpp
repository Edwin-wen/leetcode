// clang-format off
// ============================================================================
// 1618. 找出适应屏幕的最大字号 - 方法一：二分查找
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
 * class FontInfo {
 *   public:
 *     // Return the width of char ch when fontSize is used.
 *     int getWidth(int fontSize, char ch);
 *
 *     // Return Height of any char when fontSize is used.
 *     int getHeight(int fontSize)
 * };
 */
class Solution {
public:
    int maxFont(string text, int w, int h, vector<int>& fonts, FontInfo fontInfo) {
        auto check = [&](int size) {
            // 先检查字高是否超过屏幕高度 h，超限直接剪枝
            if (fontInfo.getHeight(size) > h) return false;
            int width = 0;
            for (char& c : text) {
                width += fontInfo.getWidth(size, c);
            }
            return width <= w;
        };
        int left = 0, right = fonts.size() - 1;
        while (left < right) {
            // 向上取整求中点，避免 left = mid 时死循环
            int mid = (left + right + 1) >> 1;
            if (check(fonts[mid])) {
                left = mid;
            } else {
                right = mid - 1;
            }
        }
        // 最后验证最终落点 fonts[left] 是否满足屏幕限制
        return check(fonts[left]) ? fonts[left] : -1;
    }
};