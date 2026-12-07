// ============================================================================
// 2722. 根据 ID 合并两个数组 - 方法一：哈希映射 + 排序
//
// 【算法思路】
// 先将 arr1 中的所有对象以 id 为键存入字典对象 d 中。
// 再遍历 arr2：若 d[x.id] 已存在则使用 Object.assign 将 arr2 的属性覆盖合并到原对象上，否则直接插入 d[x.id] = x；最后取出所有值并按 id 升序排序返回。
//
// 【图示推演】
// 以 arr1 = [{id:1, x:2}, {id:2, x:3}], arr2 = [{id:2, x:10, y:20}] 为例：
//   录入 arr1 -> d = { 1: {id:1, x:2}, 2: {id:2, x:3} }
//   合并 arr2 -> id=2 已存在，Object.assign 覆盖为 {id:2, x:10, y:20}
//   取出 values 并按 id 升序 -> [{id:1, x:2}, {id:2, x:10, y:20}]
//
// 【复杂度分析】
// 时间复杂度：O((m + n) log(m + n))，其中 m, n 为两数组长度，瓶颈在于最终按 id 排序。
// 空间复杂度：O(m + n)，哈希表存储合并后的对象。
// ============================================================================

function join(arr1: ArrayType[], arr2: ArrayType[]): ArrayType[] {
    const r = (acc: Obj, x: ArrayType): Obj => ((acc[x.id] = x), acc);
    // 将 arr1 按 id 映射到哈希表 d 中
    const d = arr1.reduce(r, {});

    arr2.forEach(x => {
        if (d[x.id]) {
            // 若 id 已存在，则用 arr2 中的字段覆盖合并
            Object.assign(d[x.id], x);
        } else {
            d[x.id] = x;
        }
    });
    // 提取合并后的对象列表并按 id 升序排序
    return Object.values(d).sort((a, b) => a.id - b.id);
}

type JSONValue = null | boolean | number | string | JSONValue[] | { [key: string]: JSONValue };
type ArrayType = { id: number } & Record<string, JSONValue>;

type Obj = Record<number, ArrayType>;
