// ============================================================================
// 2631. 分组 - 方法一：一次归约（原型安全）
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
