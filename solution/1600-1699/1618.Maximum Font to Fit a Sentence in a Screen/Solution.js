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

/**
 * // This is the FontInfo's API interface.
 * // You should not implement it, or speculate about its implementation
 * function FontInfo() {
 *
 *		@param {number} fontSize
 *		@param {char} ch
 *     	@return {number}
 *     	this.getWidth = function(fontSize, ch) {
 *      	...
 *     	};
 *
 *		@param {number} fontSize
 *     	@return {number}
 *     	this.getHeight = function(fontSize) {
 *      	...
 *     	};
 * };
 */
/**
 * @param {string} text
 * @param {number} w
 * @param {number} h
 * @param {number[]} fonts
 * @param {FontInfo} fontInfo
 * @return {number}
 */
var maxFont = function (text, w, h, fonts, fontInfo) {
    const check = function (size) {
        // 若当前字号高度超出 h 直接返回 false
        if (fontInfo.getHeight(size) > h) {
            return false;
        }
        let width = 0;
        for (const c of text) {
            width += fontInfo.getWidth(size, c);
        }
        return width <= w;
    };
    let left = 0;
    let right = fonts.length - 1;
    while (left < right) {
        // 向上取整计算中点，二分查找最大可行字号
        const mid = (left + right + 1) >> 1;
        if (check(fonts[mid])) {
            left = mid;
        } else {
            right = mid - 1;
        }
    }
    // 最终检验 fonts[left] 是否可行，不可行则返回 -1
    return check(fonts[left]) ? fonts[left] : -1;
};
