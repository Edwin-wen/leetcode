// ============================================================================
// 2633. 将对象转换为 JSON 字符串 - 方法一：按类型递归序列化
// 【题目描述】
// 现给定一个值，返回该值的有效 JSON 字符串。你可以假设这个值只包括字符串、整数、数组、对象、布尔值和 null。返回的字符串不能包含额外的空格。键的返回顺序应该与 Object.keys() 的顺序相同。
//
// 请你在不使用内置方法 JSON.stringify 的前提下解决这个问题。
//
// 示例 1：
//
// 输入：object = {"y":1,"x":2}
// 输出：{"y":1,"x":2}
// 解释：
// 返回该对象的 JSON 表示形式。
// 注意，键的返回顺序应该与 Object.keys() 的顺序相同。
//
// 示例 2：
//
// 输入：object = {"a":"str","b":-12,"c":true,"d":null}
// 输出：{"a":"str","b":-12,"c":true,"d":null}
// 解释：
// JSON 的基本类型是字符串、数字型、布尔值和 null。
//
// 示例 3：
//
// 输入：object = {"key":{"a":1,"b":[{},null,"Hello"]}}
// 输出：{"key":{"a":1,"b":[{},null,"Hello"]}}
// 解释：
// 对象和数组可以包括其他对象和数组。
//
// 示例 4：
//
// 输入：object = true
// 输出：true
// 解释：
// 基本类型是有效的输入
//
// 提示：
//
// - value 是一个有效的 JSON 值
//
// - 1 <= JSON.stringify(object).length <= 10^5
//
// - maxNestingLevel <= 1000
//
// - 所有字符串只包含字母数字字符
//
// 【算法思路】
// 根据 JSON 语法规范对不同类型分情况处理：null 返回 「null」，字符串用双引号包裹，数字与布尔值直接调用 toString()。
// 对于数组，递归序列化每个元素并用逗号拼接后包裹在方括号中；对于普通对象，通过 Object.entries 保持 Object.keys 顺序，递归序列化键和值并用冒号、逗号拼接后包裹在花括号中。
// 【图示推演】
// 以 object = {a: 1, b: [true, null]} 为例：
//   顶层对象 → 遍历键值对 (a, 1) 与 (b, [true, null])
//   键 a 值 1 → 「a」:1
//   键 b 值 [true, null] → 递归数组 → [true,null]
//   合并返回 → {「a」:1,「b」:[true,null]}
// 【复杂度分析】
// 时间复杂度：O(n)，n 为输出 JSON 字符串的总长度，每个节点与字符仅处理一次。
// 空间复杂度：O(n)，用于存储结果字符串及 O(d) 递归调用栈（d 为最大嵌套深度）。
// ============================================================================

function jsonStringify(object: any): string {
    // 优先特判 null（因 typeof null === 'object'）
    if (object === null) {
        return 'null';
    }
    // 字符串值按 JSON 规范用双引号包裹
    if (typeof object === 'string') {
        return `"${object}"`;
    }
    if (typeof object === 'number' || typeof object === 'boolean') {
        return object.toString();
    }
    // 数组递归序列化每个元素，用逗号连接并加上方括号
    if (Array.isArray(object)) {
        return `[${object.map(jsonStringify).join(',')}]`;
    }
    // 普通对象按 Object.entries 顺序递归序列化键值对并加上花括号
    if (typeof object === 'object') {
        return `{${Object.entries(object)
            .map(([key, value]) => `${jsonStringify(key)}:${jsonStringify(value)}`)
            .join(',')}}`;
    }
    return '';
}
