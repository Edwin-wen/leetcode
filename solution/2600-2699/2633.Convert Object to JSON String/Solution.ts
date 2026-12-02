// ============================================================================
// 2633. 将对象转换为 JSON 字符串 - 方法一：按类型递归序列化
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
