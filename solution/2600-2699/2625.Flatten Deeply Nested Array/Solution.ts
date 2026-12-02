// ============================================================================
// 2625. 扁平化嵌套数组 - 方法一：递归
// 【算法思路】
// 使用递归按层展开多维数组：若剩余可展开深度 n 为 0，说明不再需要扁平化，直接返回当前数组。
// 否则遍历当前数组中的每个元素 x：若 x 是子数组且 n > 0，则递归调用 flat(x, n - 1) 并将结果展开追加到 ans；否则直接将 x 追加到 ans。
// 【图示推演】
// 以 arr = [1, [2, [3]], 4], n = 1 为例：
//   flat([1, [2, [3]], 4], 1):
//     x = 1       → 非数组，ans = [1]
//     x = [2,[3]] → 数组，递归 flat([2, [3]], 0) 直接返回 [2, [3]]，展开追加 → ans = [1, 2, [3]]
//     x = 4       → 非数组，ans = [1, 2, [3], 4]
// 【复杂度分析】
// 时间复杂度：O(N)，N 为所有被访问到的元素总数，每个元素至多被复制一次。
// 空间复杂度：O(N)，结果数组与递归调用栈共占用 O(N) 空间。
// ============================================================================

type MultiDimensionalArray = (number | MultiDimensionalArray)[];

var flat = function (arr: MultiDimensionalArray, n: number): MultiDimensionalArray {
    // 剩余展开深度为 0 时终止递归，原样返回当前数组
    if (!n) {
        return arr;
    }
    const ans: MultiDimensionalArray = [];
    for (const x of arr) {
        // 遇到子数组且仍有剩余深度时，递归扁平化一层并展开结果
        if (Array.isArray(x) && n) {
            ans.push(...flat(x, n - 1));
        } else {
            // 普通数字元素直接追加到结果数组
            ans.push(x);
        }
    }
    return ans;
};
