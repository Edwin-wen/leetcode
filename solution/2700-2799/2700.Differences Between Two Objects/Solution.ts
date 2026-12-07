// ============================================================================
// 2700. 两个对象之间的差异 - 方法一：递归深度比较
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
