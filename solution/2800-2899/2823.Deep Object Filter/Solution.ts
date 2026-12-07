// ============================================================================
// 2823. 深度对象筛选 - 方法一：递归 DFS
//
// 【题目描述】
// 给定一个对象 obj 和一个函数 fn，返回一个经过筛选的对象 filteredObject。
//
// 函数 deepFilter 应该在对象 obj 上执行深度筛选操作。深度筛选操作应该移除筛选函数 fn 输出为 false 的属性，以及在键被移除后仍然存在的任何空对象或数组。
//
// 如果深度筛选操作导致对象或数组为空，没有剩余属性，deepFilter 应该返回 undefined，表示在 filteredObject 中没有有效数据。
//
// 示例 1：
//
// 输入：
// obj = [-5, -4, -3, -2, -1, 0, 1],
// fn = (x) => x > 0
// 输出：[1]
// 解释：所有不大于 0 的值都被移除。
//
// 示例 2：
//
// 输入：
// obj = {"a": 1, "b": "2", "c": 3, "d": "4", "e": 5, "f": 6, "g": {"a": 1}},
// fn = (x) => typeof x === "string"
// 输出：{"b":"2","d":"4"}
// 解释：所有值不是字符串的键都被移除。在筛选过程中移除键后，任何导致为空的对象也被移除。
//
// 示例 3：
//
// 输入：
// obj = [-1, [-1, -1, 5, -1, 10], -1, [-1], [-5]],
// fn = (x) => x > 0
// 输出：[[5,10]]
// 解释：所有不大于 0 的值都被移除。在筛选过程中移除值后，任何导致为空的数组也被移除。
//
// 示例 4：
//
// 输入：
// obj = [[[[5]]]],
// fn = (x) => Array.isArray(x)
// 输出：undefined
//
// 提示：
//
// - fn 是一个返回布尔值的函数
//
// - obj 是一个有效的 JSON 对象
//
// - 2 <= JSON.stringify(obj).length <= 10**5
//
// 【算法思路】
// 定义递归函数 dfs(data) 对任意嵌套结构执行自底向上的深度筛选。
// 若 data 是数组，递归处理每个元素并过滤掉 undefined，结果非空则返回新数组，否则返回 undefined。
// 若 data 是非空普通对象，遍历键值对递归筛选并仅保留非 undefined 属性，结果非空则返回新对象，否则返回 undefined；基础类型叶子节点直接按 fn(data) 决定去留。
//
// 【图示推演】
// obj = [-1, [-1, 5, 10], [-5]], fn = x => x > 0
// dfs([-1, 5, 10]) -> [5, 10] (非空保留)
// dfs([-5])        -> []      -> 返回 undefined (空数组移除)
// 顶层过滤 [-1->undef, [5,10], undef] -> 最终返回 [[5, 10]]
//
// 【复杂度分析】
// 时间复杂度 O(n)，空间复杂度 O(n)，其中 n 为嵌套结构中的总节点数。
// ============================================================================

function deepFilter(obj: Record<string, any>, fn: Function): Record<string, any> | undefined {
    const set = (target: Record<string, any>, key: string, value: any) => {
        Object.defineProperty(target, key, {
            value,
            writable: true,
            enumerable: true,
            configurable: true,
        });
    };
    const dfs = (data: any): any => {
        if (Array.isArray(data)) {
            // 递归筛选数组元素并丢弃 undefined，若变为空数组则返回 undefined
            const res = data.map(dfs).filter((item: any) => item !== undefined);
            return res.length > 0 ? res : undefined;
        }
        if (typeof data === 'object' && data !== null) {
            const res: Record<string, any> = {};
            for (const [key, value] of Object.entries(data)) {
                // 递归筛选对象属性值，仅保留非 undefined 的键值对
                const filteredValue = dfs(value);
                if (filteredValue !== undefined) {
                    set(res, key, filteredValue);
                }
            }
            return Object.keys(res).length > 0 ? res : undefined;
        }
        // 叶子节点直接根据谓词 fn 判断是否保留
        return fn(data) ? data : undefined;
    };

    return dfs(obj);
}
