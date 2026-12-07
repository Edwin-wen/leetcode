// ============================================================================
// 2804. 数组原型的 forEach 方法 - 方法一：遍历与上下文绑定
//
// 【算法思路】
// 在 Array.prototype 上自定义 forEach(callback, context) 方法。
// 使用下标 i 从 0 遍历到 this.length - 1，每次通过 Function.prototype.call 将 context 绑定为 callback 内部的 this。
// 依次传入当前元素 this[i]、当前下标 i 以及原数组 this 本身。
//
// 【图示推演】
// arr = [1, 2, 3], context = {c: true}
// i=0: callback.call(context, 1, 0, arr)
// i=1: callback.call(context, 2, 1, arr)
// i=2: callback.call(context, 3, 2, arr)
//
// 【复杂度分析】
// 时间复杂度 O(n)（不计回调函数自身开销），空间复杂度 O(1)，其中 n 为数组长度。
// ============================================================================

Array.prototype.forEach = function (callback: Function, context: any): void {
    // 按顺序遍历数组中的每个元素
    for (let i = 0; i < this.length; ++i) {
        // 使用 call 绑定上下文 context，并传入元素值、下标和数组本身
        callback.call(context, this[i], i, this);
    }
};

/**
 *  const arr = [1,2,3];
 *  const callback = (val, i, arr) => arr[i] = val * 2;
 *  const context = {"context":true};
 *
 *  arr.forEach(callback, context)
 *
 *  console.log(arr) // [2,4,6]
 */
