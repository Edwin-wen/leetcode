// ============================================================================
// 2631. 分组 - 方法一：一次归约（原型安全）
// 【题目描述】
// 请你编写一段可应用于所有数组的代码，使任何数组调用 array. groupBy(fn) 方法时，它返回对该数组 分组后 的结果。
//
// 数组 分组 是一个对象，其中的每个键都是 fn(arr[i]) 的输出的一个数组，该数组中含有原数组中具有该键的所有项。
//
// 提供的回调函数 fn 将接受数组中的项并返回一个字符串类型的键。
//
// 每个值列表的顺序应该与元素在数组中出现的顺序相同。任何顺序的键都是可以接受的。
//
// 请在不使用 lodash 的 _.groupBy 函数的前提下解决这个问题。
//
// 示例 1：
//
// 输入：
// array = [
// {"id":"1"},
// {"id":"1"},
// {"id":"2"}
// ],
// fn = function (item) {
// return item.id;
// }
// 输出：
// {
// "1": [{"id": "1"}, {"id": "1"}],
// "2": [{"id": "2"}]
// }
// 解释：
// 输出来自函数 array.groupBy(fn)。
// 分组选择方法是从数组中的每个项中获取 "id" 。
// 有两个 "id" 为 1 的对象。所以将这两个对象都放在第一个数组中。
// 有一个 "id" 为 2 的对象。所以该对象被放到第二个数组中。
//
// 示例 2：
//
// 输入：
// array = [
// [1, 2, 3],
// [1, 3, 5],
// [1, 5, 9]
// ]
// fn = function (list) {
// return String(list[0]);
// }
// 输出：
// {
// "1": [[1, 2, 3], [1, 3, 5], [1, 5, 9]]
// }
// 解释：
// 数组可以是任何类型的。在本例中，分组选择方法是将键定义为数组中的第一个元素。
// 所有数组的第一个元素都是1，所以它们被组合在一起。
// {
// "1": [[1, 2, 3], [1, 3, 5], [1, 5, 9]]
// }
//
// 示例 3：
//
// 输出：
// array = [1, 2, 3, 4, 5, 6, 7, 8, 9, 10]
// fn = function (n) {
// return String(n > 5);
// }
// 输入：
// {
// "true": [6, 7, 8, 9, 10],
// "false": [1, 2, 3, 4, 5]
// }
// 解释：
// 分组选择方法是根据每个数字是否大于 5 来分割数组。
//
// 提示：
//
// - 0 <= array.length <= 10^5
//
// - fn 返回一个字符串
//
// 【算法思路】
// 使用 Array.prototype.reduce 一次遍历数组，对每个元素 item 计算分组键 key = fn(item)。
// 为避免 key 与 Object.prototype 上的属性名（如 toString、__proto__）冲突，使用 Object.prototype.hasOwnProperty.call 检测自有属性，并通过 getOwnPropertyDescriptor / defineProperty 安全地读取或初始化分组数组。
// 【图示推演】
// 以 array = [{id:「1」}, {id:「1」}, {id:「2」}], fn = item => item.id 为例：
//   初始: acc = {}
//   元素0: key=「1」不存在 → acc[「1」] = [{id:「1」}]
//   元素1: key=「1」已存在 → acc[「1」].push({id:「1」})
//   元素2: key=「2」不存在 → acc[「2」] = [{id:「2」}]
// 【复杂度分析】
// 时间复杂度：O(n)，n 为数组长度，每个元素仅计算一次键并追加到对应数组。
// 空间复杂度：O(n)，结果对象中保存了原数组的全部 n 个元素引用。
// ============================================================================

declare global {
    interface Array<T> {
        groupBy(fn: (item: T) => string): Record<string, T[]>;
    }
}

Array.prototype.groupBy = function (fn) {
    // 使用 reduce 从空对象开始累积各分组结果
    return this.reduce((acc, item) => {
        const key = fn(item);
        // 用 hasOwnProperty 判断是否为自有键，防止与原型链属性冲突
        if (Object.prototype.hasOwnProperty.call(acc, key)) {
            own(acc, key).push(item);
        } else {
            // 首次遇到该分组键时，通过 defineProperty 定义新分组数组
            set(acc, key, [item]);
        }
        return acc;
    }, {});
};

function own(target: object, key: PropertyKey) {
    return Object.getOwnPropertyDescriptor(target, key)?.value;
}

function set(target: object, key: PropertyKey, value: unknown) {
    // 使用 Object.defineProperty 安全写入自有属性，避免 __proto__ 原型污染
    Object.defineProperty(target, key, {
        value,
        writable: true,
        enumerable: true,
        configurable: true,
    });
}

/**
 * [1,2,3].groupBy(String) // {"1":[1],"2":[2],"3":[3]}
 */
