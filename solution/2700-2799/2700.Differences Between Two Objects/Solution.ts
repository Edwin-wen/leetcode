// ============================================================================
// 2700. 两个对象之间的差异 - 方法一：递归深度比较
//
// 【题目描述】
// 请你编写一个函数，它接收两个深度嵌套的对象或数组 obj1 和 obj2 ，并返回一个新对象表示它们之间差异。
//
// 该函数应该比较这两个对象的属性，并识别任何变化。返回的对象应仅包含从 obj1 到 obj2 的值不同的键。
//
// 对于每个变化的键，值应表示为一个数组 [obj1 value, obj2 value] 。不存在于一个对象中但存在于另一个对象中的键不应包含在返回的对象中。在比较两个数组时，数组的索引被视为它们的键。最终结果应是一个深度嵌套的对象，其中每个叶子的值都是一个差异数组。
//
// 你可以假设这两个对象都是 JSON.parse 的输出结果。
//
// 示例 1：
//
// 输入：
// obj1 = {}
// obj2 = {
// "a": 1,
// "b": 2
// }
// 输出：{}
// 解释：obj1没有进行任何修改。obj2中出现了新的键 "a" 和 "b" ，但添加或删除的键应该被忽略。
//
// 示例 2：
//
// 输入：
// obj1 = {
// "a": 1,
// "v": 3,
// "x": [],
// "z": {
// "a": null
// }
// }
// obj2 = {
// "a": 2,
// "v": 4,
// "x": [],
// "z": {
// "a": 2
// }
// }
// 输出：
// {
// "a": [1, 2],
// "v": [3, 4],
// "z": {
// "a": [null, 2]
// }
// }
// 解释：键 "a"、"v" 和 "z" 都有变化。"a" 从 1 变为 2，"v" 从 3 变为 4 ，"z" 的子对象 "a" 从 null 变为 2。
//
// 示例 3：
//
// 输入：
// obj1 = {
// "a": 5,
// "v": 6,
// "z": [1, 2, 4, [2, 5, 7]]
// }
// obj2 = {
// "a": 5,
// "v": 7,
// "z": [1, 2, 3, [1]]
// }
// 输出：
// {
// "v": [6, 7],
// "z": {
// "2": [4, 3],
// "3": {
// "0": [2, 1]
// }
// }
// }
// 解释：在 obj1 和 obj2 中，键 "v" 和 "z" 的值不同。"a" 被忽略，因为值没有变化。在键 "z" 中，有一个嵌套的数组。数组被视为对象，其中索引被视为键。数组发生了两处变化：z[2] 和 z[3][0]。z[0] 和 z[1] 没有变化，因此没有包含在结果中。z[3][1] 和 z[3][2] 被删除，因此也没有包含在结果中。
//
// 示例 4：
//
// 输入：
// obj1 = {
// "a": {"b": 1},
// }
// obj2 = {
// "a": [5],
// }
// 输出：
// {
// "a": [{"b": 1}, [5]]
// }
// 解释：键 "a" 在两个对象中都存在。但由于两个相关值具有不同的类型，所以它们被放置在差异数组中。
//
// 示例 5：
//
// 输入：
// obj1 = {
// "a": [1, 2, {}],
// "b": false
// }
// obj2 = {
// "b": false,
// "a": [1, 2, {}]
// }
// 输出：
// {}
// 解释：除了键的顺序不同之外，两个对象是相同的，因此返回一个空对象。
//
// 提示：
//
// - obj1 和 obj2 都是有效的 JSON 对象或数组
//
// - 2 <= JSON.stringify(obj1).length <= 10^4
//
// - 2 <= JSON.stringify(obj2).length <= 10^4
//
// 【算法思路】
// 递归比较 obj1 与 obj2：首先用 Object.prototype.toString 提取精确类型标签（区分 Array 与普通 Object、null 等），若类型不同直接返回差异对 [obj1, obj2]。
// 若同为原始标量值，相等返回空对象 {}，不等返回 [obj1, obj2]；若同为对象或数组，仅遍历双方共有的键（忽略仅在一侧存在的键），递归计算子差异 subDiff，仅当 subDiff 非空时写入结果对象。
//
// 【图示推演】
// 示例：obj1 = {a: 1, x: [], z: {a: null}}, obj2 = {a: 2, x: [], z: {a: 2}}
// 1. key='a': 1 vs 2（同类型标量不等）-> diff.a = [1, 2]
// 2. key='x': [] vs []（共有键为空）-> subDiff = {}，不写入 diff
// 3. key='z': 递归比较 {a: null} vs {a: 2} -> subDiff = {a: [null, 2]}，写入 diff.z
// 最终返回 {a: [1, 2], z: {a: [null, 2]}}
//
// 【复杂度分析】
// - 时间复杂度：O(N)，N 为两个 JSON 对象共有结构的总节点数。
// - 空间复杂度：O(D + N)，D 为嵌套深度（递归栈），N 为返回差异对象的大小。
// ============================================================================

function objDiff(obj1: any, obj2: any): any {
    // 精确类型不同（如数组与普通对象、null 与数字）直接作为叶子差异返回
    if (type(obj1) !== type(obj2)) return [obj1, obj2];
    // 原始类型值相等返回空对象，不等返回 [obj1, obj2]
    if (!isObject(obj1)) return obj1 === obj2 ? {} : [obj1, obj2];
    const diff: Record<string, unknown> = {};
    for (const key of Object.keys(obj1)) {
        // 按题意忽略只存在于单个对象中的键，只比较双方共有的键
        if (!Object.prototype.hasOwnProperty.call(obj2, key)) {
            continue;
        }
        const subDiff = objDiff(own(obj1, key), own(obj2, key));
        // 仅当子差异非空时才将该键写入结果对象
        if (Object.keys(subDiff).length) {
            set(diff, key, subDiff);
        }
    }
    return diff;
}

function own(target: object, key: string) {
    return Object.getOwnPropertyDescriptor(target, key)?.value;
}

function set(target: object, key: string, value: unknown) {
    Object.defineProperty(target, key, {
        value,
        writable: true,
        enumerable: true,
        configurable: true,
    });
}

function type(obj: unknown): string {
    return Object.prototype.toString.call(obj).slice(8, -1);
}

function isObject(obj: unknown): obj is Record<string, unknown> {
    return typeof obj === 'object' && obj !== null;
}
