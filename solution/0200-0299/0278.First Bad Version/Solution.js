// ============================================================================
// 278. 第一个错误的版本 - 方法一：二分查找左边界
//
// 【题目描述】
// 你是产品经理，目前正在带领一个团队开发新的产品。不幸的是，你的产品的最新版本没有通过质量检测。由于每个版本都是基于之前的版本开发的，所以错误的版本之后的所有版本都是错的。
//
// 假设你有 n 个版本 [1, 2, ..., n]，你想找出导致之后所有版本出错的第一个错误的版本。
//
// 你可以通过调用 bool isBadVersion(version) 接口来判断版本号 version 是否在单元测试中出错。实现一个函数来查找第一个错误的版本。你应该尽量减少对调用 API 的次数。
//
// 示例 1：
//
// 输入：n = 5, bad = 4
// 输出：4
// 解释：
// 调用 isBadVersion(3) -> false
// 调用 isBadVersion(5) -> true
// 调用 isBadVersion(4) -> true
// 所以，4 是第一个错误的版本。
//
// 示例 2：
//
// 输入：n = 1, bad = 1
// 输出：1
//
// 提示：
//
// - 1 <= bad <= n <= 2^31 - 1
//
// 【算法思路】
// 由于错误版本之后的所有版本均会出错，版本序列在好坏属性上呈现出「前半段全 false、后半段全 true」的单调二段性。
// 在闭区间 [1, n] 上使用二分查找定位第一个使 isBadVersion(mid) 为 true 的位置（左边界）：
// 取中点 mid = l + (r - l) / 2（或无符号右移以防 l + r 溢出）。若 isBadVersion(mid) 为 true，说明第一个错误版本在 [l, mid] 之间，令 r = mid；否则必在 [mid + 1, r] 之间，令 l = mid + 1。当 l == r 时即为答案。
//
// 【图示推演】
// 以 n = 5, bad = 4 为例（版本序列：[F, F, F, T, T]）：
//   初始 l=1, r=5
//   轮 1: mid = 3 -> isBadVersion(3)=false => l = 4, r = 5
//   轮 2: mid = 4 -> isBadVersion(4)=true  => l = 4, r = 4
//   l == r == 4 退出 => 返回 4
//
// 【复杂度分析】
// 时间复杂度：O(log n)，每次查询将搜索区间折半，最小化 API 调用次数。
// 空间复杂度：O(1)，仅使用常数辅助变量。
// ============================================================================

/**
 * Definition for isBadVersion()
 *
 * @param {integer} version number
 * @return {boolean} whether the version is bad
 * isBadVersion = function(version) {
 *     ...
 * };
 */

/**
 * @param {function} isBadVersion()
 * @return {function}
 */
var solution = function (isBadVersion) {
    /**
     * @param {integer} n Total versions
     * @return {integer} The first bad version
     */
    return function (n) {
        // 设定闭区间左右指针 [1, n]
        let [l, r] = [1, n];
        while (l < r) {
            // 无符号右移 >>> 1 在 32 位整数范围内安全求下中位点
            const mid = (l + r) >>> 1;
            if (isBadVersion(mid)) {
                // 若 mid 为坏版本则收缩右界到 mid，否则左界移到 mid + 1
                r = mid;
            } else {
                l = mid + 1;
            }
        }
        return l;
    };
};
