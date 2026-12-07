// ============================================================================
// 2675. 将对象数组转换为矩阵 - 方法一：DFS 路径扁平化
//
// 【算法思路】
// 对数组中每个对象执行深度优先搜索（DFS），递归拼接点分路径 key.k，将所有原始类型叶子节点扁平化为 { path: value } 列表。
// 汇总全部对象中出现过的所有路径键，去重并按字典序升序排序作为矩阵第一行表头；再逐行按表头顺序查找对应键值，缺失则填入空字符串。
//
// 【图示推演】
// 示例：arr = [{a: {b: 1, c: 2}}, {a: {b: 3, d: 4}}]
// 1. DFS 展开每行：
//    row0 -> [{'a.b': 1}, {'a.c': 2}]
//    row1 -> [{'a.b': 3}, {'a.d': 4}]
// 2. 收集并排序所有键：keys = ['a.b', 'a.c', 'a.d']
// 3. 按 keys 填表：[['a.b','a.c','a.d'], [1, 2, ''], [3, '', 4]]
//
// 【复杂度分析】
// - 时间复杂度：O(N * K + K log K)，N 为对象数，K 为去重后的总列数。
// - 空间复杂度：O(N * K)，用于存储扁平化后的键值对与结果矩阵。
// ============================================================================

function jsonToMatrix(arr: any[]): (string | number | boolean | null)[] {
    const dfs = (key: string, obj: any) => {
        if (
            typeof obj === 'number' ||
            typeof obj === 'string' ||
            typeof obj === 'boolean' ||
            obj === null
        ) {
            // 到达基本类型或 null 叶子节点，返回单键值对对象
            return { [key]: obj };
        }
        const res: any[] = [];
        for (const [k, v] of Object.entries(obj)) {
            // 将当前键名以点号拼接到父路径后继续递归展开
            const newKey = key ? `${key}.${k}` : `${k}`;
            res.push(dfs(newKey, v));
        }
        return res.flat();
    };

    const kv = arr.map(obj => dfs('', obj));
    // 提取全部对象的所有叶子路径，去重并按字典序升序排列作为表头
    const keys = [
        ...new Set(
            kv
                .flat()
                .map(obj => Object.keys(obj))
                .flat(),
        ),
    ].sort();
    const ans: any[] = [keys];
    for (const row of kv) {
        const newRow: any[] = [];
        for (const key of keys) {
            // 按表头顺序在当前行查找对应路径的值，缺失则填空字符串
            const v = row.find(r => Object.prototype.hasOwnProperty.call(r, key))?.[key];
            newRow.push(v === undefined ? '' : v);
        }
        ans.push(newRow);
    }
    return ans;
}
